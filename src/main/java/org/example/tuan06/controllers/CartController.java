package org.example._21054971_nguyenhodangquang_tuan06.controllers;

import org.example._21054971_nguyenhodangquang_tuan06.models.CartBean;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example._21054971_nguyenhodangquang_tuan06.models.CartItemBean;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "CartController", urlPatterns = {"/CartController"})
public class CartController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String strAction = req.getParameter("action");
        if (strAction!= null && !strAction.equals("")) {
            if (strAction.equals("add")) {
                addToCart(req);
                getCartSize(req);
                resp.sendRedirect("/ModelList.jsp");
            } else if (strAction.equals("Update")) {
                updateCart(req);
                getCartSize(req);
                resp.sendRedirect("/ShoppingCart.jsp");
            } else if (strAction.equals("Delete")) {
                deleteCart(req);
                getCartSize(req);
                resp.sendRedirect("/ShoppingCart.jsp");
            }
        }
        //
    }
    protected void deleteCart(HttpServletRequest request) {
        HttpSession session = request.getSession();
        String strItemIndex = request.getParameter("itemIndex");
        CartBean cartBean = null;
        Object objCartBean = session.getAttribute("cart");
        if (objCartBean != null) {
            cartBean = (CartBean) objCartBean;
        } else {
            cartBean = new CartBean();
        }
        cartBean.deleteCartItem(strItemIndex);
    }
    protected void updateCart(HttpServletRequest request) {
        HttpSession session = request.getSession();
        String strQuantity = request.getParameter("quantity");
        String strItemIndex = request.getParameter("itemIndex");
        CartBean cartBean = null;
        Object objCartBean = session.getAttribute("cart");
        if (objCartBean != null) {
            cartBean = (CartBean) objCartBean;
        } else {
            cartBean = new CartBean();
        }
        cartBean.updateCartItem(strItemIndex, strQuantity);
    }
    protected void addToCart(HttpServletRequest request) {
        HttpSession session = request.getSession();
        String strModelNo = request.getParameter("modelNo");
        String strDescription = request.getParameter("description");
        String strPrice = request.getParameter("price");
        String strQuantity = request.getParameter("quantity");
        CartBean cartBean = null;
        Object objCartBean = session.getAttribute("cart");
        if (objCartBean != null) {
            cartBean = (CartBean) objCartBean;
        } else {
            cartBean = new CartBean();
            session.setAttribute("cart", cartBean);
        }
        cartBean.addCartItem(strModelNo, strDescription, strPrice, strQuantity);
    }
    // get quantity of items in cart
    public void getCartSize(HttpServletRequest request) {
        HttpSession session = request.getSession();
        int totalQuantity = 0;
        CartBean cartBean = null;
        Object objCartBean = session.getAttribute("cart");
        // if the first time, create a new cart
        if (objCartBean == null) {
            cartBean = new CartBean();
            session.setAttribute("cart", cartBean);
        }
        // if cart already exists
        else {
            cartBean = (CartBean) objCartBean;
            List<CartItemBean> cartItems = cartBean.getCartItems();
//            for (CartItemBean cartItem : cartItems) {
//                totalQuantity += cartItem.getiQuantity();
//            }
            totalQuantity = cartItems.size();
        }
        session.setAttribute("totalQuantity", totalQuantity);

    }

}
