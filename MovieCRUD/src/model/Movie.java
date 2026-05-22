/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author USER
 */
public class Movie implements MovieInterface {

    private int id;
    private String judul;
    private double alur;
    private double penokohan;
    private double akting;
    private double nilai;

    public Movie() {

    }

    public Movie(
            String judul,
            double alur,
            double penokohan,
            double akting
    ) {

        this.judul = judul;
        this.alur = alur;
        this.penokohan = penokohan;
        this.akting = akting;

        this.nilai = hitungRating();
    }

    @Override
    public double hitungRating() {

        return (alur + penokohan + akting) / 3;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public double getAlur() {
        return alur;
    }

    public void setAlur(double alur) {
        this.alur = alur;
    }

    public double getPenokohan() {
        return penokohan;
    }

    public void setPenokohan(double penokohan) {
        this.penokohan = penokohan;
    }

    public double getAkting() {
        return akting;
    }

    public void setAkting(double akting) {
        this.akting = akting;
    }

    public double getNilai() {
        return nilai;
    }

    public void setNilai(double nilai) {
        this.nilai = nilai;
    }
}
