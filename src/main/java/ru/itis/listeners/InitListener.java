package ru.itis.listeners;

import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import ru.itis.repositories.*;
import ru.itis.services.*;

@WebListener
public class InitListener implements ServletContextListener {
    @Override
    public void contextInitialized(ServletContextEvent sce) {

        UserRepository userRepository = new JdbcUserRepository();
        SessionRepository sessionRepository = new JdbcSessionRepository();
        ReviewRepository reviewRepository = new JdbcReviewRepository();
        ProductRepository productRepository = new JdbcProductRepository();
        PurchaseRepository purchaseRepository = new JdbcPurchaseRepository();

        SecurityService securityService = new SecurityServiceImpl(userRepository, sessionRepository);
        ProductService productService = new ProductServiceImpl(productRepository);
        ReviewService reviewService = new ReviewServiceImpl(reviewRepository, productRepository);
        PurchaseService purchaseService = new PurchaseServiceImpl(purchaseRepository);

        sce.getServletContext().setAttribute("securityService", securityService);
        sce.getServletContext().setAttribute("productService", productService);
        sce.getServletContext().setAttribute("reviewService", reviewService);
        sce.getServletContext().setAttribute("purchaseService", purchaseService);
    }
}