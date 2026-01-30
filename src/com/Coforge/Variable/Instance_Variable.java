package com.Coforge.Variable;

public class Instance_Variable {
  public int rollNum;
  public String name;

  public int totalMarks;
  public int number;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Instance_Variable in = new Instance_Variable();
		in.rollNum = 100891;
		in.name = "Vanshika";
		in.totalMarks = 480;
		in.number = 10012;
		
		System.out.println(in.rollNum);
		System.out.println(in.name);
		System.out.println(in.totalMarks);
		System.out.println(in.number);


	}

}
