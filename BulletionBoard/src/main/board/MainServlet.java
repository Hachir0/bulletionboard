package main.board;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;
import java.util.*;

// @WebServlet("/")
@WebServlet(name="MainServlet", urlPatterns = {"/"})
public class MainServlet extends HttpServlet {
    private static List<Post> posts = new ArrayList<>();

    @Override
    public void init() {
        // Загружаем пользователей при старте
        String path = getServletContext().getRealPath("/WEB-INF/users.txt");
        try {
            UserDatabase.loadUsers(path);
        } catch (IOException e) {
            throw new RuntimeException("Ошибка загрузки пользователей", e);
        }
    }

    public static void addPost(Post post) {
        posts.add(post);
    }

    public static void deletePost(int id, String user) {
        posts.removeIf(p -> p.getId() == id && p.getAuthor().equals(user));
        
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String path = req.getRequestURI();
        
        if (path.endsWith(".css")) {
            return;
        }
        req.setAttribute("posts", posts);
        RequestDispatcher rd = req.getRequestDispatcher("/WEB-INF/index.jsp");
        rd.forward(req, resp);
    }
}
