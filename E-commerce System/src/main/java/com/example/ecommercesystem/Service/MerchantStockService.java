package com.example.ecommercesystem.Service;

import com.example.ecommercesystem.Model.Merchant;
import com.example.ecommercesystem.Model.MerchantStock;
import com.example.ecommercesystem.Model.Product;
import com.example.ecommercesystem.Repository.MerchantStockRepository;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@AllArgsConstructor

public class MerchantStockService {

    private final MerchantStockRepository merchantStockRepository;
    private final ProductService productService;
    private final MerchantService merchantService;

    public List<MerchantStock> getMerchantStocks() {
        return merchantStockRepository.findAll();
    }

    public void addMerchantStock(MerchantStock merchantStock) {
        merchantStockRepository.save(merchantStock);
    }

    public Boolean updateMerchantStock(Integer id, MerchantStock merchantStock) {
        MerchantStock oldMerchantStock = merchantStockRepository.getById(id);
        oldMerchantStock.setMerchantId(merchantStock.getMerchantId());
        oldMerchantStock.setProductId(merchantStock.getProductId());
        oldMerchantStock.setStock(merchantStock.getStock());
        merchantStockRepository.save(oldMerchantStock);
        return true;
    }

    public void updateStock(MerchantStock stock) {
        merchantStockRepository.save(stock);
    }

    public Boolean deleteMerchantStock(Integer id) {
        MerchantStock stock = merchantStockRepository.getById(id);
        merchantStockRepository.delete(stock);
        return true;
    }

    // This method has been reviewed.
    public Boolean addStockToMerchant(String productId, String merchantId, int amount) {

        boolean productExists = productService.getProducts().stream()
                .anyMatch(p -> p.getId().equals(productId));

        boolean merchantExists = merchantService.getMerchants().stream()
                .anyMatch(m -> m.getId().equals(merchantId));

        if (!productExists || !merchantExists) return false;

        List<MerchantStock> stocks = merchantStockRepository.findAll();

        for (MerchantStock stock : stocks) {
            if (stock.getProductId().equals(productId) && stock.getMerchantId().equals(merchantId)) {
                stock.setStock(stock.getStock() + amount);
                merchantStockRepository.save(stock);
                return true;
            }
        }

        return false;
    }

    // First_End_Point
    public ArrayList<Merchant> getAvailableMerchantsForProduct(String productId) {
        ArrayList<Merchant> availableMerchants = new ArrayList<>();

        List<MerchantStock> stocks = merchantStockRepository.findAll();
        List<Merchant> merchants = merchantService.getMerchants();

        for (MerchantStock stock : stocks) {
            if (stock.getProductId().equals(productId) && stock.getStock() > 0) {
                merchants.stream()
                        .filter(m -> m.getId().equals(stock.getMerchantId()))
                        .findFirst()
                        .ifPresent(availableMerchants::add);
            }
        }

        return availableMerchants;
    }

    // Third_End_Point
    public ArrayList<Product> getProductsBelowStockThreshold(int threshold, String merchantId) {
        ArrayList<Product> lowStockProducts = new ArrayList<>();
        List<MerchantStock> stocks = merchantStockRepository.findAll();
        List<Product> products = productService.getProducts();

        for (MerchantStock stock : stocks) {
            if (stock.getStock() < threshold && stock.getMerchantId().equals(merchantId)) {
                products.stream()
                        .filter(p -> p.getId().equals(stock.getProductId()) && !lowStockProducts.contains(p))
                        .findFirst()
                        .ifPresent(lowStockProducts::add);
            }
        }

        return lowStockProducts;
    }
}
