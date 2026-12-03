package Logica;

import Conexion.Cls_Conexion;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;

/**
 *
 * @author 2RJ27LA_RS6
 */
public class Cls_Interrogatorio {
    
    private final String SQL_INSERT = "INSERT INTO interrogatorio (Preg1, Preg2, Preg3, Preg4, Preg5, Fecha_ult, Preg6, Preg7, Preg8, Preg9) values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private PreparedStatement PS;
    private final Cls_Conexion CN;
    
    public Cls_Interrogatorio() {
        PS = null;
        CN = new Cls_Conexion();
    }
    
    public int insertDatos(int preg1, int preg2, int preg3, int preg4, int preg5, String fecha_ult, String preg6, int preg7, String preg8, String preg9) {
        try {
            PS = CN.getConnection().prepareStatement(SQL_INSERT);
            PS.setInt(1, preg1);
            PS.setInt(2, preg2);
            PS.setInt(3, preg3);
            PS.setInt(4, preg4);
            PS.setInt(5, preg5);
            PS.setString(6, fecha_ult);
            PS.setString(7, preg6);
            PS.setInt(8, preg7);
            PS.setString(9, preg8);
            PS.setString(10, preg9);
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
