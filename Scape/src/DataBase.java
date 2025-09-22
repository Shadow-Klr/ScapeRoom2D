import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class DataBase {
    private Connection conn;

    //Conexion con la BD h2 y constructor
    public DataBase(String name) {
        try {
            // Establecer conexión con una base de datos local persistente
            this.conn = DriverManager.getConnection("jdbc:h2:./data/"+ name, "sa", "");
            //System.out.println("Conexión establecida correctamente.");
        } catch (SQLException e) {
            //System.out.println("Error al conectar con la base de datos:");
            e.printStackTrace();
        }
    }

    //Crea las tablas de la DB
    public boolean crearTablas() {
        try {
             Statement stmt = this.conn.createStatement();
            String sql = """
                 CREATE TABLE usuarios (
                     id_usuario INT AUTO_INCREMENT PRIMARY KEY,
                     nick VARCHAR(100) UNIQUE NOT NULL
                 );
                 
                 CREATE TABLE Partida_Guardada (
                     id_partida INT AUTO_INCREMENT PRIMARY KEY,
                     fecha_ultimo_acceso DATETIME NOT NULL,
                     fecha_creacion DATETIME NOT NULL,
                     codigo_salida INT NOT NULL,
                     nivel INT NOT NULL,
                     
                     id_usuario INT NOT NULL,
                     FOREIGN KEY(id_usuario) REFERENCES usuarios(id_usuario)
                     );
                 
                 CREATE TABLE  Items (
                id_item INT AUTO_INCREMENT PRIMARY KEY,
                codigo_item INT NOT NULL,
                nombre VARCHAR(100) NOT NULL,
                imagen_item VARCHAR(100) NOT NULL
                );
                
                INSERT INTO Items (codigo_item, nombre, imagen_item) VALUES
                (0, 'Taza 0', './img/Taza0.jpg'),
                (1, 'Taza 1', './img/Taza1.jpg'),
                (2, 'Taza 2', './img/Taza2.jpg'),
                (3, 'Taza 3', './img/Taza3.jpg'),
                (4, 'Taza 4', './img/Taza4.jpg'),
                (5, 'Taza 5', './img/Taza5.jpg'),
                (6, 'Taza 6', './img/Taza6.jpg'),
                (7, 'Taza 7', './img/Taza7.jpg'),
                (8, 'Taza 8', './img/Taza8.jpg'),
                (9, 'Taza 9', './img/Taza9.jpg'),
                (0, 'Olla 0', './img/olla0.jpg'),
                (1, 'Olla 1', './img/olla1.jpg'),
                (2, 'Olla 2', './img/olla2.jpg'),
                (3, 'Olla 3', './img/olla3.jpg'),
                (4, 'Olla 4', './img/olla4.jpg'),
                (5, 'Olla 5', './img/olla5.jpg'),
                (6, 'Olla 6', './img/olla6.jpg'),
                (7, 'Olla 7', './img/olla7.jpg'),
                (8, 'Olla 8', './img/olla8.jpg'),
                (9, 'Olla 9', './img/olla9.jpg'),
                (0, 'Cuchillo 0', './img/cuchillo0.jpg'),
                (1, 'Cuchillo 1', './img/cuchillo1.jpg'),
                (2, 'Cuchillo 2', './img/cuchillo2.jpg'),
                (3, 'Cuchillo 3', './img/cuchillo3.jpg'),
                (4, 'Cuchillo 4', './img/cuchillo4.jpg'),
                (5, 'Cuchillo 5', './img/cuchillo5.jpg'),
                (6, 'Cuchillo 6', './img/cuchillo6.jpg'),
                (7, 'Cuchillo 7', './img/cuchillo7.jpg'),
                (8, 'Cuchillo 8', './img/cuchillo8.jpg'),
                (9, 'Cuchillo 9', './img/cuchillo9.jpg');""";
            stmt.execute(sql);
            return true;
            //System.out.println("Tabla creada o ya existente.");

        } catch (SQLException e) {
            return false;
            //System.out.println("Error al crear la tabla:");
            //e.printStackTrace();
        }

    }

    //Agrega usuarios a la DB en caso de que no esten creados de antemano
    public boolean agregar_usuarios (String nick) {
        try {
            PreparedStatement ps = this.conn.prepareStatement("INSERT INTO usuarios (nick) VALUES (?)");

            ps.setString(1, nick);
            ps.execute();
            System.out.println("Usuario agregado exitosamente.");

            //PreparedStatement pst = this.conn.prepareStatement()
            return true;

        } catch (SQLException e) {
            System.out.println("El usuario ya existe");
            return false;
        }
    }

    //Busca los usuarios en la base de datos en caso que la anterior funcio retorne falso
    public boolean buscar_usuarios (String nick) {
        try {
            PreparedStatement stmt = this.conn.prepareStatement("SELECT * FROM usuarios WHERE nick = ?;");
            stmt.setString(1, nick);
            ResultSet rs = stmt.executeQuery();

            rs.next();
            System.out.println(rs.getString("nick"));
            System.out.println("Usuario buscado exitosamente.");
            return true;

        } catch (SQLException e) {
            System.out.println("Usuario no encontrado");
            return false;
        }
    }

    //Se encarga de inicializar el usuario
    public Usuarios iniciarUser (String nick) {
            return new Usuarios(nick);
    }

    //Agrega una partida a la DB
    public Partidas agregar_partida (Partidas p) {
        try {

            //Obtener id usuario
            PreparedStatement bu = this.conn.prepareStatement("""
                    SELECT id_usuario from usuarios WHERE nick = ?""");
            bu.setString(1, Main.user.getNickname());

            ResultSet rs = bu.executeQuery();

            rs.next();
            int id = rs.getInt("id_usuario");


            //Agregar partida a la DB
            PreparedStatement ps = this.conn.prepareStatement("INSERT INTO Partida_Guardada (fecha_ultimo_acceso, fecha_creacion, codigo_salida, nivel, id_usuario) VALUES (?, ?, ?, ?, ?)");

            ps.setTimestamp(1, Timestamp.valueOf(LocalDateTime.now()));
            ps.setTimestamp(2, Timestamp.valueOf(LocalDateTime.now()));

            ps.setInt(3, p.getCodigo());
            ps.setInt(4, p.getLvl());

            ps.setInt(5, id);

            ps.execute();
            System.out.println("Partida agregada a la DB.");

            //Meto el id_partida a la partida
            PreparedStatement bp = this.conn.prepareStatement("""
                    SELECT id_partida from Partida_Guardada WHERE id_usuario = ?""");
            bp.setInt(1, id);


            ResultSet rp = bp.executeQuery();

            rp.next();
            int id_par = rp.getInt("id_partida");

            p.setId(id_par);

            return p;

        } catch (SQLException e) {
            //System.out.println("El usuario ya existe");
            e.printStackTrace();

        return null;
        }
    }

    //Busca todas las partidas de la DB de un usuario
    public Partidas buscar_partidas (String nick) {
        try {
            PreparedStatement bu = this.conn.prepareStatement("""
                    SELECT id_usuario from usuarios WHERE nick = ?""");
            bu.setString(1, Main.user.getNickname());

            ResultSet ru = bu.executeQuery();

            ru.next();
            int id = ru.getInt("id_usuario");

            PreparedStatement stmt = this.conn.prepareStatement("SELECT * FROM Partida_Guardada WHERE id_usuario = ? ORDER BY  id_partida;");
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            Partidas[] partidas = new Partidas[3];
            while(rs.next()) {
                int id_par = -1;
                id_par = rs.getInt("id_partida");
                int lvl = rs.getInt("nivel");
                int codigo = rs.getInt("codigo_salida");
                LocalDateTime fecha_ultimo_acceso = rs.getTimestamp("fecha_ultimo_acceso").toLocalDateTime();
                LocalDateTime fecha_creacion = rs.getTimestamp("fecha_creacion").toLocalDateTime();

                System.out.println(id_par+ ", " + lvl + ", "+ codigo);

                if (id_par >= 0) {
                    Partidas par = new Partidas(lvl);
                    par.setId(id_par);
                    par.setCodigo(codigo);
                    par.setFechaCreacion(fecha_creacion);
                    par.setUltimo_acess(fecha_ultimo_acceso);
                    Main.user.cargarPartidas(par);
                }
            };
        } catch (SQLException e) {
            System.out.println("Usuario no encontrado");
        }
        return null;
    }

    public String buscar_img (int id) {
        System.out.println(id);
        try {
            PreparedStatement bimg = this.conn.prepareStatement("""
            SELECT imagen_item from Items WHERE id_item = ?""");

            bimg.setInt(1, id);
            ResultSet rs = bimg.executeQuery();
            rs.next();
            String root = rs.getString("imagen_item");
            System.out.println(root);
            return root;
        } catch (SQLException e) {
            System.out.println("Usuario no encontrado");
            e.printStackTrace();
        }

        return null;
    }


    public void eliminarPartida (int id) {
        try {
        PreparedStatement delPar = this.conn.prepareStatement("""
            DELETE from Partida_Guardada WHERE id_partida = ?""");

            delPar.setInt(1, id);
            delPar.executeUpdate();
            System.out.println("Partida borrada por pasar nivel");

        } catch (SQLException e) {
            System.out.println("Error al borrar");
            e.printStackTrace();
        }
    }
}

