import javax.swing.*;
import java.awt.*;

public class Registro_Inicio {

    static DataBase conectar = new DataBase("ScapeRoom");

    public Registro_Inicio() {
        JFrame IniReg = new JFrame("Menu");
        IniReg.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        IniReg.setSize(1200, 650);
        IniReg.setLocationRelativeTo(null);
        IniReg.setLayout(null); //


        ImageIcon icon = new ImageIcon("./img/menu.jpg");
        JLabel fondo = new JLabel(icon);
        fondo.setBounds(0, 0, 1200, 650);

        //Botones
        ImageIcon botones = new ImageIcon("./img/boton.jpg");


        JLabel lblNickname = new JLabel("Nickname: ");
        lblNickname.setBounds(522, 303, 900, 30);
        lblNickname.setFont(new Font("Arial", Font.BOLD, 14));
        lblNickname.setForeground(Color.BLACK);

        JTextField txtNickname = new JTextField();
        txtNickname.setBounds(600, 305, 90, 25);
        txtNickname.setFont(new Font("Arial", Font.PLAIN, 14));
        txtNickname.setForeground(Color.BLACK);
        txtNickname.setOpaque(false);
        txtNickname.setBackground(new Color(0,0,0,0));
        txtNickname.setBorder(null);

        JButton btnfondotexto = new JButton();
        funcionBTN(btnfondotexto,500, 296, 200, 45, botones);

        JButton btnsend = new JButton("Enviar");
        funcionBTN(btnsend,500, 350, 200, 40, botones);

        btnsend.setHorizontalTextPosition(SwingConstants.CENTER);
        btnsend.setVerticalTextPosition(SwingConstants.CENTER);

        btnsend.setBorderPainted(false);
        btnsend.setContentAreaFilled(false);
        btnsend.setFocusPainted(false);

        //Panel por capas
        JLayeredPane layPanel = new JLayeredPane();
        layPanel.setBounds(0, 0, 1200, 650);

        layPanel.add(fondo, Integer.valueOf(0));
        layPanel.add(btnsend, Integer.valueOf(1));
        layPanel.add(btnfondotexto, Integer.valueOf(1));
        layPanel.add(lblNickname, Integer.valueOf(2));
        layPanel.add(txtNickname, Integer.valueOf(2));

        IniReg.add(layPanel);
        IniReg.setVisible(true);

        //Ajusta la funcion del boton de enviar pillando el parametro introducido por texto y llamando a una funcion de para aguregar usuarios
        // haciendo que se agregue estes tanto en la base de datos como que se inicie dico usuario en el main, ademas abre la pestaña de
        //Usuarios_User haciendo a su vez que se cierre la anterior.
        btnsend.addActionListener(e -> {
            String nick = txtNickname.getText();
            if (nick.trim().isEmpty()) {
                JOptionPane.showMessageDialog(IniReg, "Su nickname no puede incluir espacios");
            } else if (nick.length() > 20 || nick.length() < 3) {
                JOptionPane.showMessageDialog(IniReg, "Su nickname debe de incluir entre 3 y 20 caracteres");
            } else {
                agregarUsuario(nick);
                IniReg.dispose();
                new Menu_User();
            }
        });
    }

    //Agrega el usuario en la DB y a su vez lo inicializa en el main creandolo
    public void agregarUsuario(String nick) {
        boolean ver = conectar.buscar_usuarios(nick);
        if (!ver) {
            ver = conectar.agregar_usuarios(nick);
            if (ver) {
                Main.user = conectar.iniciarUser(nick);
            }
        } else {
            Main.user = conectar.iniciarUser(nick);
        }

        if (Main.user != null) {
            System.out.println("Usuario en curso: " + Main.user.getNickname());
        }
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
