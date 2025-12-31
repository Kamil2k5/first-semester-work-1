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

import java.io.IOException;

@WebServlet("/productRedactor")
public class ProductRedactorServlet extends HttpServlet {

    private ProductService productService;

    @Override
    public void init(ServletConfig servletConfig){
        this.productService = (ProductService) servletConfig.getServletContext().getAttribute("productService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        User user = (User) req.getAttribute("user");
        if (!user.getUsername().equals("PYT0N1N")){
            resp.sendRedirect(req.getContextPath() + "/catalogue");
            return;
        }
        Product product = productService.getProdById(req.getParameter("prodId"));
        req.setAttribute("neededProduct", product);
        req.getRequestDispatcher("WEB-INF/views/productRedactor.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String productId = req.getParameter("prodId");
        int newPrice = Integer.parseInt(req.getParameter("price"));
        int inStockCount = Integer.parseInt(req.getParameter("inStockCount"));
        productService.updatePositionPrice(productId, newPrice);
        productService.updatePositionInStockCount(productId, inStockCount);
        resp.sendRedirect(req.getContextPath() + "/catalogue");
    }
}
