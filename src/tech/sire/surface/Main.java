package tech.sire.surface;

import java.io.IOException;
import java.util.List;

import tech.sire.surface.entities.Point;
import tech.sire.surface.enums.FigureType;
import tech.sire.surface.service.CarreService;
import tech.sire.surface.service.CircleService;
import tech.sire.surface.service.RectangleService;
import tech.sire.surface.service.SurfaceServices;
import tech.sire.surface.service.TriangleService;
import tech.sire.surface.utilities.PointMapper;
import tech.sire.surface.utilities.ReaderUtilities;

public class Main {
    public static void main(String[] args) throws IOException {

        SurfaceServices circleService = new CircleService();
        SurfaceServices rectangleService = new RectangleService();
        SurfaceServices carreService = new CarreService();
        SurfaceServices triangleService = new TriangleService();

        ReaderUtilities readerUtilities = new ReaderUtilities();

        int choice;
        double surface = 0;

      do {
           choice = readerUtilities.readChoice();

          List<Integer> coordinates = readerUtilities.readData(choice);

          coordinates.forEach(item -> System.out.printf("condonees %d%n", item));

          PointMapper mapper = new PointMapper();

          List<Point> pointList = mapper.coordinatesToPoints(coordinates);

          if (choice == 5) {
              rectangleService.read();
          }


          if (choice >= 1 && choice <= FigureType.values().length) {
              FigureType figureType = FigureType.values()[choice -1];

              switch (figureType) {
                  case CIRCLE -> surface = circleService.calculate(pointList);
                  case TRIANGLE -> surface = triangleService.calculate(pointList);
                  case CARRE ->  surface = carreService.calculate(pointList);
                  default -> surface = rectangleService.calculate(pointList);
              }

          } else {
              System.out.println("Choix incorrect veillez faire le bon choix");
          }

          System.out.println();

          System.out.printf("%.2f%n", surface);

      } while (choice != 0);


    }
}