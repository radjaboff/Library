package library.controller;

import library.dto.CategoryDTO;
import library.entity.Category;

import static library.container.ComponentContainer.*;
import static library.utils.UtilScanner.*;

public class CategoryController {


    public void start() {
        boolean loop = true;
        while (loop) {
            showMenu();
            int choose = getNum("Enter Action");
            switch (choose) {
                case 1 -> categoryList();
                case 2 -> deleteCategory();
                case 3 -> addCategory();
                case 0 -> loop = false;
                default -> System.out.println("Xato son kiritildi");
            }
        }
    }

    public void showMenu() {
        System.out.println("*** Category Menu ***");
        System.out.print("""
                1.Category List
                2.Delete Category
                3.Add Category
                0.Exit
                """);
    }

    private void addCategory() {
        String name = getStr("Enter category name");
        Category category=new Category();
        category.setName(name);
        categoryService.createCategory(category);
    }

    private void categoryList() {
        categoryService.categoryList();
    }

    private void deleteCategory() {
        categoryService.categoryList();
        int id = getNum("Enter id");
        int i = categoryService.deleteCategory(id);
        if (i!=0){
            System.out.println("Category deleted!");
        }

    }

}
