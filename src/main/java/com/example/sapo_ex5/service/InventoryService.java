package com.example.sapo_ex5.service;

public interface InventoryService {
    // Hàm xử lý chính để in toàn bộ báo cáo dữ liệu ra Console
    void displayInventoryReport();

    // Bạn có thể thêm các hàm xử lý sql riêng từ ex03 tại đây
    void findProductByCategory(Integer categoryId);

    void findProductsExpensiveThan(Double minPrice);
}
