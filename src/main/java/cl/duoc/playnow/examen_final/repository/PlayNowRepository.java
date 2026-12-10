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
            ps.setDate(4, java.sql.Date.valueOf(d.getFecha_nacimiento()));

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
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();

            // 1. Validar que la consola traiga un RUT
            if (c.getRutDuenioConsola() == null || c.getRutDuenioConsola().isBlank()) {
                throw new SQLException("Debe ingresar o seleccionar el RUT del dueño.");
            }
            String rutLimpio = c.getRutDuenioConsola().trim();

            // 2. Consultar si el RUT existe en la tabla duenio
            String sqlRutDuenio = "SELECT rut FROM duenio WHERE rut = ?";
            try (PreparedStatement psRut = coneLocal.prepareStatement(sqlRutDuenio)) {
                psRut.setString(1, rutLimpio);
                try (ResultSet rsRut = psRut.executeQuery()) {
                    if (!rsRut.next()) {
                        throw new SQLException("Error: El rut que indico no esta ingresado.");
                    }
                }
            }

            // 3. Restringir máximo 3 consolas por RUT de dueño
            String sqlConteo = "SELECT COUNT(*) AS total FROM consola WHERE rutDuenio = ?";
            try (PreparedStatement psConteo = coneLocal.prepareStatement(sqlConteo)) {
                psConteo.setString(1, rutLimpio);
                try (ResultSet rsConteo = psConteo.executeQuery()) {
                    if (rsConteo.next() && rsConteo.getInt("total") >= 3) {
                        throw new SQLException("Error: No se puede ingresar mas de 3 consolas.");
                    }
                }
            }

            // 4. Ejecutar el INSERT con todas las columnas de consola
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
                rutDuenio,
                unidadRegistro
            )
            VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 1)
            """;

            try (PreparedStatement psInsert = coneLocal.prepareStatement(sqlInsert)) {
                // Campos obligatorios comunes (NOT NULL)
                psInsert.setString(1, c.getNombreConsola());
                psInsert.setString(2, c.getTipo());
                psInsert.setString(3, c.getCodigoFabrica());
                psInsert.setString(4, c.getMarca());
                psInsert.setInt(5, c.getAnioFabricacion());
                psInsert.setString(6, c.getModelo());
                psInsert.setDate(7, java.sql.Date.valueOf(c.getFecha_ultima_mantencion().toLocalDate()));
                psInsert.setString(8, c.getEstadoConsola());

                // Inicializar los campos opcionales (NULL) por defecto
                psInsert.setNull(9, java.sql.Types.INTEGER);
                psInsert.setNull(10, java.sql.Types.BOOLEAN);
                psInsert.setNull(11, java.sql.Types.VARCHAR);
                psInsert.setNull(12, java.sql.Types.VARCHAR);
                psInsert.setNull(13, java.sql.Types.BOOLEAN);
                psInsert.setNull(14, java.sql.Types.VARCHAR);

                // Rellenar solo los atributos según la subclase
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

                // Usar el mismo rutLimpio que se validó
                psInsert.setString(15, rutLimpio);

                resp = psInsert.executeUpdate() > 0;
            }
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
                String nombre = rs.getString("nombre");
                String tipo = rs.getString("tipo");
                String codigo = rs.getString("codigoFabrica");
                String marca = rs.getString("marca");
                int anioFab = rs.getInt("anioFabricacion");
                String modelo = rs.getString("modelo");
                java.sql.Date fechaSql = rs.getDate("fechaUltimaMantencion");
                LocalDate fechaUltimaMantencion = (fechaSql != null) ? fechaSql.toLocalDate() : null;
                String estadoConsola = rs.getString("estadoConsola");
                String rutDuenio = rs.getString("rutDuenio");

                Consola c = null;

                String tipoLimpio = (tipo != null) ? tipo.trim() : "";

                if ("Portatil".equalsIgnoreCase(tipoLimpio) || "Portátil".equalsIgnoreCase(tipoLimpio)) {
                    boolean seConectaTv = rs.getBoolean("conectableTv");
                    String estadoBateria = rs.getString("estadoBateria_portatil");
                    String estadoPantalla = rs.getString("estadoPantalla_portatil");
                    c = new Portatil(idConsola, codigo, marca, anioFab, modelo, fechaUltimaMantencion,
                            nombre, estadoConsola, rutDuenio, seConectaTv, estadoBateria, estadoPantalla);

                } else if ("Mesa".equalsIgnoreCase(tipoLimpio)) {
                    int cantidadControles = rs.getInt("cantidadControles");
                    boolean lectorDisco = rs.getBoolean("tieneLector_disco");
                    c = new Mesa(idConsola, codigo, marca, anioFab, modelo, fechaUltimaMantencion,
                            nombre, estadoConsola, rutDuenio, cantidadControles, lectorDisco);

                } else if ("Anclada Piso".equalsIgnoreCase(tipoLimpio)
                        || "AnPiso".equalsIgnoreCase(tipoLimpio)
                        || "Anclada al Piso".equalsIgnoreCase(tipoLimpio)) {
                    String estadoControles = rs.getString("estadoControlesConsPiso");
                    c = new AnPiso(idConsola, codigo, marca, anioFab, modelo, fechaUltimaMantencion,
                            nombre, estadoConsola, rutDuenio, estadoControles);
                } else {
                    System.err.println("TIPO NO RECONOCIDO EN BD: [" + tipo + "]");
                }

                if (c != null) {
                    consolas.add(c);
                }
            }
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return consolas;
    }

    public ArrayList<Consola> obtenerConsolasPorRut(String rutDuenio) throws SQLException {
        ArrayList<Consola> consolas = new ArrayList<>();
        try {
            coneLocal = new Conexion().getCone();
            String sql = "SELECT * FROM consola WHERE rutDuenio = ? ORDER BY idConsola";
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, rutDuenio.trim());
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int idConsola = rs.getInt("idConsola");
                String nombre = rs.getString("nombre");
                String tipo = rs.getString("tipo");
                String codigo = rs.getString("codigoFabrica");
                String marca = rs.getString("marca");
                int anioFab = rs.getInt("anioFabricacion");
                String modelo = rs.getString("modelo");
                java.sql.Date fechaSql = rs.getDate("fechaUltimaMantencion");
                LocalDate fechaUltimaMantencion = (fechaSql != null) ? fechaSql.toLocalDate() : null;
                String estadoConsola = rs.getString("estadoConsola");
                String rut = rs.getString("rutDuenio");

                Consola c = null;

                if ("Portatil".equalsIgnoreCase(tipo) || "Portátil".equalsIgnoreCase(tipo)) {
                    boolean seConectaTv = rs.getBoolean("conectableTv");
                    String estadoBateria = rs.getString("estadoBateria_portatil");
                    String estadoPantalla = rs.getString("estadoPantalla_portatil");
                    c = new Portatil(idConsola, codigo, marca, anioFab, modelo, fechaUltimaMantencion,
                            nombre, estadoConsola, rut, seConectaTv, estadoBateria, estadoPantalla);

                } else if ("Mesa".equalsIgnoreCase(tipo)) {
                    int cantidadControles = rs.getInt("cantidadControles");
                    boolean lectorDisco = rs.getBoolean("tieneLector_disco");
                    c = new Mesa(idConsola, codigo, marca, anioFab, modelo, fechaUltimaMantencion,
                            nombre, estadoConsola, rut, cantidadControles, lectorDisco);

                } else if ("Anclada Piso".equalsIgnoreCase(tipo) || "AnPiso".equalsIgnoreCase(tipo)) {
                    String estadoControles = rs.getString("estadoControlesConsPiso");
                    c = new AnPiso(idConsola, codigo, marca, anioFab, modelo, fechaUltimaMantencion,
                            nombre, estadoConsola, rut, estadoControles);
                }

                if (c != null) {
                    consolas.add(c);
                }
            }
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return consolas;
    }

}
