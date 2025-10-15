package org.example._21054971_nguyenhodangquang_tuan06.controllers;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import org.example._21054971_nguyenhodangquang_tuan06.models.Product;
import org.example._21054971_nguyenhodangquang_tuan06.models.ProductList;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "ProductListController", urlPatterns = {"/DSSP"})
public class ProductListController extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<Product> list = ProductList.queryProducts();
        req.setAttribute("ds", list);
        // save to session
        HttpSession session = req.getSession();
        session.setAttribute("ds", list);

        RequestDispatcher dispatcher = getServletContext().getRequestDispatcher("/ModelList.jsp");
        dispatcher.forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req, resp);
    }
}
