package com.example.sapo_ex5;

import com.example.sapo_ex5.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SapoEx5Application implements CommandLineRunner {

	@Autowired
	private InventoryService inventoryService;

	public static void main(String[] args) {
		SpringApplication.run(SapoEx5Application.class, args);
	}

	@Override
	public void run(String... args) {
		System.out.println("Dòng lệnh khởi chạy...");
		// 1. In báo cáo tổng hợp
		inventoryService.displayInventoryReport();
		// 2. Test tìm theo danh mục (đã làm)
		inventoryService.findProductByCategory(3);
		// 3. TEST TÌM THEO GIÁ (Bây giờ mới dùng này!)
		inventoryService.findProductsExpensiveThan(15000000.0); // Tìm đồ trên 15 triệu
	}
}