
package Controller;
import Modelo.Conexion;
import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class CrudProductos {
    
    public ResultSet listatTodos(){
        String sql = "SELECT * FROM Products";
        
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
    
    public void Grabar(String nombreProducto, int precio, int stock){
        
        String sql = "INSERT INTO Products(productName, productPrice, productStock)"+"VALUES (?,?,?)";
        
        try {
            Conexion con = new Conexion();
            Connection ActiveCon = con.getConexion();
            
            PreparedStatement SqlSentence = ActiveCon.prepareStatement(sql);
            
            SqlSentence.setString(1, nombreProducto);
            SqlSentence.setInt(2, precio);
            SqlSentence.setInt(3, stock);
            
            SqlSentence.executeUpdate();
            JOptionPane.showMessageDialog(null,"Datos guardados con exito","Exito", JOptionPane.INFORMATION_MESSAGE);
        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null,"error al grabar","ERROR", JOptionPane.ERROR_MESSAGE);
           
        }
    }
    
    // Método buscar por rut
    public ResultSet Buscar(int nombreProducto) {
        String sql = "SELECT * FROM Products WHERE idProduct = ?";
        try {
            Conexion con = new Conexion();
            Connection ActiveCon = con.getConexion();

            PreparedStatement consultaSQL = ActiveCon.prepareStatement(sql);
            consultaSQL.setInt(1, nombreProducto);

           
            return consultaSQL.executeQuery();

        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Error al buscar: " + error.getMessage());
            return null;
        }
    }
    
    // Método Eliminar
    public void eliminar(String idProducto) {
        String sql = "DELETE FROM Products WHERE idProduct = ?";

        try {
            Conexion con = new Conexion();
            Connection ActiveCon = con.getConexion();

            PreparedStatement consultaSQL = ActiveCon.prepareStatement(sql);
            consultaSQL.setString(1, idProducto);

            int filas = consultaSQL.executeUpdate();

            if (filas > 0) {
                JOptionPane.showMessageDialog(null, "Registro eliminado correctamente.");
            } else {
                JOptionPane.showMessageDialog(null, "No se encontró un alumno con ese RUT.");
            }

            ActiveCon.close();

        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Error al eliminar: " + error.getMessage());
        }
    }
    
    // Método Modificar
    public void modificar(int idProducto, String nombreProducto, int precio, int stock) {

        String sql = "UPDATE Products SET productName=?, productPrice=?, productStock=? WHERE idProduct=?";

        try {
            Conexion con = new Conexion();
            Connection ActiveCon = con.getConexion();

            PreparedStatement consultaSQL = ActiveCon.prepareStatement(sql);
            consultaSQL.setString(1, nombreProducto); 
            consultaSQL.setInt(2, precio);            
            consultaSQL.setInt(3, stock);             
            consultaSQL.setInt(4, idProducto); 

            consultaSQL.executeUpdate();
            JOptionPane.showMessageDialog(null, "Datos actualizados correctamente","Exito",JOptionPane.INFORMATION_MESSAGE);
            ActiveCon.close();

        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Error al modificar: " + error.getMessage(),"Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public void ActualizarStock(int idProducto,int cantidadComrada, int stockActual) {

        String sql = "UPDATE Products SET productStock=? WHERE idProduct=?";

        try {
            Conexion con = new Conexion();
            Connection ActiveCon = con.getConexion();
            
            int nuevoStock = stockActual - cantidadComrada;

            // 3. Evitar stock negativo
            if (nuevoStock < 0) {
                JOptionPane.showMessageDialog(null, "No hay suficiente stock disponible.","Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            PreparedStatement consultaSQL = ActiveCon.prepareStatement(sql);
            consultaSQL.setInt(1, nuevoStock);            
            consultaSQL.setInt(2, idProducto); 

            consultaSQL.executeUpdate();
            JOptionPane.showMessageDialog(null, "Venta Hecha correctamente","Exito",JOptionPane.INFORMATION_MESSAGE);
            ActiveCon.close();

        } catch (SQLException error) {
            JOptionPane.showMessageDialog(null, "Error al hacer la venta: " + error.getMessage(),"Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}


