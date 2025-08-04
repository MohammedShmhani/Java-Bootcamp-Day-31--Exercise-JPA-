package com.example.ecommercesystem.Service;

import com.example.ecommercesystem.Model.Category;
import com.example.ecommercesystem.Repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor


//Done
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getCategories(){
        return categoryRepository.findAll();
    }
    public void addCategory(Category category){
        categoryRepository.save(category);
    }
    public Boolean updateCategory(Integer id,Category category){
        Category oldCategory=categoryRepository.getById(id);
        if (oldCategory==null){
            return false;
        }
        oldCategory.setName(category.getName());
        categoryRepository.save(oldCategory);
        return true;
    }
    public Boolean deleteCategory(Integer id){
        Category oldCategory=categoryRepository.getById(id);
        if (oldCategory==null){
            return false;
        }
        categoryRepository.delete(oldCategory);
        return true;
    }

}
