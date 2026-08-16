package com.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Demo {
	public static void main(String[] args) {
		
		Student s1=new Student();
		s1.setId(5);
		s1.setName("JayShreeRam");
		s1.setMarks(100.00f);
		
		int id = 1;
		String name="ShreeRam";
		 float marks =100;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/17augast","root","root");
Statement statement = con.createStatement();
		//statement.execute("create database 17augast");
		//System.out.println("Database Created ");
		
		//statement.execute("create table student(id int PRIMARY KEY , name varchar(20),marks float)");
		//statement.execute("create table employee(id int PRIMARY KEY , name varchar(20),marks float)");

		// System.out.println("Table is Create");

//		statement.execute("insert into student values(1,'Ram',99.9)");
//		statement.execute("insert into student values(2,'Lakshman',99.8)");
//		statement.execute("insert into student values(3,'Bharat',99.8)");
//		statement.execute("insert into student values(4,'Shatrughan',99.7)");
		
//		statement.execute("insert into employee values(1,'Ram',99.9)");
//		statement.execute("insert into employee values(2,'Lakshman',99.8)");
//		statement.execute("insert into employee values(3,'Bharat',99.8)");
//		statement.execute("insert into employee values(4,'Shatrughan',99.7)");
		
		statement.execute("insert into student values('"+id+"','"+name+"','"+marks+"')");
		statement.execute("insert into student values('"+s1.getId()+"','"+s1.getName()+"','"+s1.getMarks()+"')");

		System.out.println("Insert Data");
		 
		}catch(Exception e ) {
			e.printStackTrace();	
			}
	
	}
}
