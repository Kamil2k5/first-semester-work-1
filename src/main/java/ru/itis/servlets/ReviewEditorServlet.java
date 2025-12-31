package ru.itis.servlets;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.itis.models.Review;
import ru.itis.services.ProductService;
import ru.itis.services.ReviewService;

import java.io.IOException;

@WebServlet("/editReview")
public class ReviewEditorServlet extends HttpServlet {

    private ReviewService reviewService;
    private ProductService productService;

    @Override
    public void init(ServletConfig servletConfig) {
        this.reviewService = (ReviewService) servletConfig.getServletContext().getAttribute("reviewService");
        this.productService = (ProductService) servletConfig.getServletContext().getAttribute("productService");
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Review review = (Review) reviewService.getReviewById(Long.parseLong(req.getParameter("reviewId")));
        req.setAttribute("review", review);
        req.getRequestDispatcher("WEB-INF/views/reviewEditor.jsp").forward(req, resp);

    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        Review review = (Review) reviewService.getReviewById(Long.parseLong(req.getParameter("reviewId")));

        String operation = req.getParameter("operation");

        if (operation.equals("editing")){
            String newText = req.getParameter("reviewText");
            int mark = Integer.parseInt(req.getParameter("mark"));
            reviewService.updateReviewMark(review.getUserName(), review.getProductName(), mark);
            reviewService.updateReviewText(review.getUserName(), review.getProductName(), newText);
        }
        else if(operation.equals("deleting")){
            reviewService.removeReview(review.getUserName(), review.getProductName());
        }
        resp.sendRedirect(req.getContextPath() + "/catalogue");
    }
}
