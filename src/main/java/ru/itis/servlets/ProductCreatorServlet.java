package ru.itis.servlets;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.itis.models.User;
import ru.itis.services.ProductService;

import java.io.IOException;

@WebServlet("/productCreator")
public class ProductCreatorServlet extends HttpServlet {

    private ProductService productService;

    @Override
    public void init(ServletConfig servletConfig){
        this.productService = (ProductService) servletConfig.getServletContext().getAttribute("productService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User user = (User) req.getAttribute("user");
        if (!user.getUsername().equals("PYT0N1N")){
            resp.sendRedirect(req.getContextPath() + "/catalogue");
            return;
        }
        req.getRequestDispatcher("WEB-INF/views/productCreator.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        String prodName = req.getParameter("prodName");
        char gender = req.getParameter("gender").charAt(0);
        char age = req.getParameter("age").charAt(0);
        String size = req.getParameter("size");
        String category = req.getParameter("category");
        int price = Integer.parseInt(req.getParameter("prodPrice"));
        int inStockCount = Integer.parseInt(req.getParameter("prodCnt"));
        String imgRef = req.getParameter("imgName");

        productService.addProd(prodName, gender, age, size, category, price,
                inStockCount, 0, 0, imgRef);

        resp.sendRedirect(req.getContextPath() + "/catalogue");
    }

}
