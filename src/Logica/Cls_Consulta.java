package Logica;

import Conexion.Cls_Conexion;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

/**
 *
 * @author 2RJ27LA_RS6
 */
public class Cls_Consulta {
    
    private final String SQL_INSERT = "INSERT INTO consulta (Fecha, Hora, Org_dentario, Diagnostico, Costo, Anticipo, Hora_prox, Fecha_prox) values(?, ?, ?, ?, ?, ?, ?, ?)";
    private PreparedStatement PS;
    private final Cls_Conexion CN;
    
    public Cls_Consulta() {
        PS = null;
        CN = new Cls_Conexion();
    }
    
    public int insertDatos(String fecha, String hora, String org_dent, String diagnos, int costo, int anticipo, String fecha_prox, String hora_prox) {
        try {
            PS = CN.getConnection().prepareStatement(SQL_INSERT);
            PS.setString(1, fecha);
            PS.setString(2, hora);
            PS.setString(3, org_dent);
            PS.setString(4, diagnos);
            PS.setInt(5, costo);
            PS.setInt(6, anticipo);
            PS.setString(7, fecha_prox);
            PS.setString(8, hora_prox);
            int res = PS.executeUpdate();
            if (res > 0){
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