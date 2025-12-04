package com.example.quadtree;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        QuadTree qt = new QuadTree(new Rectangle(0, 0, 100, 100), 4);

        qt.insert(new Point(10, 20));
        qt.insert(new Point(50, 50));
        qt.insert(new Point(75, 10));
        qt.insert(new Point(60, 85));
        qt.insert(new Point(15, 30));

        Rectangle search = new Rectangle(0, 0, 50, 50);
        List<Point> results = qt.query(search);

        System.out.println("Поиск точек в области 0..50 по обеим осям:");
        for (Point p : results) System.out.println(p);
    }
}