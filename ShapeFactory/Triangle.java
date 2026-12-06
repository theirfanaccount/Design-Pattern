package com.ShapeFactory;

public class Triangle implements Shape {
	double height;
	double base;
	public Triangle(double height,double base) {
		this.height = height;
		this.base = base;
	}
	public double area() {
		
		return 0.5*height*base;
	}
}
