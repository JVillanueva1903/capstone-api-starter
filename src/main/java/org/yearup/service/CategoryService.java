package org.yearup.service;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import org.yearup.models.Category;
import org.yearup.repository.CategoryRepository;

import java.util.List;

@Service
public class CategoryService
{
    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository)
    {
        this.categoryRepository = categoryRepository;
    }

    // Retrieve all categories
    public List<Category> getAllCategories()
    {
        return categoryRepository.findAll();
    }

    // Retrieve category by ID
    public Category getById(int categoryId)
    {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() ->
                        new ResponseStatusException(
                                HttpStatus.NOT_FOUND,
                                "Category not found"
                        ));
    }

    // Create a new category
    public Category create(Category category)
    {
        return categoryRepository.save(category);
    }

    // Update an existing category
    public Category update(int categoryId, Category category)
    {
        Category existingCategory = getById(categoryId);

        existingCategory.setName(category.getName());
        existingCategory.setDescription(category.getDescription());

        return categoryRepository.save(existingCategory);
    }

    // Delete a category
    public void delete(int categoryId)
    {
        Category existingCategory = getById(categoryId);

        categoryRepository.delete(existingCategory);
    }

    // Methods used by CategoriesController
    public Category getCategoryById(int id)
    {
        return getById(id);
    }

    public Category addCategory(Category category)
    {
        return create(category);
    }

    public Category updateCategory(int id, Category category)
    {
        return update(id, category);
    }

    public void deleteCategory(int id)
    {
        delete(id);
    }
}