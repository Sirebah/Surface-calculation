package tech.sire.surface;

import java.io.IOException;
import java.util.List;

import tech.sire.surface.entities.Point;
import tech.sire.surface.service.SurfaceService;
import tech.sire.surface.utilities.PointMapper;
import tech.sire.surface.utilities.ReaderUtilities;

public class Main {
    public static void main(String[] args) throws IOException {

        ReaderUtilities readerUtilities = new ReaderUtilities();

        List<Integer> coordinates = readerUtilities.readData();

//        for (int i = 0; i < coordinates.size(); i++) {
//
//            System.out.printf("Coordonnee %S vaut %s %n", i+1, coordinates.get(i));
//        }

        coordinates.forEach(item -> System.out.printf("coordonnees %d%n", item));

        PointMapper mapper = new PointMapper();

        List<Point> pointList = mapper.coordinatesToPoints(coordinates);

        SurfaceService surfaceService = new SurfaceService();

        double surface = surfaceService.calculate(pointList);

        System.out.printf("%.2f%n", surface);



    }
}