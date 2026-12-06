package com.ShapeFactory;

public class Factory {
	public static Shape create(String userShape,double... dims) {
		if(userShape.equalsIgnoreCase("Circle")) {
			checkDims(userShape, dims, 1);
			return new Circle(dims[0]);
		}
		else if(userShape.equalsIgnoreCase("Rectangle")) {
			checkDims(userShape, dims, 2);
			return new Rectangle(dims[0],dims[1]);
		}
		else if(userShape.equalsIgnoreCase("triangle")) {
			checkDims(userShape, dims, 2);
			return new Triangle(dims[0],dims[1]);
		}
		throw new IllegalArgumentException("Unknown shape: " + userShape);
		
		
	}
	private static void checkDims(String userShape, double[] dims, int expected) {
        if (dims.length != expected) {
            throw new IllegalArgumentException(
            	userShape + " needs " + expected + " value(s) but got " + dims.length);
        }
    }
}
