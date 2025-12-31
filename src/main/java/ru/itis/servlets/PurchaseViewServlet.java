package ru.itis.servlets;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import ru.itis.models.Product;
import ru.itis.models.Purchase;
import ru.itis.models.User;
import ru.itis.services.ProductService;
import ru.itis.services.PurchaseService;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/allPurchases")
public class PurchaseViewServlet extends HttpServlet {

    private PurchaseService purchaseService;
    private ProductService productService;

    private int begin;
    private int end;
    private int viewConst = 1;

    @Override
    public void init(ServletConfig servletConfig){
        this.purchaseService = (PurchaseService) servletConfig.getServletContext().getAttribute("purchaseService");
        this.productService = (ProductService) servletConfig.getServletContext().getAttribute("productService");
        begin = 0;
        end = viewConst;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        User user = (User) req.getAttribute("user");

        if (!user.getUsername().equals("PYT0N1N")){
            resp.setStatus(403);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        User user = (User) req.getAttribute("user");

        if (!user.getUsername().equals("PYT0N1N")){
            resp.setStatus(403);
            return;
        }

        String param = req.getParameter("inc");
        if (param != null) {
            if (param.equals("inc")) {
                begin += viewConst;
                end += viewConst;
            } else if (param.equals("dec")) {
                begin -= viewConst;
                end -= viewConst;
            }
            if (begin >= purchaseService.getPurchasesCount()){
                end = purchaseService.getPurchasesCount();
                begin = end - viewConst;
            }
            if (begin < 0){
                begin = 0;
                end = viewConst;
            }
        }

        List<Purchase> purchases = purchaseService.getAllPurchases(begin, end);
        List<Product> products = new ArrayList<>();

        for (int i  = 0; i < purchases.size(); i++){
            products.add(productService.getProdById(purchases.get(i).getProductId()));
        }


        req.setAttribute("purchases", purchases);
        req.setAttribute("products", products);

        req.getRequestDispatcher("WEB-INF/views/purchasesView.jsp").forward(req, resp);
    }
}
