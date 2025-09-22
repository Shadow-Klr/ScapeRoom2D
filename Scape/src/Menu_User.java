import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Menu_User {
    public Menu_User() {
        JFrame menu_user = new JFrame("Menu");
        menu_user.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        menu_user.setSize(1200, 650);
        menu_user.setLocationRelativeTo(null);
        menu_user.setLayout(null); //


        ImageIcon icon = new ImageIcon("./img/menu.jpg");
        JLabel fondo = new JLabel(icon);
        fondo.setBounds(0, 0, 1200, 650);

        //Panel por capas
        JLayeredPane layPanel = new JLayeredPane();
        layPanel.setBounds(0, 0, 1200, 650);

        //Botones
        ImageIcon botones = new ImageIcon("./img/boton.jpg");
        ImageIcon partidas = new ImageIcon("./img/partidas.jpg");
        ImageIcon lock = new ImageIcon("./img/partidaslocked.jpg");

        JLabel lblbienvenida = new JLabel("Bienvenido " + Main.user.getNickname());
        lblbienvenida.setBounds(520, 10, 900, 30);
        lblbienvenida.setFont(new Font("Arial", Font.PLAIN, 20));
        lblbienvenida.setForeground(Color.WHITE);
        layPanel.setForeground(Color.WHITE);
        layPanel.add(lblbienvenida, Integer.valueOf(2));

        JButton btnNG = new JButton("Nueva Partida");
        funcionBTN(btnNG, 500, 50, 200, 50, botones);

        JButton btnNG1 = new JButton();
        funcionBTN(btnNG1, 150, 150, 900, 140, partidas);
        JButton btnNG2 = new JButton();
        funcionBTN(btnNG2, 150, 300, 900, 140, partidas);
        JButton btnNG3 = new JButton();
        funcionBTN(btnNG3, 150, 450, 900, 140, partidas);

        //Lo que hace es buscar partidas en la base de datos en funcion del usuario que se a inicializado antes
        Main.conectar.buscar_partidas(Main.user.getNickname());

        //Crea los tres botones de las tres instancias de partidas que puede poseer el usuario haiendo que en caso que el
        // usuario no conste de alguna de las 3 partidas creadas se le ponga una imagen de partida bloqueada
        for (int i = 0; i < Main.user.getPartidas().length; i++) {
            Partidas[] p = Main.user.getPartidas();
            if (p[i] == null) {
                if (i == 0 ) {
                    funcionBTN(btnNG1, 150, 150, 900, 140, lock);
                } else if (i == 1) {
                    funcionBTN(btnNG2, 150, 300, 900, 140, lock);
                } else if (i == 2) {
                    funcionBTN(btnNG3, 150, 450, 900, 140, lock);
                    }
            } else if (p[i] != null) {
                if (i == 0 ) {
                    loadgametxt("Cargar Partida Guardada 1: ",170, 160, 900, 30, layPanel);
                    loadgametxt(("Nivel: " + p[0].getLvl()), 170, 190, 900, 30, layPanel);
                    loadgametxt(("Ultimo aceso: " + p[0].getUltimo_acess()), 170, 230, 900, 30, layPanel);
                    loadgametxt(("Creacion de la partida: " + p[0].getFechaCreacion()), 800, 230, 900, 30, layPanel);

                    btnNG1.addActionListener(e ->{
                        Main.user.getPartidas()[0].setUltimo_acess(LocalDateTime.now());
                        menu_user.dispose();
                        new Lvl_1(p[0]);
                    });

                } else if (i == 1) {
                    loadgametxt("Cargar Partida Guardada 2: ", 170, 310, 900, 30, layPanel);
                    loadgametxt(("Nivel: " + p[0].getLvl()), 170, 340, 900, 30, layPanel);
                    loadgametxt(("Ultimo aceso: " + p[0].getUltimo_acess()), 170, 380, 900, 30, layPanel);
                    loadgametxt(("Creacion de la partida: " + p[0].getFechaCreacion()), 800, 380, 900, 30, layPanel);

                    btnNG2.addActionListener(e ->{
                        Main.user.getPartidas()[1].setUltimo_acess(LocalDateTime.now());
                        menu_user.dispose();
                        new Lvl_1(p[1]);
                    });
                } else if (i == 2) {
                    loadgametxt("Cargar Partida Guardada 3: ", 170, 460, 900, 30, layPanel);
                    loadgametxt(("Nivel: " + p[0].getLvl()), 170, 490, 900, 30, layPanel);
                    loadgametxt(("Ultimo aceso: " + p[0].getUltimo_acess()), 170, 530, 900, 30, layPanel);
                    loadgametxt(("Creacion de la partida: " + p[0].getFechaCreacion()), 800, 530, 900, 30, layPanel);

                    btnNG3.addActionListener(e ->{
                        Main.user.getPartidas()[2].setUltimo_acess(LocalDateTime.now());
                        menu_user.dispose();
                        new Lvl_1(p[2]);
                    });
                }
            }
        }

        // Ordenacion de la estructura de los elementos añadidos a la ventana por capas
        layPanel.add(fondo, Integer.valueOf(0));
        layPanel.add(btnNG, Integer.valueOf(1));
        layPanel.add(btnNG1, Integer.valueOf(1));
        layPanel.add(btnNG2, Integer.valueOf(1));
        layPanel.add(btnNG3, Integer.valueOf(1));

        menu_user.add(layPanel);
        menu_user.setVisible(true);

        btnNG.addActionListener(e ->{
            Partidas p = Main.user.agregarPartidas(menu_user);
            if (p != null) {
            new Lvl_1(p);
            }

        });

    }

    //agrega funciones a los botones de bloqueo de partida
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

    //agrega las funcionalidades a las partidas cargadas de la base de datos
    public void loadgametxt(String texto, int crd1, int crd2, int crd3, int crd4, JLayeredPane layPanel) {

        JLabel lblNGG = new JLabel(texto);
        lblNGG.setBounds(crd1, crd2, crd3, crd4);
        lblNGG.setFont(new Font("Arial", Font.BOLD, 14));
        layPanel.setForeground(Color.BLACK);
        layPanel.add(lblNGG, Integer.valueOf(2));

    }
}
