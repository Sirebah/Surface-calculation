package tech.sire.surface.entities;

import java.util.List;

import tech.sire.surface.enums.FigureType;

public class Figure {
    int id;
    FigureType name;
    List<Point> pointList;

    public Figure() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public FigureType getName() {
        return name;
    }

    public void setName(FigureType name) {
        this.name = name;
    }

    public List<Point> getPointList() {
        return pointList;
    }

    public void setPointList(List<Point> pointList) {
        this.pointList = pointList;
    }
}
