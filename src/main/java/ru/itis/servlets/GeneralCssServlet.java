package ru.itis.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

@WebServlet("/css")
public class GeneralCssServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String cssPath = "C:\\Users\\kamil\\IdeaProjects\\servletsExample" +
                "\\src\\main\\webapp\\WEB-INF\\css\\style.css";

        resp.setContentType("text/css");

        try (FileInputStream fis = new FileInputStream(cssPath);
             OutputStream out = resp.getOutputStream()){

            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1){
                out.write(buffer, 0, bytesRead);
            }
        }
    }
}
