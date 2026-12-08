package cl.duoc.playnow.examen_final.repository;

import cl.duoc.playnow.examen_final.model.*;
import cl.duoc.playnow.examen_final.utils.Conexion;

import java.sql.*;
import java.util.ArrayList;

public class PlayNowRepository {
    /* ↓ Inicio de tu código ↓ */
    private Connection coneLocal;

    public PlayNowRepository(){
    }



    public boolean agregarDuenio(Duenio d) throws SQLException{
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
                   INSERT INTO duenio VALUES (?,?,?,?)
                   """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(1, d.getRut());
            ps.setString(2, d.getNombreCompleto());
            ps.setInt(3, d.getTelefono());
            ps.setDate(4, Date.valueOf(d.getFecha_nacimiento()));
            int i = ps.executeUpdate();
            if (i==1){
                resp = true;
            }
        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return resp;
    }

    public boolean agregarConsola(Consola c) throws SQLException {
        final int LIMITE_MAXIMO = 3;
        boolean agregado = false;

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

            agregado = psInsert.executeUpdate() > 0;

        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return agregado;
    }

    public boolean modificarVivienda(Vivienda v) throws SQLException{
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
        UPDATE vivienda
        SET tipo = ?,
            codigo = ?,
            superficie = ?,
            habitaciones = ?,
            piso = ?,
            gasto_comun = ?,
            estacionamiento_asignado = ?,
            tiene_patio = ?
        WHERE id = ?
        """;


            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(2, v.getCodigo());
            ps.setDouble(3, v.getSuperficie());
            ps.setDouble(4, v.getHabitaciones());

            if (v instanceof Departamento dp){
                ps.setString(1, "Departamento");
                ps.setInt(5, dp.getPiso());
                ps.setBoolean(6, dp.isGastoComunAlDia());
                ps.setBoolean(7, dp.tieneEstacionamientoAsignado());
                ps.setNull(8, Types.BOOLEAN);
            }else if (v instanceof Casa cs){
                ps.setString(1, "Casa");
                ps.setInt(5, Types.INTEGER);
                ps.setNull(6, Types.BOOLEAN);
                ps.setNull(7, Types.BOOLEAN);
                ps.setBoolean(8, cs.isTienePatio());
            }
            ps.setInt(9, v.getId());
            int i = ps.executeUpdate();
            if (i==1){
                resp = true;
            }
        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return resp;
    }

    public boolean eliminarVivienda(int id) throws SQLException{
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
                   DELETE vivienda WHERE id=? FROM vivienda
                   """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setInt(1, id);
            int i = ps.executeUpdate();
            if (i==1){
                resp = true;
            }
        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return resp;
    }

    public ArrayList<Vivienda> obtenerViviendas() throws SQLException {
        ArrayList<Vivienda> viviendas = new ArrayList<>();
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
               SELECT * FROM vivienda
               """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int id = rs.getInt(1);
                String tipo = rs.getString(2);
                String codigo = rs.getString(3);
                double superficie = rs.getDouble(4);
                double habitacion = rs.getDouble(5);

                Vivienda vs;
                if ("Departamento".equalsIgnoreCase(tipo)) {
                    int piso = rs.getInt(6);
                    boolean gasto_comun = rs.getBoolean(7);
                    boolean estacionamiento_asignado = rs.getBoolean(8);
                    vs = new Departamento(id, tipo, codigo, superficie, habitacion, piso, gasto_comun, estacionamiento_asignado);
                } else {
                    boolean tienepatio = rs.getBoolean(9);
                    vs = new Casa(id, tipo, codigo, superficie, habitacion, tienepatio);
                }
                viviendas.add(vs);
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return viviendas;
    }

    public Vivienda obtenerVivienda(int id) throws SQLException {
        Vivienda vivienda = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
               SELECT * FROM vivienda WHERE id = ?
               """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                String tipo = rs.getString(2);
                String codigo = rs.getString(3);
                double superficie = rs.getDouble(4);
                double habitacion = rs.getDouble(5);

                if ("Departamento".equalsIgnoreCase(tipo)) {
                    int piso = rs.getInt(6);
                    boolean gasto_comun = rs.getBoolean(7);
                    boolean estacionamiento_asignado = rs.getBoolean(8);
                    vivienda = new Departamento(id, tipo, codigo, superficie, habitacion, piso, gasto_comun, estacionamiento_asignado);
                } else {
                    boolean tienepatio = rs.getBoolean(9);
                    vivienda = new Casa(id, tipo, codigo, superficie, habitacion, tienepatio);
                }
            }
        } catch (Exception ex) {
            System.err.println(ex.getMessage());
        } finally {
            if (coneLocal != null) {
                coneLocal.close();
            }
        }
        return vivienda;
    }

}
