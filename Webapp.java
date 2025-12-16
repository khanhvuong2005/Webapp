

package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet(name="Webapp", urlPatterns={"/process"})
public class Webapp extends HttpServlet {


  
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
        
    } 

   
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
    throws ServletException, IOException {
       String name = request.getParameter("ten");
        String password = request.getParameter("password");
        PrintWriter out = response.getWriter();
        out.println();
        if(name.equals("Admin")&& password.equals("123")){
            out.println("Login Successfully!!!");
        }else{
            out.println("Login Failled!!");
        }
    }

 
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
