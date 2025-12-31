package ru.itis.servlets;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.itis.services.ProductService;
import ru.itis.services.ReviewService;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

@WebServlet("/createReview")
public class ReviewCreatorServlet extends HttpServlet {

    private ReviewService reviewService;
    private ProductService productService;

    @Override
    public void init(ServletConfig servletConfig){
        this.reviewService = (ReviewService) servletConfig.getServletContext().getAttribute("reviewService");
        this.productService = (ProductService) servletConfig.getServletContext().getAttribute("productService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        req.setAttribute("neededProduct", productService.getProdById(req.getParameter("product_id")));
        req.getRequestDispatcher("/WEB-INF/views/reviewCreator.jsp").forward(req, resp);

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String prodId = req.getParameter("prodId");
        String reviewText = req.getParameter("reviewText");
        int mark = req.getParameter("mark").charAt(0) - 48;
        String userName = req.getParameter("userName");

        reviewService.addReview(userName, prodId, mark, reviewText);

        resp.sendRedirect(req.getContextPath() + "/catalogue");
    }
}
