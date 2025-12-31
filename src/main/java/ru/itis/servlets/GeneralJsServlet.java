package ru.itis.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

@WebServlet("/js")
public class GeneralJsServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        String jsPath = "C:\\Users\\kamil\\IdeaProjects\\servletsExample" +
                "\\src\\main\\webapp\\WEB-INF\\js\\script.js";

        resp.setContentType("text/js");

        try (FileInputStream fis = new FileInputStream(jsPath);
             OutputStream out = resp.getOutputStream()){

            byte[] buffer = new byte[1024];
            int bytesRead;

            while ((bytesRead = fis.read(buffer)) != -1){
                out.write(buffer, 0, bytesRead);
            }
        }
    }
}
