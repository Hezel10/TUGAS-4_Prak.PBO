/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

/**
 *
 * @author USER
 */
import dao.MovieDAO;
import java.util.List;
import model.Movie;

public class MovieController {

    MovieDAO dao;

    public MovieController() {

        dao = new MovieDAO();
    }

    public void insert(Movie movie) {

        dao.insert(movie);
    }

    public void update(Movie movie) {

        dao.update(movie);
    }

    public void delete(int id) {

        dao.delete(id);
    }

    public List<Movie> getAll() {

        return dao.getAll();
    }
}