package tech.sire.surface.service;

import java.util.List;

import tech.sire.surface.entities.Point;
import tech.sire.surface.enums.FigureType;
import tech.sire.surface.utilities.OperationUtilities;

public class RectangleService extends OperationUtilities implements SurfaceServices {

    @Override
    public double calculate(List<Point> pointList) {
        System.out.println("pointlist taille"+pointList.size());
        double longueur = this.operation(pointList.get(0), pointList.get(1));
        double largeur = this.operation(pointList.get(2), pointList.get(3));
        this.save(FigureType.RECTANGLE, pointList);
        return longueur * largeur;
    }

    public void read() {
        super.read();
    }
}
