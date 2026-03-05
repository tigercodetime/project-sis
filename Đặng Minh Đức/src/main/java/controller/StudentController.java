
package controller;

import entity.Student;
import jakarta.persistence.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet("/student")
public class StudentController extends HttpServlet {

EntityManagerFactory emf = Persistence.createEntityManagerFactory("sisPU");

protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException{

String code=request.getParameter("code");
String name=request.getParameter("name");
String address=request.getParameter("address");

EntityManager em=emf.createEntityManager();

Student s=new Student();
s.setStudent_code(code);
s.setFull_name(name);
s.setAddress(address);

em.getTransaction().begin();
em.persist(s);
em.getTransaction().commit();

response.sendRedirect("index.jsp");
}
}
