package tech.sire.surface.utilities;

import java.util.ArrayList;
import java.util.List;

import tech.sire.surface.entities.Point;

public class PointMapper {

    public List<Point> coordinatesToPoints(List<Integer> coordinates) {
        List<Point> points = new ArrayList<>();
        if (coordinates.size() == 4) {

            Point pointOne = new Point();
            pointOne.setX(coordinates.getFirst());
            pointOne.setY(coordinates.get(1));
            points.add(pointOne);
            Point pointTwo = new Point();
            pointTwo.setX(coordinates.get(2));
            pointTwo.setY(coordinates.get(3));
            points.add(pointTwo);

        }
        if (coordinates.size() == 6) {

            points.add(new Point(coordinates.get(0), coordinates.get(1)));
            points.add(new Point(coordinates.get(2), coordinates.get(3)));
            points.add(new Point(coordinates.get(4), coordinates.get(5)));
        }

        if (coordinates.size() == 8) {
            points.add(new Point(coordinates.get(0), coordinates.get(1)));
            points.add(new Point(coordinates.get(2), coordinates.get(3)));
            points.add(new Point(coordinates.get(4), coordinates.get(5)));
            points.add(new Point(coordinates.get(6), coordinates.get(7)));

        }


        return points;



    }
}
