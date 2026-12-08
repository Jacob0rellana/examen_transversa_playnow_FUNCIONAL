package cl.duoc.playnow.examen_final.repository;

import cl.duoc.playnow.examen_final.model.*;
import cl.duoc.playnow.examen_final.utils.Conexion;

import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class PlayNowRepository {
    /* ↓ Inicio de tu código ↓ */
    private Connection coneLocal;

    public PlayNowRepository(){
    }

    public boolean agregarDuenio(Duenio d) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
               INSERT INTO duenio (rut, nombreCompleto, telefono, fecNac)
               VALUES (?, ?, ?, ?)
               """;

            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, d.getRut());
            ps.setString(2, d.getNombreCompleto());
            ps.setInt(3, d.getTelefono());

            if (d.getFecha_nacimiento() != null) {
                ps.setDate(4, java.sql.Date.valueOf(d.getFecha_nacimiento()));
            } else {
                ps.setNull(4, java.sql.Types.DATE);
            }

            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }


        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return resp;
    }
    public boolean agregarConsola(Consola c) throws SQLException {
        final int LIMITE_MAXIMO = 3;
        boolean resp = false;

        try {
            coneLocal = new Conexion().getCone();

            // 1. Validar cuántos registros tiene este dueño en la tabla consola
            String sqlConteo = "SELECT COUNT(*) FROM consola WHERE idDuenio = ?";
            PreparedStatement psConteo = coneLocal.prepareStatement(sqlConteo);
            psConteo.setInt(1, c.getIdDuenio());
            ResultSet rs = psConteo.executeQuery();

            int cantidadActual = 0;
            if (rs.next()) {
                cantidadActual = rs.getInt(1);
            }

            if (cantidadActual >= LIMITE_MAXIMO) {
                System.out.println("El usuario ya alcanzó el límite de " + LIMITE_MAXIMO + " registros.");
                return false;
            }

            // 2. Ejecutar el INSERT con todas las columnas de consola
            String sqlInsert = """
                INSERT INTO consola (
                    nombre,
                    tipo,
                    codigoFabrica,
                    marca,
                    anioFabricacion,
                    modelo,
                    fechaUltimaMantencion,
                    estadoConsola,
                    cantidadControles,
                    tieneLector_disco,
                    estadoBateria_portatil,
                    estadoPantalla_portatil,
                    conectableTv,
                    estadoControlesConsPiso,
                    idDuenio,
                    unidadRegistro
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 1)
                """;

            PreparedStatement psInsert = coneLocal.prepareStatement(sqlInsert);

            // Campos obligatorios comunes (NOT NULL)
            psInsert.setString(1, c.getNombreConsola());
            psInsert.setString(2, c.getTipo());
            psInsert.setString(3, c.getCodigoFabrica());
            psInsert.setString(4, c.getMarca());
            psInsert.setInt(5, c.getAnioFabricacion());
            psInsert.setString(6, c.getModelo());
            psInsert.setDate(7, java.sql.Date.valueOf(c.getFecha_ultima_mantencion().toLocalDate())); // Si es LocalDate
            psInsert.setString(8, c.getEstadoConsola());

            // Inicializar los campos opcionales (NULL) por defecto
            psInsert.setNull(9, java.sql.Types.INTEGER);   // cantidadControles
            psInsert.setNull(10, java.sql.Types.BOOLEAN);  // tieneLector_disco
            psInsert.setNull(11, java.sql.Types.VARCHAR);  // estadoBateria_portatil
            psInsert.setNull(12, java.sql.Types.VARCHAR);  // estadoPantalla_portatil
            psInsert.setNull(13, java.sql.Types.BOOLEAN);  // conectableTv
            psInsert.setNull(14, java.sql.Types.VARCHAR);  // estadoControlesConsPiso

            // Rellenar solo los atributos según la subclase (ajusta los nombres a tus clases hijas)
            if (c instanceof AnPiso p) {
                psInsert.setString(14, p.getEstadoControles());
            } else if (c instanceof Portatil po) {
                psInsert.setString(11, po.getEstadoBateria());
                psInsert.setString(12, po.getEstadoPantalla());
                psInsert.setBoolean(13, po.isSeConectaTv());
            } else if (c instanceof Mesa m) {
                psInsert.setInt(9, m.getCantidadControles());
                psInsert.setBoolean(10, m.isLectorDisco());
            }

            // Campos obligatorios finales (NOT NULL)
            psInsert.setInt(15, c.getIdDuenio());

            resp = psInsert.executeUpdate() > 0;

        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return resp;
    }

    public boolean modificarConsola(Consola c) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
            UPDATE consola
            SET nombre = ?,
                tipo = ?,
                marca = ?,
                anioFabricacion = ?,
                modelo = ?,
                fechaUltimaMantencion = ?,
                estadoConsola = ?,
                cantidadControles = ?,
                tieneLector_disco = ?,
                estadoBateria_portatil = ?,
                estadoPantalla_portatil = ?,
                conectableTv = ?,
                estadoControlesConsPiso = ?
            WHERE codigoFabrica = ?
            """;

            PreparedStatement ps = coneLocal.prepareStatement(sql);

            // Campos comunes de Consola
            ps.setString(1, c.getNombreConsola());
            ps.setString(3, c.getMarca());
            ps.setInt(4, c.getAnioFabricacion());
            ps.setString(5, c.getModelo());
            ps.setDate(6, java.sql.Date.valueOf(c.getFecha_ultima_mantencion().toLocalDate()));
            ps.setString(7, c.getEstadoConsola());

            // Campos específicos según el tipo de consola
            if (c instanceof Portatil p) {
                ps.setString(2, "Portatil");
                ps.setNull(8, Types.INTEGER);                    // cantidadControles
                ps.setNull(9, Types.BOOLEAN);                    // tieneLector de disco
                ps.setString(10, p.getEstadoBateria());          // estadoBateria de consola portatil
                ps.setString(11, p.getEstadoPantalla());         // estadoPantalla de consola portatil
                ps.setBoolean(12, p.isSeConectaTv());            // conectableTv
                ps.setNull(13, Types.VARCHAR);                   // estadoControlesConsPiso
            } else if (c instanceof Mesa m) {
                ps.setString(2, "Mesa");
                ps.setInt(8, m.getCantidadControles());          // cantidadControles
                ps.setBoolean(9, m.isLectorDisco());             // tieneLector de disco
                ps.setNull(10, Types.VARCHAR);                   // estadoBateria de consola portatil
                ps.setNull(11, Types.VARCHAR);                   // estadoPantalla de consola portatil
                ps.setNull(12, Types.BOOLEAN);                   // conectableTv
                ps.setNull(13, Types.VARCHAR);                   // estadoControlesConsPiso
            } else if (c instanceof AnPiso ap) {
                ps.setString(2, "Anclada Piso");
                ps.setNull(8, Types.INTEGER);                    // cantidadControles
                ps.setNull(9, Types.BOOLEAN);                    // tieneLector de disco
                ps.setNull(10, Types.VARCHAR);                   // estadoBateria de consola portatil
                ps.setNull(11, Types.VARCHAR);                   // estadoPantalla de consola portatil
                ps.setNull(12, Types.BOOLEAN);                   // conectableTv
                ps.setString(13, ap.getEstadoControles());       // estadoControlesConsPiso
            } else {
                return false;
            }

            // Clave única para identificar qué consola actualizar
            ps.setString(14, c.getCodigoFabrica());

            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return resp;
    }
    public boolean eliminarConsola(int idConsola) throws SQLException {
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
               DELETE FROM consola
               WHERE idConsola = ?
               """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setInt(1, idConsola);
            int i = ps.executeUpdate();
            if (i == 1) {
                resp = true;
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return resp;
    }

    public ArrayList<Consola> obtenerConsolas() throws SQLException {
        ArrayList<Consola> consolas = new ArrayList<>();
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
               SELECT * FROM consola
               """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int idConsola = rs.getInt("idConsola");
                String nombre = rs.getString("nombre de la consola");
                String tipo = rs.getString("tipo");
                String codigo = rs.getString("codigo de fabrica");
                String marca = rs.getString("marca");
                int anioFab = rs.getInt("año de fabricacion");
                String modelo = rs.getString("modelo");
                java.sql.Date fechaSql = rs.getDate("fecha ultima mantencion");
                LocalDate fechaUltimaMantencion = (fechaSql != null) ? fechaSql.toLocalDate() : null;
                String estadoConsola = rs.getString("estado de consola");
                int idDuenio = rs.getInt("idDuenio");

                Consola c = null;

                if ("Portatil".equalsIgnoreCase(tipo)) {
                    boolean seConectaTv = rs.getBoolean("es conectable a Tv");
                    String estadoBateria = rs.getString("estado bateria consola portatil");
                    String estadoPantalla = rs.getString("estado pantalla consola portatil");
                    c = new Portatil(codigo, marca, anioFab, modelo, fechaUltimaMantencion, nombre, estadoConsola, seConectaTv, estadoBateria, estadoPantalla);
                } else if ("Mesa".equalsIgnoreCase(tipo)) {
                    int cantidadControles = rs.getInt("Cantidad de controles consola de mesa");
                    boolean lectorDisco = rs.getBoolean("Tiene lector de disco");
                    c = new Mesa(codigo, marca, anioFab, modelo, fechaUltimaMantencion, nombre, estadoConsola, cantidadControles, lectorDisco);
                } else if ("Anclada Piso".equalsIgnoreCase(tipo)) {
                    String estadoControles = rs.getString("Estado de controles de consola de piso");
                    c = new AnPiso(codigo, marca, anioFab, modelo, fechaUltimaMantencion, nombre, estadoConsola, estadoControles);
                }

                if (c != null) {
                    c.setIdConsola(idConsola);
                    c.setIdDuenio(idDuenio);
                    consolas.add(c);
                }
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return consolas;
    }

    public Consola obtenerConsola(int idConsola) throws SQLException {
        Consola consola = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
               SELECT * FROM consola WHERE idConsola = ?
               """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setInt(1, idConsola);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String nombre = rs.getString("nombre de la consola");
                String tipo = rs.getString("tipo");
                String codigo = rs.getString("codigo de fabrica");
                String marca = rs.getString("marca");
                int anioFab = rs.getInt("año de fabricacion");
                String modelo = rs.getString("modelo");
                java.sql.Date fechaSql = rs.getDate("fecha ultima mantencion");
                LocalDate fechaUltimaMantencion = (fechaSql != null) ? fechaSql.toLocalDate() : null;
                String estadoConsola = rs.getString("estado de consola");
                int idDuenio = rs.getInt("idDuenio");

                if ("Portatil".equalsIgnoreCase(tipo)) {
                    boolean seConectaTv = rs.getBoolean("es conectable a Tv");
                    String estadoBateria = rs.getString("estado bateria consola portatil");
                    String estadoPantalla = rs.getString("estado pantalla consola portatil");
                    consola = new Portatil(codigo, marca, anioFab, modelo, fechaUltimaMantencion, nombre, estadoConsola, seConectaTv, estadoBateria, estadoPantalla);
                } else if ("Mesa".equalsIgnoreCase(tipo)) {
                    int cantidadControles = rs.getInt("Cantidad de controles consola de mesa");
                    boolean lectorDisco = rs.getBoolean("Tiene lector de disco");
                    consola = new Mesa(codigo, marca, anioFab, modelo, fechaUltimaMantencion, nombre, estadoConsola, cantidadControles, lectorDisco);
                } else if ("Anclada Piso".equalsIgnoreCase(tipo)) {
                    String estadoControles = rs.getString("Estado de controles de consola de piso");
                    consola = new AnPiso(codigo, marca, anioFab, modelo, fechaUltimaMantencion, nombre, estadoConsola, estadoControles);
                }

                if (consola != null) {
                    consola.setIdConsola(idConsola);
                    consola.setIdDuenio(idDuenio);
                }
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return consola;
    }

}
