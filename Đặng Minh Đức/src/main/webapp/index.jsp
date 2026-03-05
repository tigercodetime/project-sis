
<%@ page import="jakarta.persistence.*,entity.*,java.util.*" %>

<%
EntityManagerFactory emf = Persistence.createEntityManagerFactory("sisPU");
EntityManager em = emf.createEntityManager();

List<Score> list = em.createQuery("select s from Score s", Score.class).getResultList();

double finalScore;
String grade;
%>

<h2>Student Information System</h2>

<a href="addStudent.jsp">+ Student</a>
<a href="addScore.jsp">+ Score</a>

<table border="1">
<tr>
<th>Id</th>
<th>Student Id</th>
<th>Student Name</th>
<th>Subject Name</th>
<th>Score1</th>
<th>Score2</th>
<th>Credit</th>
<th>Grade</th>
</tr>

<%
for(Score s:list){

finalScore = 0.3*s.getScore1()+0.7*s.getScore2();

if(finalScore>=8) grade="A";
else if(finalScore>=6) grade="B";
else if(finalScore>=4) grade="D";
else grade="F";
%>

<tr>
<td><%=s.getStudent_score_id()%></td>
<td><%=s.getStudent().getStudent_code()%></td>
<td><%=s.getStudent().getFull_name()%></td>
<td><%=s.getSubject().getSubject_name()%></td>
<td><%=s.getScore1()%></td>
<td><%=s.getScore2()%></td>
<td><%=s.getSubject().getCredit()%></td>
<td><%=grade%></td>
</tr>

<%
}
%>

</table>
