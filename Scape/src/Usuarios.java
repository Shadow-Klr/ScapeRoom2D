import javax.swing.*;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;

public class Usuarios {

    private String nickname;
    private Partidas [] partidas;

    //Constructor
    public Usuarios(String nickname) {
        this.nickname = nickname;
        this.partidas = new Partidas[3];
    }

    //Getters Setters
    public String getNickname() {
        return this.nickname;
    }

    public void setNickname(String nickname) {
        this.nickname = nickname;
    }

    public Partidas[] getPartidas() {
        return this.partidas;
    }

    public void setPartidas(Partidas[] partidas) {
        this.partidas = partidas;
    }


    //Usado para cargar las partidas guardadas de la base de datos
    public void cargarPartidas (Partidas p) {
        boolean agre = false;
        for (int i = 0; i < this.partidas.length; i++) {
            if(partidas[i]== null && !agre) {
            this.partidas[i] = p;
            agre = true;
            }
        }
    }

    //Usado para creaar nuevas partidas al array y subirlas a la base de datos
    public Partidas agregarPartidas(JFrame menu) {
        int i = espacioDisponible();
        if (i == -1) {
            JOptionPane.showMessageDialog(menu,"No puedes crear mas partidas. Error: (Maximo de partidas alcanzado)");
        } else {
            Partidas newgame = new Partidas(1);
            System.out.println("Partida creada");
            this.partidas[i] = Main.conectar.agregar_partida(newgame);;
            return this.partidas[i];
        }
        return null;
    }

    //Mira si existe espacio disponile en el array y en caso que si devuelve la posicion libre
    public int espacioDisponible() {
        for (int i = 0; i < this.partidas.length; i++) {
            if (this.partidas[i] == null) {
                return i;
            }
        }
        return -1;
    }
}
