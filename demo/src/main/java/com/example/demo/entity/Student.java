package com.example.demo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
@Entity
@Table(name="student")
public class Student {
	
	@Id//for primary key
	@GeneratedValue(strategy=GenerationType.IDENTITY)//for auto save
private int rollNo;
	@Column(name="student_name")//optional if no external name,it will create name
private String name;
	@Column(name="student_percent")//optional
private float percent;
	@Column(name="student_branch")//optional
private String branch;
	
public int getRollNo() {
	return rollNo;
}
public void setRollNo(int rollNo) {
	this.rollNo = rollNo;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public float getPercent() {
	return percent;
}
public void setPercent(float percent) {
	this.percent = percent;
}
public String getBranch() {
	return branch;
}
public void setBranch(String branch) {
	this.branch = branch;
}


}
