package tech.sire.surface.service;


import java.util.List;

import tech.sire.surface.entities.Point;
import tech.sire.surface.enums.FigureType;
import tech.sire.surface.utilities.OperationUtilities;

public class CircleService extends OperationUtilities implements SurfaceServices {

    @Override
    public double calculate(List<Point> pointList) {
        double diameter = this.operation(pointList.get(0), pointList.get(1));
        this.save(FigureType.CIRCLE, pointList);
       return Math.pow((diameter / 2), 2)*Math.PI;

    }

    @Override
    public void read() {
        super.read();

    }
}
