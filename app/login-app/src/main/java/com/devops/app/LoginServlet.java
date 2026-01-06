package com.devops.app;
import jakarta.servlet.*; import jakarta.servlet.http.*;
import java.io.*; import java.sql.*;
public class LoginServlet extends HttpServlet {
 protected void doPost(HttpServletRequest r,HttpServletResponse s)throws IOException{
  try(Connection c=DBUtil.getConnection()){
   PreparedStatement p=c.prepareStatement(
   "select * from users where username=? and password=?");
   p.setString(1,r.getParameter("username"));
   p.setString(2,r.getParameter("password"));
   ResultSet rs=p.executeQuery();
   if(rs.next()){ r.getSession().setAttribute("user",r.getParameter("username"));
    s.sendRedirect("welcome.jsp"); }
   else s.sendRedirect("login.jsp");
  } catch(Exception e){ throw new RuntimeException(e); }
 }
}