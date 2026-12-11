package models;

import java.util.ArrayList;

public class Shape {
    // container of Points (e.g. ArrayList<Point>)
    private ArrayList<Point> points = new ArrayList<>();

    // addPoint(Point) - adds to the container
    public void addPoint(Point point){
        points.add(point);
    }

    // calculatePerimeter()
    public double calculatePerimeter(){
        double perimeter = 0;
        int size = points.size();
        if (size < 2){
            return 0;
        }
        for (int i = 0; i < size; i++){
            Point current = points.get(i);
            Point next = points.get((i+1) % size);
            perimeter += current.distance(next);
        }
    return perimeter;
    }

    // getAverageSide()
    public double getAverageSide(){
        int size = points.size();
        if (size < 2){
            return 0;
        }
        return calculatePerimeter()/size;
    }

    // getLongestSide()
    public double getLongestSide(){
        double maxSide = 0;
        int size = points.size();
        if (size < 2){
            return 0;
        }
        for (int i = 0; i < size; i++){
            Point current = points.get(i);
            Point next = points.get((i+1)%size);
            double distance = current.distance(next);
            if (distance > maxSide) {
                maxSide = distance;
            }
        }
        return maxSide;
    }
}
