package learning;

import java.io.*;

class Point implements Serializable{
	private int x;
	private int y;
  
	Point(int x, int y){
		this.x = x;
		this.y = y;
	}
  
	Point(){}
  
	public int getX() {
		return this.x;
	}
	
	public int getY() {
		return this.y;
	}
	
	public String toString() {
		return "Point (" + this.x + ", " + this.y + ")";
	}
  
	public boolean equals(Object o) {
		return this.x == ((Point)o).x && this.y == ((Point)o).y;
	}
  
	public int hashCode() {
		return Integer.hashCode(x) * 31 + Integer.hashCode(y);
	}
}