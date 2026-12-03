package Logica;

import Conexion.Cls_Conexion;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

/**
 *
 * @author 2RJ27LA_RS6
 */
public class Cls_Paciente {

    private final String SQL_INSERT = "INSERT INTO paciente (Clave, Nombre, Edad, Genero, Edo_civil, Ocupacion, Calle, No, Colonia, Municipio, Estado, CP, Telefono, Email) values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private PreparedStatement PS;
    private final Cls_Conexion CN;

    public Cls_Paciente() {
        PS = null;
        CN = new Cls_Conexion();
    }
    
    

    public int insertDatos(String Clave, String nombre, int edad, String genero, String edo_civil, String ocupacion, String calle, int no, String colonia, String municipio, String estado, int cp, int telefono, String email) {
        try {
            PS = CN.getConnection().prepareStatement(SQL_INSERT);
            PS.setString(1, Clave);
            PS.setString(2, nombre);
            PS.setInt(3, edad);
            PS.setString(4, genero);
            PS.setString(5, edo_civil);
            PS.setString(6, ocupacion);
            PS.setString(7, calle);
            PS.setInt(8, no);
            PS.setString(9, colonia);
            PS.setString(10, municipio);
            PS.setString(11, estado);
            PS.setInt(12, cp);
            PS.setInt(13, telefono);
            PS.setString(14, email);
            int res = PS.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null, "Registro guardado..");
            } else {
                JOptionPane.showMessageDialog(null, "Error al guardar registro");
            }
        } catch (Exception e) {
            System.err.println("Error al guardar los datos en la bd: " + e.getMessage());
        } finally {
            PS = null;
            CN.close();
        }
        return 0;

    }
}
