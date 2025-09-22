import javax.swing.*;
import java.awt.*;

public class Codice {
    public Codice(Partidas p){
        int codigo = p.getCodigo();
        JFrame code = new JFrame("Codigo");
        code.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        code.setSize(300, 450);
        code.setLocationRelativeTo(null);
        code.setLayout(null);

        ImageIcon icon = new ImageIcon("./img/code.jpg");
        JLabel object = new JLabel(icon);
        object.setBounds(0, 0, 300, 450);

        JTextField txtCode = new JTextField();
        txtCode.setBounds(60,55,180,35);
        txtCode.setFont(new Font("Arial", Font.PLAIN, 25));
        txtCode.setForeground(Color.WHITE);
        txtCode.setOpaque(false);
        txtCode.setBackground(new Color(0,0,0,0));
        txtCode.setBorder(null);

        JButton btnsend1 = new JButton();
        btnsend1.setBounds(49, 329, 55, 55);
        JButton btnsend2 = new JButton();
        btnsend2.setBounds(194, 329, 55, 55);

        JLayeredPane layPanel = new JLayeredPane();
        layPanel.setBounds(0, 0, 300, 450);


        layPanel.add(object, Integer.valueOf(1));
        layPanel.add(txtCode, Integer.valueOf(2));
        layPanel.add(btnsend1, Integer.valueOf(0));
        layPanel.add(btnsend2, Integer.valueOf(0));

        code.add(layPanel);
        code.setVisible(true);

        btnsend1.addActionListener(e -> {
            try {
                int codig = Integer.parseInt(txtCode.getText());
                if (pasarJuego(codigo, codig)) {
                    Main.conectar.eliminarPartida(p.getId());
                    System.exit(0);
                }
            } catch (NumberFormatException e1) {
                JOptionPane.showMessageDialog(null, "No se contemplan caracteres en en codigo");
            }
        });
        btnsend2.addActionListener(e -> {
            try {
            int codig = Integer.parseInt(txtCode.getText());
                if (pasarJuego(codigo, codig)) {
                    Main.conectar.eliminarPartida(p.getId());
                    System.exit(0);
                }
            } catch (NumberFormatException e1) {
                JOptionPane.showMessageDialog(null, "No se contemplan caracteres en en codigo");
            }
        });
    }

    public boolean pasarJuego(int codigo, int codig) {
        if (codigo == codig) {
            JOptionPane.showMessageDialog(null, "El codigo del codigo es correcto, te pasaste el Juego ehnorabuena");
            return true;
        } else {
            JOptionPane.showMessageDialog(null, "Codigo incorrecto");
        }
        return false;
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
