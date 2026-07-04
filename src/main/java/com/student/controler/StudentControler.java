package com.student.controler; // Single 'l' package name match

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.student.dao.StudentDao; // Small case import match
import com.student.dto.StudentDto; // Small case import match

@WebServlet("/students")
public class StudentControler extends HttpServlet { // Single 'l' class name match
    
    private StudentDao studentDao;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        
        try {
            if (studentDao == null) {
                studentDao = new StudentDao();
            }
            
            List<StudentDto> list = studentDao.fetchall();
            
            // Modern & Premium UI Styling Injection
            out.print("<html><head><title>Student Dashboard</title><style>");
            out.print("* { margin: 0; padding: 0; box-sizing: border-box; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }");
            out.print("body { background-color: #f4f6f9; padding: 40px; display: flex; justify-content: center; align-items: flex-start; min-height: 100vh; }");
            out.print(".wrapper { width: 100%; max-width: 950px; background: #ffffff; padding: 35px; border-radius: 12px; box-shadow: 0 8px 24px rgba(0,0,0,0.06); }");
            out.print(".header-area { display: flex; justify-content: space-between; align-items: center; margin-bottom: 30px; border-bottom: 2px solid #e2e8f0; padding-bottom: 15px; }");
            out.print("h2 { color: #1e3a8a; font-weight: 600; font-size: 24px; }");
            out.print(".back-btn { background-color: #4b5563; color: white; padding: 10px 18px; border: none; border-radius: 6px; font-weight: 600; text-decoration: none; font-size: 14px; transition: background 0.2s ease; display: inline-block; }");
            out.print(".back-btn:hover { background-color: #374151; }");
            out.print("table { width: 100%; border-collapse: collapse; margin-top: 15px; font-size: 15px; text-align: left; background: #ffffff; overflow: hidden; border-radius: 8px; }");
            out.print("th { background-color: #2563eb; color: white; padding: 16px; font-weight: 600; text-transform: uppercase; font-size: 13px; letter-spacing: 0.5px; }");
            out.print("td { padding: 16px; border-bottom: 1px solid #e2e8f0; color: #374151; font-size: 14px; }");
            out.print("tr:hover { background-color: #f8fafc; transition: background 0.2s ease; }");
            out.print("tr:nth-child(even) { background-color: #fafafa; }");
            out.print(".id-badge { font-weight: bold; color: #2563eb; background: #eff6ff; padding: 4px 10px; border-radius: 4px; }");
            out.print("</style></head><body>");
            
            out.print("<div class='wrapper'>");
            out.print("<div class='header-area'>");
            out.print("<h2>Student Management System Dashboard</h2>");
            // Look clean fix formatting arrow icon parameter update
            out.print("<a href='/StudentApp1/index.html' class='back-btn'>&larr; Go Back to Home</a>");
            out.print("</div>");
            
            out.print("<table>");
            out.print("<thead><tr><th>ID</th><th>Name</th><th>Course</th><th>Email</th></tr></thead>");
            out.print("<tbody>");
            
            for (StudentDto s : list) {
                out.print("<tr>");
                out.print("<td><span class='id-badge'>" + s.getId() + "</span></td>");
                out.print("<td>" + s.getName() + "</td>");
                out.print("<td>" + s.getCourse() + "</td>");
                out.print("<td>" + s.getEmail() + "</td>");
                out.print("</tr>");
            }
            
            out.print("</tbody></table>");
            out.print("</div></body></html>");
            
        } catch (Exception e) {
            out.print("<h3>Backend Connection Error:</h3> <pre>");
            e.printStackTrace(out);
            out.print("</pre>");
        }
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String redirectMsg = "";
        try {
            if (studentDao == null) {
                studentDao = new StudentDao();
            }
            
            String action = request.getParameter("action");
            
            if (action != null && action.equals("DELETE")) {
                int id = Integer.parseInt(request.getParameter("id"));
                studentDao.deleteStudent(id);
                redirectMsg = "deleted"; // System alert tag set
            } else {
                String name = request.getParameter("name");
                String course = request.getParameter("course");
                String email = request.getParameter("email");
                
                StudentDto student = new StudentDto();
                student.setName(name);
                student.setCourse(course);
                student.setEmail(email);
                
                studentDao.insertStudent(student);
                redirectMsg = "added"; // System alert tag set
            }
            
            // Post operations directly home forms varti redirect hotil banners validation parameters pass karun!
            response.sendRedirect("/StudentApp1/index.html?msg=" + redirectMsg); 
            
        } catch (Exception e) {
            response.setContentType("text/html");
            PrintWriter out = response.getWriter();
            out.print("<h3>POST Error:</h3> <pre>");
            e.printStackTrace(out);
            out.print("</pre>");
        }
    }
}