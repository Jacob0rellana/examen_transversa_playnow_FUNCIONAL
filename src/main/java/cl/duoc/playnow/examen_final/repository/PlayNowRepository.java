package cl.duoc.playnow.examen_final.repository;

import cl.duoc.playnow.examen_final.model.Consola;
import cl.duoc.playnow.examen_final.model.Portatil;
import cl.duoc.playnow.examen_final.utils.Conexion;

import java.sql.*;
import java.util.ArrayList;

public class PlayNowRepository {
    /* ↓ Inicio de tu código ↓ */
    private Connection coneLocal;

    public PlayNowRepository(){
    }

    public boolean agregarConsola(Consola c) throws SQLException{
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
                   INSERT INTO consola VALUES (NULL, ?,?,?,?,?,?,?,?,?,?,?,?,?,?)
                   """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ps.setString(2, c.getNombreConsola());
            ps.setString(4, c.getCodigoFabrica());
            ps.setString(5, c.getMarca());
            ps.setInt(6, c.getAnioFabricacion());
            ps.setString(7, c.getModelo());
            ps.setDate(8, c.getFecha_ultima_mantencion());
            ps.setDouble(4, c.getHabitaciones());

            if (c instanceof Portatil p){
                ps.setString(3, "Portatil");
                ps.setInt(5, dp.getPiso());
                ps.setBoolean(6, dp.isGastoComunAlDia());
                ps.setBoolean(7, dp.tieneEstacionamientoAsignado());
                ps.setNull(8, Types.BOOLEAN);
            }else if (c instanceof Casa cs){
                ps.setString(1, "Casa");
                ps.setInt(5, Types.INTEGER);
                ps.setNull(6, Types.BOOLEAN);
                ps.setNull(7, Types.BOOLEAN);
                ps.setBoolean(8, cs.isTienePatio());
            }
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


    public boolean modificarVivienda(Vivienda v) throws SQLException{
        boolean resp = false;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
                   UPDATE vivienda SET    tipo=? ,
                                           codigo =?,
                                           superficie =?,
                                           habitaciones =?,
                                           piso =?,
                                           gasto_comun =?,
                                           estacionamiento_asignado =?,
                                           tiene_patio=?
                   WHERE id=?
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
                   DELETE vivienda WHERE id=? 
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

    public ArrayList<Vivienda> obtenerViviendas() throws SQLException{
        ArrayList<Vivienda> viviendas = new ArrayList<>();
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
                   SELECT * FROM vivienda
                   """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            Vivienda vs = null;
            while (rs.next()){
                int id = rs.getInt(1);
                String codigo = rs.getString(3);
                double superficie = rs.getDouble(4);
                double habitacion = rs.getDouble(5);

                String tipo = rs.getString(2);
                if (tipo.equals("Departamento")){
                    int piso = rs.getInt(6);
                    boolean gasto_comun = rs.getBoolean(7);
                    boolean estacionamiento_asignado = rs.getBoolean(8);
                    vs = new Departamento(id, tipo, codigo, superficie, habitacion, piso,gasto_comun, estacionamiento_asignado);
                }else{
                    boolean tienepatio = rs.getBoolean(9);
                    vs = new Casa(id, tipo, codigo, superficie, habitacion, tienepatio);
                }
            }
            viviendas.add(vs);
        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return viviendas;
    }

    public Vivienda obtenerVivienda(int id) throws SQLException{
        Vivienda vivienda = null;
        try {
            coneLocal = new Conexion().getCone();
            String sql = """
                   SELECT * FROM vivienda WHERE id=?
                   """;
            PreparedStatement ps = coneLocal.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            Vivienda vs;
            while (rs.next()){
                String codigo = rs.getString(3);
                Double superficie = rs.getDouble(4);
                Double habitacion = rs.getDouble(5);

                String tipo = rs.getString(2);
                if (tipo.equals("Departamento")){
                    int piso = rs.getInt(6);
                    boolean gasto_comun = rs.getBoolean(7);
                    boolean estacionamiento_asignado = rs.getBoolean(8);
                    vs = new Departamento(id, tipo, codigo, superficie, habitacion, piso,gasto_comun, estacionamiento_asignado);
                }else{
                    boolean tienepatio = rs.getBoolean(9);
                    vs = new Casa(id, tipo, codigo, superficie, habitacion, tienepatio);
                }
            }
            vivienda.add(vs);
        }catch (Exception ex){
            System.err.println(ex.getMessage());
        }finally {
            coneLocal.close();
        }
        return vivienda;
    }
    /* ↑ Fin de tu código ↑ */

}
