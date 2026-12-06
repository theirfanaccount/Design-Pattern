package com.ShapeFactory;

public class Rectangle implements Shape{
	double length;
	double breath;
	public Rectangle(double length,double breath) {
		this.length = length;
		this.breath = breath;
	}
	public double area() {
		return length*breath;
	}
}
