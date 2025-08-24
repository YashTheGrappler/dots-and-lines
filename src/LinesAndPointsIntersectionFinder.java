package learning;

import java.io.*;
import java.util.*;

class LinesAndPointsIntersectionFinder implements Serializable{
	private Set<Point> points;
	private Set<Line> lines;
	private Map<Point, Integer> numberOfLinesPassingThroughtPoint;
	private Map<Line, Integer> numberOfPointsOnLine;
	
	LinesAndPointsIntersectionFinder(Set<Point> points) {
		this.points = points;
		this.findLines();
		this.findIntersections();
	}
	
	LinesAndPointsIntersectionFinder() {
		this.points = new HashSet<>();
		this.lines = new HashSet<>();
		this.numberOfLinesPassingThroughtPoint = new HashMap<>();
		this.numberOfPointsOnLine = new HashMap<>();
	}
	
	private void findLines() {
		Set<Line> lines = new HashSet<>();
		int pointsLenght = this.points.size();
		if(pointsLenght < 2) {
			this.lines = lines;
		}
		Point[] pointsTmp = this.points.toArray(new Point[pointsLenght]);
		
		for (int firstPointIndex = 0; firstPointIndex < pointsLenght; firstPointIndex++) {
			for (int secondPointIndex = firstPointIndex + 1; secondPointIndex < pointsLenght; secondPointIndex++) {
				lines.add(new Line(pointsTmp[firstPointIndex], pointsTmp[secondPointIndex]));
			}
		}
		this.lines = lines;
	}
	
	private void findIntersections() {
		HashMap <Point, Integer> numberOfLinesPassingThroughtPoint = new HashMap<>();
		HashMap <Line, Integer> numberOfPointsOnLine = new HashMap<>();
		int linesCount;
		for(Point point : this.points) {
			linesCount = 0;
			for(Line line : this.lines) {
				if(line.isPointOnLine(point)) {
					linesCount++;
					numberOfPointsOnLine.merge(line, 1, Integer::sum);
				}
			}
			numberOfLinesPassingThroughtPoint.put(point, linesCount);
		}
		this.numberOfLinesPassingThroughtPoint = numberOfLinesPassingThroughtPoint;
		this.numberOfPointsOnLine = numberOfPointsOnLine;
	}
	
	void serializeTo(String path) throws Exception{
		Controller.outputDirectoryCheck(path);
		try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
			oos.writeObject(this);
			System.out.println("Save success");
		} catch (Exception e) {
			System.out.println("Save error");
			throw e;
		}
	}
	
	static LinesAndPointsIntersectionFinder deserializeFrom(String path) throws Exception{
		try(ObjectInputStream oin = new ObjectInputStream(new FileInputStream(path))) {
			LinesAndPointsIntersectionFinder intersections = (LinesAndPointsIntersectionFinder) oin.readObject();
			System.out.println("Load success");
			return intersections;
		}catch(Exception e) {
			System.out.println("Load error");
			throw e;
		}
	}
	
	boolean addPoint(Point p) {
		if(this.points.add(p)) {
			this.findLines();
			this.findIntersections();
			return true;
		}else {
			return false;
		}
	}
	
	boolean removePoint(Point p) {
		if(this.points.remove(p)) {
			this.findLines();
			this.findIntersections();
			return true;
		}else {
			return false;
		}
	}
	
	void setPoints(Set<Point> points) {
		this.points = points;
		this.findLines();
		this.findIntersections();
	}
	
	Set<Point> getPoints() {
		return this.points;
	}
	
	Set<Line> getLines() {
		return this.lines;
	}
	
	Map<Point, Integer> getNumberOfLinesPassingThroughtPoint() {
		return this.numberOfLinesPassingThroughtPoint;
	}
	
	Map<Line, Integer> getNumberOfPointsOnLine() {
		return this.numberOfPointsOnLine;
	}
	
	public String toString() {
		return this.numberOfLinesPassingThroughtPoint + "\n" + this.numberOfPointsOnLine;
	}
}