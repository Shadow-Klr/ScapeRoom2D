//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
    import java.awt.event.WindowEvent;
    import java.util.Scanner;
    import java.sql.Connection;
    import java.sql.DriverManager;
    import java.sql.SQLException;
    import javax.swing.*;
    import java.awt.*;

public class Main {
    static Usuarios user;
    static Scanner sc = new Scanner(System.in);
    static DataBase conectar = new DataBase("ScapeRoom");
    static boolean closeGame = false;

    public static void main(String[] args) {
        //Si las tablas no estan creadas se crean
        if(!conectar.crearTablas()) {
            System.out.println("Las tablas ya estaban creadas");
        } else {
            System.out.println("Tablas creadas");
        }
        Menu menu = new Menu();
    }
}