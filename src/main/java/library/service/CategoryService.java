package library.service;

import library.dto.CategoryDTO;
import library.entity.Book;
import library.entity.Category;

import java.time.LocalDateTime;
import java.util.List;

import static library.container.ComponentContainer.*;

public class CategoryService {

    public  void createCategory(Category category){
        if (!check(category)){
            System.out.println("Category invalid");
            return;
        }
        Category byName = categoryRepository.getBYName(category.getName());
        if (byName!=null){
            System.out.println("Category already exists ");
            return;
        }

        category.setUchgan(true);
        category.setCreatedDate(LocalDateTime.now());
        int i = categoryRepository.saveCategory(category);
        if (i==1){
            System.out.println("Category saved");
        }


    }

    public  boolean check(Category category){
        if (category.getName()==null || category.getName().isBlank() || category.getName().length()<=3){
            return  false;
        }
        return true;
    }

    public void categoryList() {
        List<Category> allCategory = categoryRepository.getAllCategory();
        for (Category category : allCategory) {
            System.out.println(category);
        }

    }

    public int deleteCategory(int id) {
       return categoryRepository.deleteCategory(id);
    }


}
