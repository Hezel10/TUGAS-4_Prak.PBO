/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

/**
 *
 * @author USER
 */
import controller.MovieController;
import java.awt.event.*;
import java.util.List;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import model.Movie;

public class MainView extends JFrame {

    JLabel lJudul = new JLabel("Judul");
    JLabel lAlur = new JLabel("Alur");
    JLabel lPenokohan = new JLabel("Penokohan");
    JLabel lAkting = new JLabel("Akting");

    JTextField tfJudul = new JTextField();
    JTextField tfAlur = new JTextField();
    JTextField tfPenokohan = new JTextField();
    JTextField tfAkting = new JTextField();

    JButton btnTambah = new JButton("Tambah");
JButton btnUpdate = new JButton("Update");
JButton btnDelete = new JButton("Delete");
JButton btnClear = new JButton("Clear");

    JTable table;

    DefaultTableModel model;

    MovieController controller;

    int selectedId = -1;

    public MainView() {

        setTitle("Movie CRUD");
        setSize(700, 500);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        controller = new MovieController();

        add(lJudul);
        lJudul.setBounds(20, 20, 100, 20);

        add(tfJudul);
        tfJudul.setBounds(120, 20, 200, 20);

        add(lAlur);
        lAlur.setBounds(20, 50, 100, 20);

        add(tfAlur);
        tfAlur.setBounds(120, 50, 200, 20);

        add(lPenokohan);
        lPenokohan.setBounds(20, 80, 100, 20);

        add(tfPenokohan);
        tfPenokohan.setBounds(120, 80, 200, 20);

        add(lAkting);
        lAkting.setBounds(20, 110, 100, 20);

        add(tfAkting);
        tfAkting.setBounds(120, 110, 200, 20);

        add(btnTambah);
        btnTambah.setBounds(20, 150, 100, 30);

        add(btnUpdate);
        btnUpdate.setBounds(130, 150, 100, 30);

        add(btnDelete);
        btnDelete.setBounds(240, 150, 100, 30);
        
        add(btnClear);
        btnClear.setBounds(350, 150, 100, 30);

        model = new DefaultTableModel();

        model.setColumnIdentifiers(
                new String[]{
                    "ID",
                    "Judul",
                    "Alur",
                    "Penokohan",
                    "Akting",
                    "Rating"
                });

        table = new JTable(model);

        JScrollPane scrollPane =
                new JScrollPane(table);

        add(scrollPane);

        scrollPane.setBounds(20, 200, 640, 200);

        tampilData();

        btnTambah.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Movie movie = new Movie(
                        tfJudul.getText(),
                        Double.parseDouble(tfAlur.getText()),
                        Double.parseDouble(tfPenokohan.getText()),
                        Double.parseDouble(tfAkting.getText())
                );

                controller.insert(movie);

                resetForm();
                tampilData();
            }
        });

        btnUpdate.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                Movie movie = new Movie(
                        tfJudul.getText(),
                        Double.parseDouble(tfAlur.getText()),
                        Double.parseDouble(tfPenokohan.getText()),
                        Double.parseDouble(tfAkting.getText())
                );

                movie.setId(selectedId);

                controller.update(movie);

                resetForm();
                tampilData();
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                controller.delete(selectedId);

                resetForm();
                tampilData();
            }
        });
        
        btnClear.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {

        resetForm();
    }
});

        table.addMouseListener(new MouseAdapter() {

            @Override
            public void mouseClicked(MouseEvent e) {

                int row = table.getSelectedRow();

                selectedId =
                        Integer.parseInt(
                                model.getValueAt(row, 0).toString());

                tfJudul.setText(
                        model.getValueAt(row, 1).toString());

                tfAlur.setText(
                        model.getValueAt(row, 2).toString());

                tfPenokohan.setText(
                        model.getValueAt(row, 3).toString());

                tfAkting.setText(
                        model.getValueAt(row, 4).toString());
            }
        });

        setVisible(true);
    }

    public void tampilData() {

        model.setRowCount(0);

        List<Movie> listMovie = controller.getAll();

        for (Movie movie : listMovie) {

            Object[] row = {
                movie.getId(),
                movie.getJudul(),
                movie.getAlur(),
                movie.getPenokohan(),
                movie.getAkting(),
                movie.getNilai()
            };

            model.addRow(row);
        }
    }

    public void resetForm() {

        tfJudul.setText("");
        tfAlur.setText("");
        tfPenokohan.setText("");
        tfAkting.setText("");
    }
}
