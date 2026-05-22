/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author USER
 */
import connection.Connector;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import model.Movie;

public class MovieDAO implements MovieDAOInterface {

    Connection connection;

    public MovieDAO() {

        connection = Connector.getConnection();
    }

    @Override
    public void insert(Movie movie) {

        try {

            String query =
                    "INSERT INTO movie VALUES (null, ?, ?, ?, ?, ?)";

            PreparedStatement statement =
                    connection.prepareStatement(query);

            statement.setString(1, movie.getJudul());
            statement.setDouble(2, movie.getAlur());
            statement.setDouble(3, movie.getPenokohan());
            statement.setDouble(4, movie.getAkting());
            statement.setDouble(5, movie.hitungRating());

            statement.executeUpdate();

            System.out.println("Data Berhasil Ditambah");

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    @Override
    public void update(Movie movie) {

        try {

            String query =
                    "UPDATE movie SET judul=?, alur=?, penokohan=?, akting=?, nilai=? WHERE id=?";

            PreparedStatement statement =
                    connection.prepareStatement(query);

            statement.setString(1, movie.getJudul());
            statement.setDouble(2, movie.getAlur());
            statement.setDouble(3, movie.getPenokohan());
            statement.setDouble(4, movie.getAkting());
            statement.setDouble(5, movie.hitungRating());
            statement.setInt(6, movie.getId());

            statement.executeUpdate();

            System.out.println("Data Berhasil Diupdate");

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    @Override
    public void delete(int id) {

        try {

            String query =
                    "DELETE FROM movie WHERE id=?";

            PreparedStatement statement =
                    connection.prepareStatement(query);

            statement.setInt(1, id);

            statement.executeUpdate();

            System.out.println("Data Berhasil Dihapus");

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }
    }

    @Override
    public List<Movie> getAll() {

        List<Movie> listMovie = new ArrayList<>();

        try {

            Statement statement =
                    connection.createStatement();

            String query = "SELECT * FROM movie";

            ResultSet resultSet =
                    statement.executeQuery(query);

            while (resultSet.next()) {

                Movie movie = new Movie();

                movie.setId(resultSet.getInt("id"));
                movie.setJudul(resultSet.getString("judul"));
                movie.setAlur(resultSet.getDouble("alur"));
                movie.setPenokohan(resultSet.getDouble("penokohan"));
                movie.setAkting(resultSet.getDouble("akting"));
                movie.setNilai(resultSet.getDouble("nilai"));

                listMovie.add(movie);
            }

        } catch (Exception e) {

            System.out.println(e.getMessage());
        }

        return listMovie;
    }
}
