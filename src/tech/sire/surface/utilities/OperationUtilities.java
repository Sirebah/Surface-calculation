package tech.sire.surface.utilities;

import tech.sire.surface.entities.Point;

public class OperationUtilities {

    public double operation(Point pointOne, Point pointTwo) {

        double x = Math.pow(pointOne.getX() - pointTwo.getX(), 2);
        double y = Math.pow(pointOne.getY() - pointTwo.getY(), 2);

        return Math.sqrt(x + y);


    }
}
