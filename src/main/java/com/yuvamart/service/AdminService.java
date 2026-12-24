package com.yuvamart.service;

import com.yuvamart.dao.AdminDAO;
import java.sql.SQLException;
import java.util.List;

public class AdminService {

    private final AdminDAO adminDAO;

    public AdminService(AdminDAO adminDAO) {
        this.adminDAO = adminDAO;
    }

    public List<String> getAllUsers() throws SQLException {
        return adminDAO.getAllUsers();
    }

    public boolean moderateProduct(int productId, String status)
            throws SQLException {

        if (productId <= 0 || status == null) {
            return false;
        }

        if (!status.equals("ACTIVE") && !status.equals("REMOVED")) {
            return false;
        }

        return adminDAO.moderateProduct(productId, status);
    }

    public boolean updateOrderStatus(int orderId, String status)
            throws SQLException {

        if (orderId <= 0 || status == null) {
            return false;
        }

        return adminDAO.updateOrderStatus(orderId, status);
    }
}