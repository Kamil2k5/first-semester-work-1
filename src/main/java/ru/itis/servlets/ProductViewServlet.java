package ru.itis.servlets;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.itis.models.Product;
import ru.itis.services.ProductService;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/productView")
public class ProductViewServlet extends HttpServlet {

    private ProductService productService;

    @Override
    public void init(ServletConfig servletConfig){
        this.productService = (ProductService) servletConfig.getServletContext().getAttribute("productService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        //resp.getWriter().write("<h1>" + req.getParameter("name") + "</h1>");
        String productId = req.getParameter("id");
        Product neededProd = productService.getProdById(productId);
        req.setAttribute("neededProduct", neededProd);
        req.getRequestDispatcher("/WEB-INF/views/productView.jsp").forward(req, resp);
    }
}
