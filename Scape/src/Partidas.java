import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Random;
import java.util.random.*;

public class Partidas {

    Random rand = new Random();

    private int id;
    private int lvl;
    private int[] idItems;
    private int codigo;
    private LocalDate ultimo_acess;
    private LocalDate fecha_creacion;


    //private int p1 = rand.nextInt(10);
    //private int p2 = rand.nextInt(10);
    //private int p3 = rand.nextInt(10);

    //Constructor
    public Partidas(int lvl) {
        this.lvl = 1;
        this.idItems = new int[3];
        this.codigo = generarCodigo();
        System.out.println(this.codigo);
    }

    //Getters Setters
    public LocalDate getFechaCreacion() {
        return this.fecha_creacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fecha_creacion = fechaCreacion.toLocalDate();
    }

    public LocalDate getUltimo_acess() {
        return this.ultimo_acess;
    }

    public void setUltimo_acess(LocalDateTime    ultimo_acess) {
        this.ultimo_acess = ultimo_acess.toLocalDate();
    }

    public int generarCodigo() {
        int p1 = rand.nextInt(10);
        int p2 = rand.nextInt(10);
        int p3 = (rand.nextInt(9)+1);
        return p3*100 + p2*10 + p1;
    }

    public int getLvl() {
        return this.lvl;
    }

    public void setLvl(int lvl) {
        this.lvl = lvl;
    }

    public int getCodigo() {
        return this.codigo;
    }

    //Calcula el codigo de maneara aleatoria
    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public void setId(int id) {
        this.id = id;
    }
    public int getId() {
        return this.id;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Partidas {")
                .append("\n  id = ").append(id)
                .append(",\n  lvl = ").append(lvl)
                .append(",\n  idItems = [");

        for (int i = 0; i < idItems.length; i++) {
            sb.append(idItems[i]);
            if (i < idItems.length - 1) sb.append(", ");
        }

        sb.append("],\n  codigo = ").append(codigo)
                .append(",\n  ultimo_acess = ").append(ultimo_acess)
                .append(",\n  fecha_creacion = ").append(fecha_creacion)
                .append("\n}");

        return sb.toString();
    }

}
