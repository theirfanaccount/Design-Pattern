package com.ShapeFactory;


public class Lunch {
	public static void main(String[] args) {
		try {
			Shape c = Factory.create("circle", 5);          // 1 value
	        Shape r = Factory.create("rectangle", 4, 6);    // 2 values
	        Shape t = Factory.create("triangle", 10, 3);    // 2 values

	        System.out.println("Circle area:    " + c.area());   
	        System.out.println("Rectangle area: " + r.area());   
	        System.out.println("Triangle area:  " + t.area());   
	 
		}
		catch(IllegalArgumentException e) {
			System.out.println("Error: "+e.getMessage());
		}
		
		
	}
}
