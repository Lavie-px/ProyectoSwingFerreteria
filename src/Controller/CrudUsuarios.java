
package Controller;
import Modelo.Conexion;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class CrudUsuarios {
    
    public ResultSet listatTodos(){
        String sql = "SELECT * FROM users";
        
        try {
            Conexion con = new Conexion();
            Connection ActiveCon = con.getConexion();
            
            Statement SqlSentence = ActiveCon.createStatement();
            return SqlSentence.executeQuery(sql);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"error al listar");
            return null;
        }
    }
    
    public void Grabar(String rutUsuario, String dv, String nombreUsuario, String passwordUsuario, String nombreRealUsuario, String tipoUsuario){
        
        String sql = "INSERT INTO users(rutUsuario, dv, username, password, realName, userType)"+"VALUES (?,?,?,?,?,?)";
        
        try {
            Conexion con = new Conexion();
            Connection ActiveCon = con.getConexion();
            
            PreparedStatement SqlSentence = ActiveCon.prepareStatement(sql);
            SqlSentence.setString(1, rutUsuario);
            SqlSentence.setString(2, dv);
            SqlSentence.setString(3, nombreUsuario);
            SqlSentence.setString(4, passwordUsuario);
            SqlSentence.setString(5, nombreRealUsuario);
            SqlSentence.setString(6, tipoUsuario);

            SqlSentence.executeUpdate();
            JOptionPane.showMessageDialog(null,"Datos guardados con exito","Exito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,"error al grabar","ERROR", JOptionPane.ERROR_MESSAGE);
           
        }
    }
    
    public ResultSet Buscar(String rutBuscado) {
        String sql = "SELECT * FROM users WHERE rutUsuario = ?";
        try {
            Conexion con = new Conexion();
            Connection ActiveCon = con.getConexion();

            PreparedStatement consultaSQL = ActiveCon.prepareStatement(sql);
            consultaSQL.setString(1, rutBuscado);

           
            return consultaSQL.executeQuery();

        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Error al buscar: " + error.getMessage());
            return null;
        }
    }
    
    public void modificar(String rut, String dv, String usuario, String clave, String nombres, String tipoUsuario){
        String sql = "UPDATE users SET username=?, password=?, realName=?, userType=? WHERE rutUsuario=? AND dv=?";
        
        try {
            Conexion con = new Conexion();
            Connection ActiveCon = con.getConexion();
            
            PreparedStatement consultaSQL = ActiveCon.prepareStatement(sql);
            
            
            consultaSQL.setString(1,usuario);
            consultaSQL.setString(2,clave);
            consultaSQL.setString(3,nombres);
            consultaSQL.setString(4,tipoUsuario);
            consultaSQL.setString(5,rut);
            consultaSQL.setString(6,dv);
            
            consultaSQL.executeUpdate();
            JOptionPane.showMessageDialog(null, "Datos actualizados correctamente", "Exito", JOptionPane.INFORMATION_MESSAGE);
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Error al modificar "+error.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void eliminar(String rutAEliminar){
        String sql = "DELETE FROM users WHERE rutUsuario=?";
        
        try {
            Conexion con = new Conexion();
            Connection ActiveCon = con.getConexion();
            
            PreparedStatement consultaSQL = ActiveCon.prepareStatement(sql);
            consultaSQL.setString(1,rutAEliminar);
            
            int filas = consultaSQL.executeUpdate();
            
            if(filas > 0){
                JOptionPane.showMessageDialog(null, "Usuario eliminado correctamente", "Exito", JOptionPane.INFORMATION_MESSAGE);  
            }else{
                JOptionPane.showMessageDialog(null, "No se encontro el rut", "Advertencia", JOptionPane.WARNING_MESSAGE);
            }
           
        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Error al eliminar "+error.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}


