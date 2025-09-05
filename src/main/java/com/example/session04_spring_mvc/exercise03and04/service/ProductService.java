package com.example.session04_spring_mvc.exercise03and04.service;

import com.example.session04_spring_mvc.exercise03and04.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {
    public List<Product> getProducts(){
        List<Product> products = new ArrayList<>();
       products.add(new Product(1, "Khoai tây", 15000.0, 50, "Ngon"));
       products.add(new Product(2, "Cà chua", 12000.0, 40, "Tươi"));
        products.add(new Product(3, "Dưa chuột", 10000.0, 30, "Giòn"));
        products.add(new Product(4, "Bắp cải", 20000.0, 25, "Xanh non"));
        products.add(new Product(5, "Ớt chuông", 25000.0, 20, "Màu đẹp"));
        products.add(new Product(6, "Hành tím", 18000.0, 60, "Thơm"));
        products.add(new Product(7, "Tỏi", 22000.0, 35, "Củ chắc"));
        products.add(new Product(8, "Rau muống", 15000.0, 45, "Non giòn"));
        products.add(new Product(9, "Bí đỏ", 17000.0, 30, "Ngọt"));
        products.add(new Product(10, "Cải ngọt", 16000.0, 40, "Tươi xanh"));
        return products;
    }
    public List<Product> searchProductName(String searchProductName){
        if(searchProductName == null || searchProductName.isEmpty()){
            return getProducts();
        }else {
            return getProducts().stream().filter(product -> product.getProductName()
                    .toLowerCase().contains(searchProductName.toLowerCase())).collect(Collectors.toList());
        }

    }
}
