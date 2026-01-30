package com.Coforge.Variable;

public class Local_Variable {
	
	public void calculate() {
		int height = 0;
		height = height + 170;
		System.out.println("Height is :"+ height + "cm");
	}

	public static void main(String[] args) {
		
		Local_Variable a = new Local_Variable();
		a.calculate();

	}

}
