package com.classobjectmethod;

public class studentInfo {

//	instance variables
	int id;
	String name;
	int marks;
	
//	Parameterized constructor
	studentInfo(int id,String name,int marks){
		this.id = id;
		this.name = name;
		this.marks = marks;
	}
	
//	method for calculateGrade
	public String calculateGrade() {
		if(marks >=0 && marks <=40) {
			return "c";
		}else if(marks >= 41 && marks <= 70) {
			return "B";
		}else if(marks >=71 && marks <=100){
			return "A";
		}
		return "Fail";
	}
	
//	method for display
	void display() {
		System.out.printf("Student id : "+ id +
				", Name : "+name +
				", Grade : "+calculateGrade());
		System.out.println();
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		studentInfo s = new studentInfo(100,"Akshay",10);
		s.display();
		studentInfo a = new studentInfo(200,"Srikanth",55);
		a.display();
		studentInfo x = new studentInfo(300,"Pavan",91);
		x.display();
		studentInfo e = new studentInfo(400, "Ram", -20);
		e.display();
	}

}
