package tech.sire.surface.service;


import java.util.List;

import tech.sire.surface.entities.Point;

public interface SurfaceServices {
    double calculate(List<Point> pointList);
    void read();
}
