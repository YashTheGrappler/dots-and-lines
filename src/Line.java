package learning;

import java.io.*;

class Line implements Serializable{
	private double k;
	private double b;
	private boolean isVertical; 
    private int verticalX; 
  
    Line(Point p1, Point p2){
    	if(p1.getX() > p2.getX()) {
    		Point temp = p1;
    		p1 = p2;
    		p2 = temp;
    	}
    	double x1 = p1.getX();
        double deltaX = p2.getX() - x1;
        if(deltaX == 0) {
        	this.k = Double.POSITIVE_INFINITY;
        	this.b = Double.NaN;
        	this.isVertical = true;
        	this.verticalX = (int)x1;
        }else {
        	double y1 = p1.getY();
        	double deltaY = p2.getY() - y1;
        	this.k = deltaY / deltaX;  
            this.b = y1 - this.k * x1;
            this.isVertical = false;
            this.verticalX = 0;
        }
    }
  
    Line(){}
  
    boolean isPointOnLine(Point p) {
    	return this.isVertical? this.verticalX == p.getX(): this.k*p.getX() + b == p.getY();
    }
    
    public double getK() {
    	return this.k;
    }
  
    public double getB() {
    	return this.b;
    }
    
    public String toString() {
    	if(isVertical) {
    		return "Vertical line x - " + verticalX;
    	}else {
    		return "Line - " + this.k + "*x + " + this.b;
    	}
    }	
    	
    public boolean equals(Object o) {
    	return isVertical? this.verticalX == ((Line)o).verticalX : this.k == ((Line)o).k && this.b == ((Line)o).b;
    }
  
    public int hashCode() {
    	return isVertical? Integer.hashCode(verticalX): Double.hashCode(k) * 31 + Double.hashCode(b);
    }
}