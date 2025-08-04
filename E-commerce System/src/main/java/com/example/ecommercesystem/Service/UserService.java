package com.example.ecommercesystem.Service;

import com.example.ecommercesystem.Model.*;
import com.example.ecommercesystem.Repository.ProductSaleSummaryRepository;
import com.example.ecommercesystem.Repository.PurchaseHistoryRepository;
import com.example.ecommercesystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.time.LocalDateTime;


@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final ProductService productService;
    private final MerchantService merchantService;
    private final MerchantStockService merchantStockService;
    private final PurchaseHistoryRepository purchaseHistoryRepository;
    private final ProductSaleSummaryRepository productSaleSummaryRepository;

    public List<User> getUsers() {
        return userRepository.findAll();
    }

    public void addUser(User user) {
        userRepository.save(user);
    }

    public boolean updateUser(Integer id, User user) {
        User oldUser = userRepository.getById(id);
        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setBalance(user.getBalance());
        userRepository.save(oldUser);
        return true;
    }

    public boolean deleteUser(Integer id) {
        User user = userRepository.getById(id);
        userRepository.delete(user);
        return true;
    }

    public boolean buyProduct(Integer userId, Integer productId, Integer merchantId) {
        User user = userRepository.getById(userId);
        Product product = productService.getProductById(productId);
        Merchant merchant = merchantService.getMerchantById(merchantId);
        List<MerchantStock> stockList = merchantStockService.getMerchantStocks();

        for (MerchantStock stock : stockList) {
            if (stock.getProductId().equals(productId) && stock.getMerchantId().equals(merchantId)) {
                if (stock.getStock() > 0 && user.getBalance() >= product.getPrice()) {
                    stock.setStock(stock.getStock() - 1);
                    merchantStockService.updateStock(stock);

                    user.setBalance(user.getBalance() - product.getPrice());
                    userRepository.save(user);

                    PurchaseHistory history = new PurchaseHistory(
                            null, userId, productId, merchantId, LocalDateTime.now()
                    );
                    purchaseHistoryRepository.save(history);

                    ProductSaleSummary summary = productSaleSummaryRepository
                            .findByProductId(productId)
                            .orElse(new ProductSaleSummary(null, productId, 0.0));

                    summary.setSaleCount(summary.getSaleCount() + 1);
                    productSaleSummaryRepository.save(summary);

                    return true;
                }
            }
        }

        return false;
    }

    public List<PurchaseHistory> getPurchaseHistory() {
        return purchaseHistoryRepository.findAll();
    }

    public List<String> getProductSalesSummary() {
        List<String> summaryList = new ArrayList<>();
        List<ProductSaleSummary> summaries = productSaleSummaryRepository.findAll();

        for (ProductSaleSummary summary : summaries) {
            Product product = productService.getProductById(summary.getProductId());
            double revenue = summary.getTotalRevenue() * product.getPrice();
            summaryList.add("Product [" + summary.getProductId() + "] - Sold: "
                    + summary.getTotalRevenue() + " times - Revenue: " + revenue + " SAR");
        }

        return summaryList;
    }

    public List<Product> getProductsWithinUserBudget(Integer userId) {
        User user = userRepository.getById(userId);
        List<Product> affordable = new ArrayList<>();
        for (Product product : productService.getProducts()) {
            if (product.getPrice() <= user.getBalance()) {
                affordable.add(product);
            }
        }
        return affordable;
    }
}
