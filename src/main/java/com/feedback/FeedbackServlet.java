package com.feedback;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/submit-feedback")
public class FeedbackServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        String name = escape(request.getParameter("name"));
        String rating = escape(request.getParameter("rating"));
        String comments = escape(request.getParameter("comments"));

        if (name.isBlank() || rating.isBlank()) {
            response.sendError(HttpServletResponse.SC_BAD_REQUEST,
                    "Please provide your name and a rating.");
            return;
        }

        response.setContentType("text/html; charset=UTF-8");
        response.getWriter().println("<!DOCTYPE html><html><head><meta charset='UTF-8'>"
                + "<meta name='viewport' content='width=device-width, initial-scale=1'>"
                + "<title>Feedback Submitted</title><link rel='stylesheet' href='style.css'>"
                + "</head><body><main class='card result'><div class='check'>✓</div>"
                + "<h1>Thank you, " + name + "!</h1>"
                + "<p>Your feedback has been submitted successfully.</p>"
                + "<p><strong>Rating:</strong> " + rating + " / 5</p>"
                + "<p><strong>Your comments:</strong> " + (comments.isBlank() ? "No comments" : comments)
                + "</p><a class='button' href='index.html'>Submit another response</a>"
                + "</main></body></html>");
    }

    private String escape(String value) {
        if (value == null) return "";
        return value.replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;")
                .replace("'", "&#x27;");
    }
}
