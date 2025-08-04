package tech.sire.surface.service;


import java.util.List;

import tech.sire.surface.entities.Point;
import tech.sire.surface.enums.FigureType;
import tech.sire.surface.utilities.OperationUtilities;

public class TriangleService extends OperationUtilities implements SurfaceServices {
    @Override
    public double calculate(List<Point> pointList) {
        double base = this.operation(pointList.get(0), pointList.get(1));
        double height = this.operation(pointList.get(0), pointList.get(2));
        this.save(FigureType.TRIANGLE, pointList);
        return  (base*height)/2;
    }

    @Override
    public void read() {
        super.read();

    }
}
