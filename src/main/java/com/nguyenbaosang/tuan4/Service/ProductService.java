package com.nguyenbaosang.tuan4.Service;

import com.nguyenbaosang.tuan4.Model.Product;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.*;
import java.util.*;

@Service
public class ProductService {

    private List<Product> list = new ArrayList<>();

    public List<Product> getAll() {
        return list;
    }

    public Product get(int id) {
        return list.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void add(Product p) {
        int maxId = list.stream().mapToInt(Product::getId).max().orElse(0);
        p.setId(maxId + 1);
        list.add(p);
    }

    public void update(Product p) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getId() == p.getId()) {
                list.set(i, p);
                return;
            }
        }
    }

    public void delete(int id) {
        list.removeIf(p -> p.getId() == id);
    }

    public void updateImage(Product p, MultipartFile image) {
        if (image == null || image.isEmpty()) return;

        try {
            Path dir = Paths.get("uploads/images");
            if (!Files.exists(dir)) {
                Files.createDirectories(dir);
            }

            String fileName = UUID.randomUUID() + "_" + image.getOriginalFilename();
            Files.copy(image.getInputStream(),
                    dir.resolve(fileName),
                    StandardCopyOption.REPLACE_EXISTING);

            p.setImage(fileName);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
