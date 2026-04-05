package com.example.sapo_ex5.service.impl;

import com.example.sapo_ex5.entity.Product;
import com.example.sapo_ex5.repository.DataAccessorDAO;
import com.example.sapo_ex5.repository.ProductRepository;
import com.example.sapo_ex5.service.InventoryService;
import com.example.sapo_ex5.util.DataValidator;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    // Tiêm các Repository và DAO vào để sử dụng
    private final ProductRepository productRepo; // Dùng JPA
    private final DataAccessorDAO jdbcDAO;        // Dùng JDBC (Template, Named, Simple)



    @Override
    public void displayInventoryReport() {
        System.out.println("\n========== BÁO CÁO DỮ LIỆU TỔNG HỢP (CONSOLE) ==========");
        try {
            printCategoryData();   // Sử dụng JdbcTemplate
            printStorehouseData(); // Sử dụng SimpleJdbc
            printProductData();    // Sử dụng JPA + Validation
        } catch (Exception e) {
            System.err.println("Xảy ra lỗi hệ thống khi in báo cáo: " + e.getMessage());
        }

        System.out.println("========================================================");
    }

    /**
     * Hàm xử lý riêng: Truy vấn Danh mục bằng JdbcTemplate
     */
    private void printCategoryData() {
        System.out.println("\n[1] DANH SÁCH DANH MỤC...");
        List<Map<String, Object>> categories = jdbcDAO.findCategoriesRaw();

        for (Map<String, Object> row : categories) {
            String id = row.get("id").toString();
            String ten = (String) row.get("ten");

            // Truyền thêm chuỗi "ID " + id vào hàm
            if (DataValidator.validateString(ten, "Tên", "ID " + id)) {
                System.out.println(" > ID: " + id + " | Tên: " + ten);
            }
        }
    }
    /**
     * Hàm xử lý riêng: Truy vấn Kho hàng bằng SimpleJdbcInsert (thông qua DAO)
     */
    private void printStorehouseData() {
        System.out.println("\n[2] DANH SÁCH KHO HÀNG (Kỹ thuật: SimpleJdbc thông qua DAO)");
        List<Map<String, Object>> stores = jdbcDAO.findAllStorehouses();

        for (Map<String, Object> row : stores) {
            // Lấy ID hoặc Mã Kho để làm mốc đánh dấu lỗi
            String idInfo = "ID " + row.get("id");
            String maKho = (String) row.get("ma_kho");
            String diaChi = (String) row.get("dịa_chi");

            // Validate và truyền thêm idInfo để biết dòng nào đang lỗi
            boolean isMaValid = DataValidator.validateString(maKho, "Mã Kho", idInfo);
            boolean isDiaChiValid = DataValidator.validateString(diaChi, "Địa chỉ", idInfo);

            // Chỉ in ra nếu cả 2 trường đều hợp lệ
            if (isMaValid && isDiaChiValid) {
                System.out.println(" > Mã Kho: " + maKho + " | Địa chỉ: " + diaChi);
            }
        }
    }

    /**
     * Hàm xử lý riêng: Truy vấn Sản phẩm bằng JPA + Validate dữ liệu
     */
    private void printProductData() {
        System.out.println("\n[3] DANH SÁCH SẢN PHẨM (Kỹ thuật: JPA/Hibernate)");

        // 1. Lấy dữ liệu từ JPA Repository
        List<Product> products = productRepo.findAll();

        // 2. Duyệt và Validate dữ liệu trước khi in
        for (Product p : products) {
            if (DataValidator.validateProduct(p)) {
                System.out.printf(" > OK - Mã SP: %s | Tên: %s | Giá: %,.0f VNĐ\n",
                        p.getMaSp(), p.getTen(), p.getGia());
            } else {
                System.err.println(" > SKIP - Phát hiện sản phẩm lỗi dữ liệu!");
            }
        }
    }

    /**
     * Yêu cầu SQL ex03: Ví dụ tìm sản phẩm theo danh mục dùng NamedParameterJdbcTemplate
     */
    // Trong file InventoryServiceImpl.java
    @Override
    public void findProductByCategory(Integer categoryId) {
        System.out.println("\n[4] TÌM KIẾM THEO DANH MỤC ID " + categoryId + " (Kỹ thuật: NamedParameterJdbcTemplate)");

        // 1. Gọi DAO lấy dữ liệu
        List<Map<String, Object>> results = jdbcDAO.findByCategoryId(categoryId);

        // 2. Kiểm tra và in kết quả
        if (results.isEmpty()) {
            System.out.println(" > Không tìm thấy sản phẩm nào thuộc danh mục ID: " + categoryId);
        } else {
            results.forEach(p -> {
                System.out.println(" > Tìm thấy: " + p.get("ten") + " | Giá: " + p.get("gia"));
            });
        }
    }

    // giá cao
    @Override
    public void findProductsExpensiveThan(Double minPrice) {
        System.out.println("\n[5] LỌC SẢN PHẨM CÓ GIÁ CAO HƠN: " + minPrice + " VNĐ");

        // GỌI Ở ĐÂY: Đây là lúc hàm trong DAO thực sự được sử dụng
        List<Map<String, Object>> expensiveProducts = jdbcDAO.findProductByPrice(minPrice);

        if (expensiveProducts.isEmpty()) {
            System.out.println(" > Không có sản phẩm nào đắt hơn mức giá này.");
        } else {
            expensiveProducts.forEach(p ->
                    System.out.println(" > Tìm thấy: " + p.get("ten") + " | Giá thực tế: " + p.get("gia"))
            );
        }
    }
}