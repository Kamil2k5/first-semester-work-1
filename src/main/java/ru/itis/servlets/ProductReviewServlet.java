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
import java.util.List;

@WebServlet("/productReview")
public class ProductReviewServlet extends HttpServlet {

    private ProductService productService;
    private ReviewService reviewService;

    private static int begin;
    private static int end;
    private static int viewConst = 5;

    @Override
    public void init(ServletConfig servletConfig){
        this.productService = (ProductService) servletConfig.getServletContext().getAttribute("productService");
        this.reviewService = (ReviewService) servletConfig.getServletContext().getAttribute("reviewService");
        begin = 0;
        end = viewConst;
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String productId = req.getParameter("product_id");
        req.setAttribute("neededProduct", productService.getProdById(req.getParameter("product_id")));



        String param = req.getParameter("inc");
        if (param != null) {
            if (param.equals("inc")) {
                begin += viewConst;
                end += viewConst;
            } else if (param.equals("dec")) {
                begin -= viewConst;
                end -= viewConst;
            }
            if (begin >= reviewService.getReviewCount()){
                end = reviewService.getReviewCount();
                begin = end - viewConst;
            }
            if (begin < 0){
                begin = 0;
                end = viewConst;
            }
        }

        List<Review> reviews = reviewService.getReviews(productId, begin, end);

        req.setAttribute("reviews", reviews);
        req.getRequestDispatcher("/WEB-INF/views/productReview.jsp").forward(req, resp);

    }

}
