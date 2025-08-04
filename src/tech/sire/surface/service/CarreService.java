package tech.sire.surface.service;

import java.util.List;

import tech.sire.surface.entities.Figure;
import tech.sire.surface.entities.Point;
import tech.sire.surface.enums.FigureType;
import tech.sire.surface.utilities.OperationUtilities;

public class CarreService extends OperationUtilities implements SurfaceServices {

    @Override
    public double calculate(List<Point> pointList){
        double cote = this.operation(pointList.get(0), pointList.get(1));
        this.save(FigureType.CARRE, pointList);
        return Math.pow(cote, 2);
    }

    @Override
    public void read() {
        super.read();

    }

}
