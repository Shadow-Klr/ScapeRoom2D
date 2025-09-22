import javax.swing.*;
import java.awt.*;

public class Lvl_1 {
    public Lvl_1(Partidas partidas) {
        System.out.println(partidas.toString());
        int code = partidas.getCodigo();
        System.out.println(code);
        JFrame lvl1 = new JFrame("Lvl1");
        lvl1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        lvl1.setSize(515, 515);
        lvl1.setLocationRelativeTo(null);
        lvl1.setLayout(null); //

        ImageIcon botones = new ImageIcon("./img/boton.jpg");

        ImageIcon icon = new ImageIcon("./img/LVL1.jpg");
        JLabel fondo = new JLabel(icon);
        fondo.setBounds(0, 0, 515, 515);

        JButton btncama = new JButton();
        JButton btnrejilla = new JButton();
        JButton btntaza = new JButton();
        JButton btnpuerta = new JButton();

        funcionBTN(btncama, 360, 430, 130, 20, botones);
        funcionBTN(btnrejilla, 87, 100, 100, 100, botones);
        funcionBTN(btntaza, 155, 300, 24, 40, botones);
        funcionBTN(btnpuerta, 216, 167, 110, 255, botones);

        JLayeredPane layPanel = new JLayeredPane();
        layPanel.setBounds(0, 0, 500, 500);


        layPanel.add(fondo, Integer.valueOf(1));
        layPanel.add(btncama, Integer.valueOf(0));
        layPanel.add(btnrejilla, Integer.valueOf(0));
        layPanel.add(btntaza, Integer.valueOf(0));
        layPanel.add(btnpuerta, Integer.valueOf(0));

        lvl1.add(layPanel);
        lvl1.setVisible(true);

        btnpuerta.addActionListener(e -> {
            new Codice(partidas);
        });

        btntaza.addActionListener(e -> {
                int var = (code%10+1);
                System.out.println(var);
                Objetos objects = new Objetos(Main.conectar.buscar_img(var));
        });

        btncama.addActionListener(e -> {
            int var = ((code%100)/10) +11;
            System.out.println(var);
            Objetos objects = new Objetos(Main.conectar.buscar_img(var));
        });

        btnrejilla.addActionListener(e -> {
            int var = (code/100) +21;
            System.out.println(var);
            Objetos objects = new Objetos(Main.conectar.buscar_img(var));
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
