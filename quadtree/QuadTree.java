package com.example.quadtree;

import java.util.ArrayList;
import java.util.List;

public class QuadTree {
    private Rectangle boundary;         //прямоугольник теккущего узла
    private int capacity;               //вместимость
    private List<Point> points;
    private boolean divided = false;    //резделен ли узел на 4 детей

    private QuadTree nw, ne, sw, se;

    public QuadTree(Rectangle boundary, int capacity) {
        this.boundary = boundary;
        this.capacity = capacity;
        this.points = new ArrayList<>();
    }
    //вставляем в область и проверяем
    public boolean insert(Point p) {
        if (!boundary.contains(p)) return false;

        if (points.size() < capacity) {
            points.add(p);
            return true;
        }

        if (!divided) subdivide();

        return nw.insert(p) || ne.insert(p) || sw.insert(p) || se.insert(p);
    }

    private void subdivide() {
        double x = boundary.x;
        double y = boundary.y;
        double w = boundary.w / 2;
        double h = boundary.h / 2;

        nw = new QuadTree(new Rectangle(x, y, w, h), capacity);
        ne = new QuadTree(new Rectangle(x + w, y, w, h), capacity);
        sw = new QuadTree(new Rectangle(x, y + h, w, h), capacity);
        se = new QuadTree(new Rectangle(x + w, y + h, w, h), capacity);

        divided = true;
    }

    public List<Point> query(Rectangle range) {
        List<Point> found = new ArrayList<>();

        if (!boundary.intersects(range)) return found;

        for (Point p : points) {
            if (range.contains(p)) found.add(p);
        }

        if (divided) {
            found.addAll(nw.query(range));
            found.addAll(ne.query(range));
            found.addAll(sw.query(range));
            found.addAll(se.query(range));
        }

        return found;
    }
}