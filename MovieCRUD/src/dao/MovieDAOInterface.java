/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author USER
 */

import java.util.List;
import model.Movie;

public interface MovieDAOInterface {

    public void insert(Movie movie);

    public void update(Movie movie);

    public void delete(int id);

    public List<Movie> getAll();
}
