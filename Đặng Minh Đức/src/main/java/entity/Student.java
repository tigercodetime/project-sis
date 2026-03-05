
package entity;

import jakarta.persistence.*;

@Entity
@Table(name="student_t")
public class Student {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int student_id;

private String student_code;

private String full_name;

private String address;

public int getStudent_id(){return student_id;}
public void setStudent_id(int v){student_id=v;}

public String getStudent_code(){return student_code;}
public void setStudent_code(String v){student_code=v;}

public String getFull_name(){return full_name;}
public void setFull_name(String v){full_name=v;}

public String getAddress(){return address;}
public void setAddress(String v){address=v;}
}
