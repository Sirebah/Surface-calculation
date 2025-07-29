package tech.sire.surface.service;

import java.util.List;

import tech.sire.surface.entities.Point;
import tech.sire.surface.utilities.OperationUtilities;

public class SurfaceService {

    public double calculate(List<Point> pointList) {
        double surface = 0;
        if (pointList.size() == 2) {

            OperationUtilities operationUtilities = new OperationUtilities();

            double diameter = operationUtilities.operation(pointList.get(0), pointList.get(1));

            surface = Math.pow((diameter / 2), 2);

        }

        return surface;

    }

}
