
package entity;

import jakarta.persistence.*;

@Entity
@Table(name="student_score_t")
public class Score {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int student_score_id;

@ManyToOne
@JoinColumn(name="student_id")
private Student student;

@ManyToOne
@JoinColumn(name="subject_id")
private Subject subject;

private double score1;
private double score2;

public int getStudent_score_id(){return student_score_id;}
public void setStudent_score_id(int v){student_score_id=v;}

public Student getStudent(){return student;}
public void setStudent(Student v){student=v;}

public Subject getSubject(){return subject;}
public void setSubject(Subject v){subject=v;}

public double getScore1(){return score1;}
public void setScore1(double v){score1=v;}

public double getScore2(){return score2;}
public void setScore2(double v){score2=v;}
}
