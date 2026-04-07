package model;

public class House {
    private double area;
    private int floor;

    public House(int floor, double area) {
        this.floor = floor;
        this.area = area;
    }

    public double getArea() {
        return area;
    }

    public int getFloor() {
        return floor;
    }
}
