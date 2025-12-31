package ru.itis.servlets;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.itis.models.Product;
import ru.itis.models.Review;
import ru.itis.models.User;
import ru.itis.services.ProductService;
import ru.itis.services.ReviewService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/allAccountReviews")
public class AllAccountReviewsServlet extends HttpServlet {

    private ReviewService reviewService;
    private ProductService productService;

    private static int begin;
    private static int end;
    private static int viewConst = 5;

    @Override
    public void init(ServletConfig servletConfig) {
        this.reviewService = (ReviewService) servletConfig.getServletContext().getAttribute("reviewService");
        this.productService = (ProductService) servletConfig.getServletContext().getAttribute("productService");
        begin = 0;
        end = viewConst;
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        User currentUser = (User) req.getAttribute("user");
        List<Review> reviews = reviewService.getReviewsByUsername(currentUser.getUsername(), begin, end);
        List<Product> products = new ArrayList<>();

        for (int i = 0; i < reviews.size(); i++){
            products.add(productService.getProdById(reviews.get(i).getProductId()));
        }
        //System.out.println(reviews.size());
        req.setAttribute("reviews", reviews);
        req.setAttribute("products", products);
        req.getRequestDispatcher("WEB-INF/views/allAccReviews.jsp").forward(req, resp);
    }
}
