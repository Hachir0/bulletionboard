package main.board;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet("/add")
public class AddPostServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            resp.sendRedirect(req.getContextPath() + "/login.jsp");
            return;
        }

        String title = req.getParameter("title");
        String text = req.getParameter("text");
        String user = (String) session.getAttribute("user");

        MainServlet.addPost(new Post(title, text, user));
        resp.sendRedirect(req.getContextPath() + "/");
        
    }
}
