package tech.sire.surface.utilities;

import java.util.List;

import tech.sire.surface.dao.SurfaceDao;
import tech.sire.surface.dto.FigureDTO;
import tech.sire.surface.entities.Figure;
import tech.sire.surface.entities.Point;
import tech.sire.surface.enums.FigureType;

public abstract class OperationUtilities {

    protected double operation(Point pointOne, Point pointTwo) {

        double x = Math.pow(pointOne.getX() - pointTwo.getX(), 2);
        double y = Math.pow(pointOne.getY() - pointTwo.getY(), 2);

        return Math.sqrt(x + y);


    }

    protected  void save(FigureType figureType, List<Point> pointList){
        Figure figure = new Figure();
        SurfaceDao surfaceDao = new SurfaceDao();
        figure.setName(figureType);
        int figure_id = surfaceDao.figureSave(figure);
        pointList.forEach(point -> {surfaceDao.savePoint(point,figure_id);});

    }

    protected  void read(){
        SurfaceDao surfaceDao = new SurfaceDao();

        List<FigureDTO> figureDTOS = surfaceDao.readFigure();

        figureDTOS.forEach(figureDTO -> {
            System.out.println(String.format("Id %s Figure %s abs %s ord %s", figureDTO.id(),figureDTO.name(), figureDTO.x(), figureDTO.y())) ;
        });

    }


}
