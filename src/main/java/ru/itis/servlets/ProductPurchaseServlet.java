package ru.itis.servlets;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.itis.models.Product;
import ru.itis.models.User;
import ru.itis.services.ProductService;
import ru.itis.services.PurchaseService;

import java.io.IOException;

@WebServlet("/productPurchase")
public class ProductPurchaseServlet extends HttpServlet {
    private PurchaseService purchaseService;
    private ProductService productService;

    @Override
    public void init(ServletConfig servletConfig){
        this.purchaseService = (PurchaseService) servletConfig.getServletContext().getAttribute("purchaseService");
        this.productService = (ProductService) servletConfig.getServletContext().getAttribute("productService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setAttribute("neededProduct", productService.getProdById(req.getParameter("prodId")));
        req.getRequestDispatcher("/WEB-INF/views/purchaseConfirmation.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

        String prodId = req.getParameter("prodId");
        Product product = productService.getProdById(req.getParameter("prodId"));
        User user = (User) req.getAttribute("user");

        purchaseService.addPurchase(user.getId(), product.getProductId(), product.getPrice());
        resp.sendRedirect(req.getContextPath() + "/catalogue");
    }
}
