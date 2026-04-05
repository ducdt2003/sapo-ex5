package com.example.sapo_ex5.util;


import com.example.sapo_ex5.entity.Product;
import org.springframework.util.StringUtils;


public class DataValidator {

    public static boolean validateProduct(Product p) {
        // 1. Kiểm tra đối tượng có null không
        if (p == null) {
            System.err.println("Lỗi: Đối tượng Product bị null!");
            return false;
        }

        // 2. Validate Mã sản phẩm (Sử dụng thư viện của Spring để check trống/khoảng trắng)
        if (!StringUtils.hasText(p.getMaSp())) {
            System.err.println("Lỗi: Sản phẩm ID [" + p.getId() + "] có Mã SP trống!");
            return false;
        }

        // 3. Validate Tên sản phẩm
        if (!StringUtils.hasText(p.getTen())) {
            System.err.println("Lỗi: Sản phẩm Mã [" + p.getMaSp() + "] có Tên trống!");
            return false;
        }

        // 4. Validate Giá sản phẩm (Không được âm)
        if (p.getGia() != null && p.getGia() < 0) {
            System.err.println("Lỗi: Sản phẩm [" + p.getTen() + "] có giá âm: " + p.getGia());
            return false;
        }

        return true;
    }


    public static boolean validateString(String input, String fieldName, String identifier) {
        if (!StringUtils.hasText(input)) {
            // Đổi err thành out để nó chạy cùng luồng với dữ liệu thường, không bị nhảy lung tung
            System.out.println("(!) Cảnh báo: [" + identifier + "] có trường " + fieldName + " đang để trống!");
            return false;
        }
        return true;
    }
}