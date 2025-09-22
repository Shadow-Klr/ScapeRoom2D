import java.awt.event.WindowEvent;
import java.util.Scanner;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.*;
import java.awt.*;

public class Menu {
    public Menu() {
        JFrame menu = new JFrame("Menu");
        menu.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menu.setSize(1200, 650);
        menu.setLocationRelativeTo(null);
        menu.setLayout(null); //


        ImageIcon icon = new ImageIcon("./img/menu.jpg");
        JLabel fondo = new JLabel(icon);
        fondo.setBounds(0, 0, 1200, 650);

        //Botones
        ImageIcon botones = new ImageIcon("./img/boton.jpg");

        JButton btnplay = new JButton("Jugar", botones);

        funcionBTN(btnplay, 550, 280, 100, 40, botones);

        JButton btnexit = new JButton("Salir", botones);

        funcionBTN(btnexit, 550, 362, 100, 40, botones);

        //Panel por capas
        JLayeredPane layPanel = new JLayeredPane();
        layPanel.setBounds(0, 0, 1200, 650);

        // Ordenacion de la estructura de los elementos añadidos a la ventana por capas
        layPanel.add(fondo, Integer.valueOf(0));
        layPanel.add(btnplay, Integer.valueOf(1));
        layPanel.add(btnexit, Integer.valueOf(1));

        menu.add(layPanel);
        menu.setVisible(true);

        btnexit.addActionListener(e ->System.exit(0));

        btnplay.addActionListener(e -> {
            menu.dispose();
            Registro_Inicio reg = new Registro_Inicio();
        });
    }

    public void funcionBTN (JButton name, int crd1, int crd2, int crd3, int crd4, ImageIcon fondo) {
        name.setBounds(crd1, crd2, crd3, crd4);

        name.setHorizontalTextPosition(SwingConstants.CENTER);
        name.setVerticalTextPosition(SwingConstants.CENTER);

        name.setBorderPainted(false);
        name.setContentAreaFilled(false);
        name.setFocusPainted(false);

        Image imagen = fondo.getImage().getScaledInstance(crd3, crd4, Image.SCALE_SMOOTH);
        name.setIcon(new ImageIcon(imagen));
    }
}
