package com.nguyenbaosang.tuan4.Service;

import com.nguyenbaosang.tuan4.Model.Category;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CategoryService {

    private List<Category> list = Arrays.asList(
            new Category(1, "Điện thoại"),
            new Category(2, "Laptop"),
            new Category(3, "Phụ kiện")
    );

    public List<Category> getAll() {
        return list;
    }

    public Category get(int id) {
        return list.stream()
                .filter(c -> c.getId() == id)
                .findFirst()
                .orElse(null);
    }
}
