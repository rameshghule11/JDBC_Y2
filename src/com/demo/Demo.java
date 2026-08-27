package com.demo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

public class Demo {
	public static void main(String[] args) {
		
		Student s1=new Student();
		s1.setId(5);
		s1.setName("JayShreeRam");
		s1.setMarks(100.00f);
		
		Student s2=new Student();
		s2.setId(6);
		s2.setName("ShreeRam");
		s2.setMarks(100.10f);

		Student s3=new Student();
		s3.setId(7);
		s3.setName("SitaRam");
		s3.setMarks(100.09f);
		
		Student s4=new Student();
		s4.setId(8);
		s4.setName("RadhaKrushna");
		s4.setMarks(100.10f);
		
		Student s5=new Student();
		s5.setId(9);
		s5.setName("HanumanDada");
		s5.setMarks(100.11f);
		
		Student s6=new Student();
		s6.setId(10);
		s6.setName("ShreeGanesha");
		s6.setMarks(100.11f);
		
		
		ArrayList<Student> students=new ArrayList<Student>();
		
		students.add(s1);
		students.add(s2);
		students.add(s3);
		students.add(s4);
		students.add(s5);
		students.add(s6);
		
		// List<Student> student=Arrays.asList(s1,s2,s3,s4,s5,s6);
		
		
		
		
//Iterator<Student>itr=students.iterator();		)
//	while(itr.hasNext()) {
//		System.out.println(itr.next());
//		
//	}
		
		
//		int id = 1;
//		String name="ShreeRam";
//		 float marks =100;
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
		
		//statement.execute("insert into student values('"+id+"','"+name+"','"+marks+"')");
		//statement.execute("insert into student values('"+s1.getId()+"','"+s1.getName()+"','"+s1.getMarks()+"')");

//		for(Student s:students) {
//			statement.execute("insert into student values('"+s.getId()+"','"+s.getName()+"','"+s.getMarks()+"')");
//		}
//		
//		System.out.println("Insert Data");
         // statement.execute("update student set name='ShreeGaneshaa'where id =10");
		
		//statement.execute("update student set name='ShreeRamBhaktHanuDA' where id=9");)
		 //System.out.println("Updated");

//	statement.execute("delete from student where id=1");
//   		statement.execute("delete from student where id=2");
//   		statement.execute("delete from student where id=3");
//   		statement.execute("delete from student where id=4");
//   		statement.execute("delete from student where id=5");
//   		System.out.println("Delete Success Full");

//  		statement.execute("insert into student values(1,'ShreeRam',100.10)");
// 	     	statement.execute("insert into student values(2,'HanumanDada',100.11)");
//  		statement.execute("insert into student values(3,'Shtrughan',99.9)");
//		    statement.execute("insert into student values(4,'Lakshman',100.9)");
//   		statement.execute("insert into student values(5,'Bharat',100.9)");
   		
   		// System.out.println("Data Inserted");
   		

ResultSet rs=statement.executeQuery("select * from student ");
while(rs.next()) {
	int id=rs.getInt("id");
    String name=rs.getString("name");
	float marks=rs.getFloat("marks");
	
	System.out.println(id); System.out.println(name) ;System.out.println(marks);
	
	System.out.println("--------------------------------------------------------");
}
		}catch(Exception e ) {
			e.printStackTrace();	
			}
	
	}
}
