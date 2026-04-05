package com.example.sapo_ex5.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;

import javax.sql.DataSource;
import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class DataAccessorDAO {
    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;
    private SimpleJdbcInsert simpleJdbcInsert;

    @Autowired
    public void init(DataSource dataSource) {
        // Khởi tạo cho bảng storehouse
        this.simpleJdbcInsert = new SimpleJdbcInsert(dataSource).withTableName("storehouse");
    }

    // --- Kỹ thuật 1: JdbcTemplate thuần ---
    public List<Map<String, Object>> findCategoriesRaw() {
        return jdbcTemplate.queryForList("SELECT * FROM category");
    }

    // --- Kỹ thuật 2: NamedParameterJdbcTemplate ---
    // Giúp truyền tham số bằng tên (:minPrice) thay vì dấu hỏi chấm
    public List<Map<String, Object>> findProductByPrice(Double minPrice) {
        String sql = "SELECT * FROM products WHERE gia > :minPrice";
        MapSqlParameterSource params = new MapSqlParameterSource("minPrice", minPrice);
        return namedParameterJdbcTemplate.queryForList(sql, params);
    }

    // --- Kỹ thuật 3: SimpleJdbc (Minh họa lấy dữ liệu Kho) ---
    public List<Map<String, Object>> findAllStorehouses() {
        return jdbcTemplate.queryForList("SELECT * FROM storehouse");
    }

    // Trong file DataAccessorDAO.java
    public List<Map<String, Object>> findByCategoryId(Integer catId) {
        // Sử dụng :id làm tham số đặt tên (Named Parameter)
        String sql = "SELECT * FROM products WHERE danhmuc_id = :id";
        MapSqlParameterSource params = new MapSqlParameterSource("id", catId);

        return namedParameterJdbcTemplate.queryForList(sql, params);
    }
}