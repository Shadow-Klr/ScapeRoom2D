import javax.swing.*;

public class Objetos {
    public Objetos(String root){
        JFrame objeto = new JFrame("Objeto");
        objeto.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        objeto.setSize(200, 200);
        objeto.setLocationRelativeTo(null);
        objeto.setLayout(null);

        ImageIcon icon = new ImageIcon(root);
        JLabel object = new JLabel(icon);
        object.setBounds(0, 0, 200, 200);

        JLayeredPane layPanel = new JLayeredPane();
        layPanel.setBounds(0, 0, 200, 200);


        layPanel.add(object, Integer.valueOf(0));

        objeto.add(layPanel);
        objeto.setVisible(true);
    }
}
