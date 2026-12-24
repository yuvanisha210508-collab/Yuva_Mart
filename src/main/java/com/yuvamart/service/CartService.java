package com.yuvamart.service;

import com.yuvamart.dao.CartDAO;
import com.yuvamart.model.CartItem;
import java.sql.SQLException;
import java.util.List;

public class CartService {

    private final CartDAO cartDAO;

    public CartService(CartDAO cartDAO) {
        this.cartDAO = cartDAO;
    }

    public boolean addToCart(int buyerId, int productId, int quantity)
            throws SQLException {

        if (buyerId <= 0 || productId <= 0 || quantity <= 0) {
            return false;
        }

        cartDAO.addItem(buyerId, productId, quantity);
        return true;
    }

    public boolean removeFromCart(int buyerId, int productId)
            throws SQLException {

        if (buyerId <= 0 || productId <= 0) {
            return false;
        }

        cartDAO.removeItem(buyerId, productId);
        return true;
    }

    public List<CartItem> getCartItems(int buyerId)
            throws SQLException {

        return cartDAO.getCartItems(buyerId);
    }
}