package models;

import java.util.ArrayList;

public class Shape {
    private ArrayList<Point> points;

    public Shape() {
        points = new ArrayList<>();
    }

    public void addPoint(Point point) {
        points.add(point);
    }

    public double calculatePerimeter() {
        double perimeter = 0;

        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next;
            if (i == points.size() - 1) {
                next = points.get(0);
            } else {
                next = points.get(i + 1);
            }
            perimeter += current.distance(next);
        }

        return perimeter;
    }

    public double getAverageSide() {
        if (points.size() == 0) {
            return 0;
        }
        return calculatePerimeter() / points.size();
    }

    public double getLongestSide() {
        double max = 0;

        for (int i = 0; i < points.size(); i++) {
            Point current = points.get(i);
            Point next;
            if (i == points.size() - 1) {
                next = points.get(0);
            } else {
                next = points.get(i + 1);
            }

            double side = current.distance(next);
            if (side > max) {
                max = side;
            }
        }

        return max;
    }
}
