package org.example._21054971_nguyenhodangquang_tuan06.controllers;

import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.example._21054971_nguyenhodangquang_tuan06.models.Order;
import org.example._21054971_nguyenhodangquang_tuan06.models.PaymentMethod;

import java.io.IOException;

@WebServlet(name = "CheckoutController", urlPatterns = {"/CheckoutController"})
public class CheckoutController extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String fullName = req.getParameter("fullName");
        String address = req.getParameter("shippingAddress");
        double total = Double.parseDouble(req.getParameter("totalPrice"));
        String paymentMethod = req.getParameter("paymentMethod");
        PaymentMethod paymentMethodEnum = null;
        if (paymentMethod.equals("paypal")) {
            paymentMethodEnum = PaymentMethod.PAYPAL;
        } else if (paymentMethod.equals("atm-debit")) {
            paymentMethodEnum = PaymentMethod.ATM_DEBIT;
        } else if (paymentMethod.equals("visa-mastercard")) {
            paymentMethodEnum = PaymentMethod.VISA_MASTER_CARD;
        }
        Order order = new Order(fullName, address, total, paymentMethodEnum);
        // Save order to database
        EntityManager em = Persistence.createEntityManagerFactory("mariadb").createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(order);
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        }
        // clear cart
        req.getSession().removeAttribute("cart");

        // clear total price
        req.getSession().removeAttribute("totalQuantity");

        // Redirect to success page
        resp.sendRedirect("/ModelList.jsp");
    }
}
