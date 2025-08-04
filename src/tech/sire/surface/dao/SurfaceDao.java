package tech.sire.surface.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import tech.sire.surface.dto.FigureDTO;
import tech.sire.surface.entities.Figure;
import tech.sire.surface.entities.Point;

public class SurfaceDao {

    private final String URL = "jdbc:mysql://localhost:3306/surfaces";
    private final String USERNAME = "root";
    private final String PASSWORD = "sire";

    public void savePoint (Point point, int figure_id)  {


        try {
            Connection connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String query = "insert into point(x, y,figure_id) values (?, ?,?)";

            PreparedStatement preparedStatement = connection.prepareStatement(query);

            preparedStatement.setInt(1, point.getX());
            preparedStatement.setInt(2, point.getY());
            preparedStatement.setInt(3, figure_id);

            int result = preparedStatement.executeUpdate();
            preparedStatement.close();

            if (result > 0) {
                System.out.printf("%d ligne(s) mise a jour", result);
            }
        }catch (SQLException e) {
            System.out.println("SQLException: " + e.getMessage());
        }
    }

    public int figureSave(Figure figure) {
        Connection connection = null;
        PreparedStatement preparedStatement = null;

        int id = 0;

        try {
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String query = "insert into figures (name) values (?)";
            preparedStatement = connection.prepareStatement(query, Statement.RETURN_GENERATED_KEYS);
            preparedStatement.setString(1, figure.getName().name());
            int result = preparedStatement.executeUpdate();

            if (result > 0) {
                ResultSet resultSet = preparedStatement.getGeneratedKeys();
                if (resultSet.next()) {
                    id = resultSet.getInt(1);
                }
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return id;
    }

    public List<FigureDTO> readFigure(){

        Connection connection = null;
        PreparedStatement preparedStatement = null;
        List<FigureDTO> dtos = new ArrayList<>();

        try {
            connection = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            String query = "select p.x, p.y, f.name from figures f join point p on f.id = p.figure_id";
            preparedStatement = connection.prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                int id = resultSet.getInt(1);
                int x = resultSet.getInt("x");
                int y = resultSet.getInt("y");
                String name = resultSet.getString("name");
                dtos.add(new FigureDTO(id,name, x, y));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        return dtos;

    }

}
