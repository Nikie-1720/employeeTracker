package controller;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import dao.UserDAO;
import model.User;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
 protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
     User u = new User();
     u.setName(req.getParameter("name"));
     u.setEmail(req.getParameter("email"));
     u.setPassword(req.getParameter("password"));

     new UserDAO().register(u);
     resp.sendRedirect("login.jsp");
 }
}
