
package controller;

import entity.*;
import jakarta.persistence.*;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.WebServlet;
import java.io.IOException;

@WebServlet("/score")
public class ScoreController extends HttpServlet {

EntityManagerFactory emf = Persistence.createEntityManagerFactory("sisPU");

protected void doPost(HttpServletRequest request,HttpServletResponse response)throws ServletException,IOException{

int studentId=Integer.parseInt(request.getParameter("student"));
int subjectId=Integer.parseInt(request.getParameter("subject"));
double score1=Double.parseDouble(request.getParameter("score1"));
double score2=Double.parseDouble(request.getParameter("score2"));

EntityManager em=emf.createEntityManager();

Student student=em.find(Student.class,studentId);
Subject subject=em.find(Subject.class,subjectId);

Score sc=new Score();
sc.setStudent(student);
sc.setSubject(subject);
sc.setScore1(score1);
sc.setScore2(score2);

em.getTransaction().begin();
em.persist(sc);
em.getTransaction().commit();

response.sendRedirect("index.jsp");
}
}
