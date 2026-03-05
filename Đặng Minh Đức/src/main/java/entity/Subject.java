
package entity;

import jakarta.persistence.*;

@Entity
@Table(name="subject_t")
public class Subject {

@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private int subject_id;

private String subject_code;

private String subject_name;

private int credit;

public int getSubject_id(){return subject_id;}
public void setSubject_id(int v){subject_id=v;}

public String getSubject_code(){return subject_code;}
public void setSubject_code(String v){subject_code=v;}

public String getSubject_name(){return subject_name;}
public void setSubject_name(String v){subject_name=v;}

public int getCredit(){return credit;}
public void setCredit(int v){credit=v;}
}
