package com.example.quadtree;

public class Rectangle {
    public double x, y, w, h;

    public Rectangle(double x, double y, double w, double h) {
        this.x = x;
        this.y = y;
        this.w = w;
        this.h = h;
    }

    public boolean contains(Point p) {
        return p.x >= x && p.x <= x + w && p.y >= y && p.y <= y + h;
    }

    public boolean intersects(Rectangle other) {
        return !(other.x > x + w || other.x + other.w < x || other.y > y + h || other.y + other.h < y);
    }
}