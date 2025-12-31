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
import java.util.List;

@WebServlet("/catalogue")
public class CatalogueServlet extends HttpServlet {

    private ProductService productService;
    private static int begin;
    private static int end;
    private static int viewConst = 8;

    @Override
    public void init(ServletConfig config) throws ServletException {
        this.productService = (ProductService) config.getServletContext().getAttribute("productService");
        begin = 0;
        end = viewConst;
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException, ServletException {
        List<Product> tempList = this.productService.getAllProds(begin, end);
        req.setAttribute("products", tempList);
        req.setAttribute("prodName", "");
        req.setAttribute("gender", 'u');
        req.setAttribute("age", 'u');
        req.setAttribute("size", "");
        req.setAttribute("category", "");
        req.getRequestDispatcher("/WEB-INF/views/catalogue.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String param = req.getParameter("inc");
        if (param != null) {
            if (param.equals("inc")) {
                begin += viewConst;
                end += viewConst;
            } else if (param.equals("dec")) {
                begin -= viewConst;
                end -= viewConst;
            }
            if (begin >= productService.getProdCnt()){
                end = productService.getProdCnt();
                begin = end - viewConst;
            }
            if (begin < 0){
                begin = 0;
                end = viewConst;
            }
        }

        String name = req.getParameter("prodName");

        Character gender = req.getParameter("gender").charAt(0);

        Character age = req.getParameter("age").charAt(0);

        String product_size = req.getParameter("size");

        String category = req.getParameter("category");

        List<Product> tempList = this.productService.getProductsBySpecs(name, gender, age,
                product_size, category, begin, end);
        req.setAttribute("products", tempList);
        req.setAttribute("prodName", name);
        req.setAttribute("gender", gender);
        req.setAttribute("age", age);
        req.setAttribute("size", product_size);
        req.setAttribute("category", category);
        req.getRequestDispatcher("/WEB-INF/views/catalogue.jsp").forward(req, resp);
    }
}
