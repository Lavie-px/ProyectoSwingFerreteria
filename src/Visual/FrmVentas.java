/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Visual;

import Controller.CrudProductos;
import Controller.Operacion;
import Controller.Sesion;
import Modelo.Conexion;
import java.sql.SQLException;
import java.awt.Color;
import java.awt.event.ActionEvent;
import javax.swing.AbstractAction;
import javax.swing.JComponent;
import javax.swing.JOptionPane;
import javax.swing.KeyStroke;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import javax.swing.table.DefaultTableModel;
/**
 *
 * @author jose9
 */
public class FrmVentas extends javax.swing.JFrame {
    Conexion con = new Conexion();
    CrudProductos FerreteriaCrud = new CrudProductos();
    Sesion ObjSesion = new Sesion();
    String tipoUsuario = ObjSesion.getTipoUsuario();
    
    public FrmVentas(String tipoUsuario){
        this.setUndecorated(true);
        initComponents();
        setSize(1062,665);
        setLocationRelativeTo(null);
        setResizable(false);
        configurarPorRol(tipoUsuario);
        MostrarDatosTabla();
        
        getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("ESCAPE"), "salir");
        getRootPane().getActionMap().put("salir", new AbstractAction() {
        @Override
        public void actionPerformed(ActionEvent e) {
            Volver();
           }
        });
        
        llenar();
    }


    private FrmVentas() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody

    }
    private void configurarPorRol(String tipoUsuario) {
        tipoUsuario = tipoUsuario.toLowerCase();

        switch (tipoUsuario) {
            case "usuario normal":
                LblTitulo.setText("Ventas Ferreteria");
                BtnBuscar.setVisible(true);
                BtnLimpiar.setVisible(true);
                BtnGrabar.setVisible(false);
                BtnModificar.setVisible(false);
                BtnEliminar.setVisible(false);
                
                TxtNombreProducto.setEnabled(false);
                TxtIdProducto.setEnabled(true);
                TxtStock.setEnabled(false);
                TxtPrecio.setEnabled(false);
                CmbCiudad.setEnabled(false);
                break;

            case "administrador":
                LblTitulo.setText("Administrador Ferreteria");
                BtnBuscar.setVisible(true);
                BtnLimpiar.setVisible(true);
                BtnGrabar.setVisible(true);
                BtnModificar.setVisible(false);
                BtnEliminar.setVisible(true);
                
                TxtNombreProducto.setEnabled(true);
                TxtIdProducto.setEnabled(true);
                TxtStock.setEnabled(true);
                TxtPrecio.setEnabled(true);
                CmbCiudad.setEnabled(true);
            case "super usuario":
                LblTitulo.setText("Gerente Ferreteria");
                BtnBuscar.setVisible(true);
                BtnLimpiar.setVisible(true);
                BtnGrabar.setVisible(true);
                BtnModificar.setVisible(true);
                BtnEliminar.setVisible(true);
                
                TxtNombreProducto.setEnabled(true);
                TxtIdProducto.setEnabled(true);
                TxtStock.setEnabled(true);
                TxtPrecio.setEnabled(true);
                CmbCiudad.setEnabled(true);
                break;

            default:
                JOptionPane.showMessageDialog(this, "Tipo de usuario no reconocido");
                break;
        }
    }
    
    public void MostrarDatosTabla(){
        DefaultTableModel ObjModel = new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; 
            }
        };
        
        ObjModel.addColumn("Id");
        ObjModel.addColumn("Producto");
        ObjModel.addColumn("Precio");
        ObjModel.addColumn("Stock");
        TblDatos.setModel(ObjModel);
        
        ResultSet resultado = null;
        Connection con = null;
        try {
            resultado = FerreteriaCrud.listatTodos();
            if (resultado != null) {
                con = resultado.getStatement().getConnection();
                
            }
            
            int cantRegistros = 0;
            while (resultado != null && resultado.next()) {
                ObjModel.addRow(new Object[]{
                resultado.getString("idProduct"),
                resultado.getString("productName"),
                resultado.getString("productPrice"),
                resultado.getString("productStock")
                });
                
                cantRegistros ++;
                
            }
     
            LblCantRegistros.setText("Cantidad de registros: "+cantRegistros);
                
           
            
            
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this,"No se pudieron cargar los datos","Alerta", JOptionPane.WARNING_MESSAGE);
        }
                
    }
    
    public void Volver(){
        int Opcion = JOptionPane.showConfirmDialog(this,"Esta seguro de salir?","Salir",0);
        if (Opcion == 0) {
            dispose();
            FrmLogin ObjLogin = new FrmLogin();
            ObjLogin.setVisible(true);
            con.throwcon();
                    
        }else if(Opcion == 0 && tipoUsuario.equals("super usuario")){
            dispose();
            FrmPrincipal Objprincipal = new FrmPrincipal(tipoUsuario);
            Objprincipal.setVisible(true);
            con.throwcon(); 
            
        }else{
            dispose();
            FrmLogin ObjLogin = new FrmLogin();
            ObjLogin.setVisible(true);
            con.throwcon(); 
        }
    }
    
    public void llenar(){//llena el combo box con datos de la bd       
        
        try {
            Connection ActiveCon = con.getConexion();
            Statement DatosCiudad = ActiveCon.createStatement();
            
            ResultSet ResultadoCiudad = DatosCiudad.executeQuery("SELECT * FROM Ciudades");
            
            while(ResultadoCiudad.next()){
                CmbCiudad.addItem(ResultadoCiudad.getString("nombreCiudad"));
            }
            
            Statement DatosTipocliente = ActiveCon.createStatement();
            ResultSet ResultadoTipocliente = DatosTipocliente.executeQuery("SELECT * FROM tipo_cliente");
            while(ResultadoTipocliente.next()){
                CmbTipoCliente.addItem(ResultadoTipocliente.getString("tipo"));
            }
            
        } catch (Exception e) {
            if(con != null){
                    con.throwcon();
                }
        }
      
    }
    
    public void Limpiar(){
        TxtNombreProducto.setText(null);
        TxtStock.setText(null);
        TxtPrecio.setText(null);
        TxtIdProducto.setText(null);
        CmbCiudad.setSelectedIndex(0);
    }
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BtngMedioPago = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        LblTitulo = new javax.swing.JLabel();
        LblNombreProducto = new javax.swing.JLabel();
        TxtNombreProducto = new javax.swing.JTextField();
        LblNombre = new javax.swing.JLabel();
        TxtStock = new javax.swing.JTextField();
        LblApellido = new javax.swing.JLabel();
        TxtPrecio = new javax.swing.JTextField();
        BtnGrabar = new javax.swing.JButton();
        BtnModificar = new javax.swing.JButton();
        BtnEliminar = new javax.swing.JButton();
        BtnLimpiar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        TblDatos = new javax.swing.JTable();
        LblInstrucciones = new javax.swing.JLabel();
        BtnBuscar = new javax.swing.JButton();
        LblCantRegistros = new javax.swing.JLabel();
        LblIdProducto = new javax.swing.JLabel();
        TxtIdProducto = new javax.swing.JTextField();
        BtnRecargarDatos = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        RdoEfectivo2 = new javax.swing.JRadioButton();
        RdoTarjeta2 = new javax.swing.JRadioButton();
        LblTipo2 = new javax.swing.JLabel();
        CmbTipo2 = new javax.swing.JComboBox<>();
        LblBanco2 = new javax.swing.JLabel();
        CmbBanco2 = new javax.swing.JComboBox<>();
        LblTotal2 = new javax.swing.JLabel();
        TxtCantidad = new javax.swing.JTextField();
        LblImporte2 = new javax.swing.JLabel();
        TxtImporte2 = new javax.swing.JTextField();
        LblVuelto2 = new javax.swing.JLabel();
        BtnGenerarVenta = new javax.swing.JButton();
        CmbCiudad = new javax.swing.JComboBox<>();
        LblCiudad = new javax.swing.JLabel();
        LblTotal3 = new javax.swing.JLabel();
        LblTipoCliente = new javax.swing.JLabel();
        CmbTipoCliente = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        LblTitulo.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        LblTitulo.setText("Ventas Ferreteria");
        jPanel1.add(LblTitulo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 207, -1));

        LblNombreProducto.setText("Nombre Poducto");
        jPanel1.add(LblNombreProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, -1, -1));

        TxtNombreProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtNombreProductoActionPerformed(evt);
            }
        });
        TxtNombreProducto.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                TxtNombreProductoKeyTyped(evt);
            }
        });
        jPanel1.add(TxtNombreProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 100, 192, 27));

        LblNombre.setText("Stock");
        jPanel1.add(LblNombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 150, 74, -1));

        TxtStock.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtStockActionPerformed(evt);
            }
        });
        TxtStock.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                TxtStockKeyTyped(evt);
            }
        });
        jPanel1.add(TxtStock, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, 192, -1));

        LblApellido.setText("Precio Unitario");
        jPanel1.add(LblApellido, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 150, 83, -1));

        TxtPrecio.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                TxtPrecioKeyTyped(evt);
            }
        });
        jPanel1.add(TxtPrecio, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 170, 179, -1));

        BtnGrabar.setText("Grabar");
        BtnGrabar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnGrabarActionPerformed(evt);
            }
        });
        jPanel1.add(BtnGrabar, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 505, 84, 53));

        BtnModificar.setText("Modificar");
        BtnModificar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnModificarActionPerformed(evt);
            }
        });
        jPanel1.add(BtnModificar, new org.netbeans.lib.awtextra.AbsoluteConstraints(596, 505, 93, 53));

        BtnEliminar.setText("Eliminar");
        BtnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnEliminarActionPerformed(evt);
            }
        });
        jPanel1.add(BtnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 573, 84, 58));

        BtnLimpiar.setText("Limpiar");
        BtnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnLimpiarActionPerformed(evt);
            }
        });
        jPanel1.add(BtnLimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(596, 573, 93, 58));

        TblDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        TblDatos.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                TblDatosMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(TblDatos);

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 40, 547, -1));

        LblInstrucciones.setText("Presione ESC o aqui para volver");
        LblInstrucciones.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                LblInstruccionesMouseClicked(evt);
            }
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                LblInstruccionesMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                LblInstruccionesMouseExited(evt);
            }
        });
        jPanel1.add(LblInstrucciones, new org.netbeans.lib.awtextra.AbsoluteConstraints(485, 643, -1, -1));

        BtnBuscar.setText("Buscar");
        BtnBuscar.setToolTipText("");
        BtnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBuscarActionPerformed(evt);
            }
        });
        jPanel1.add(BtnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 100, -1, -1));

        LblCantRegistros.setText("Cantidad de Registros: ?");
        jPanel1.add(LblCantRegistros, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 477, 266, -1));

        LblIdProducto.setText("Id Producto");
        jPanel1.add(LblIdProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 80, -1, -1));

        TxtIdProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtIdProductoActionPerformed(evt);
            }
        });
        TxtIdProducto.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                TxtIdProductoKeyTyped(evt);
            }
        });
        jPanel1.add(TxtIdProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 100, 78, 27));

        BtnRecargarDatos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/Assets/refresh-page-option.png"))); // NOI18N
        BtnRecargarDatos.setToolTipText("Refresca los datos de la tabla");
        BtnRecargarDatos.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnRecargarDatosActionPerformed(evt);
            }
        });
        jPanel1.add(BtnRecargarDatos, new org.netbeans.lib.awtextra.AbsoluteConstraints(1012, 477, 35, 36));

        jPanel5.setBorder(javax.swing.BorderFactory.createTitledBorder("Detalla de la Compra"));

        BtngMedioPago.add(RdoEfectivo2);
        RdoEfectivo2.setText("Efectivo");
        RdoEfectivo2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RdoEfectivo2ActionPerformed(evt);
            }
        });

        BtngMedioPago.add(RdoTarjeta2);
        RdoTarjeta2.setText("Tarjeta");
        RdoTarjeta2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                RdoTarjeta2ActionPerformed(evt);
            }
        });

        LblTipo2.setText("Tipo");

        CmbTipo2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Debito", "Credito", " " }));

        LblBanco2.setText("Banco");

        CmbBanco2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Banco Santander", "Banco de chile", "BancoEstado" }));

        LblTotal2.setText("Cantidad");

        TxtCantidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtCantidadActionPerformed(evt);
            }
        });
        TxtCantidad.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                TxtCantidadKeyTyped(evt);
            }
        });

        LblImporte2.setText("Importe");

        TxtImporte2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtImporte2ActionPerformed(evt);
            }
        });
        TxtImporte2.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyTyped(java.awt.event.KeyEvent evt) {
                TxtImporte2KeyTyped(evt);
            }
        });

        LblVuelto2.setText("Vuelto: ¿?");

        BtnGenerarVenta.setText("Generar Venta");
        BtnGenerarVenta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnGenerarVentaActionPerformed(evt);
            }
        });

        CmbCiudad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CmbCiudadActionPerformed(evt);
            }
        });

        LblCiudad.setText("Sucursal");

        LblTotal3.setText("Total: ¿?");

        LblTipoCliente.setText("Tipo de Cliente");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addComponent(LblCiudad, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel5Layout.createSequentialGroup()
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(RdoEfectivo2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(LblTipo2, javax.swing.GroupLayout.PREFERRED_SIZE, 67, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel5Layout.createSequentialGroup()
                                                .addGap(12, 12, 12)
                                                .addComponent(LblBanco2, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addComponent(RdoTarjeta2, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addComponent(CmbTipo2, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(CmbBanco2, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(LblImporte2, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(LblTotal2, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(TxtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(TxtImporte2, javax.swing.GroupLayout.PREFERRED_SIZE, 112, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addComponent(LblTotal3, javax.swing.GroupLayout.PREFERRED_SIZE, 194, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(LblVuelto2, javax.swing.GroupLayout.PREFERRED_SIZE, 182, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addComponent(CmbCiudad, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addComponent(LblTipoCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addGroup(jPanel5Layout.createSequentialGroup()
                                        .addComponent(CmbTipoCliente, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGap(92, 92, 92)))
                                .addComponent(BtnGenerarVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 117, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(34, 34, 34)))
                        .addContainerGap())))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(RdoEfectivo2)
                            .addComponent(RdoTarjeta2)))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(LblTotal2)
                            .addComponent(TxtCantidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(18, 18, 18)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(LblTipo2)
                    .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(LblBanco2, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(LblImporte2)
                        .addComponent(TxtImporte2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(CmbTipo2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(CmbBanco2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(LblTotal3))
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(LblVuelto2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(BtnGenerarVenta, javax.swing.GroupLayout.PREFERRED_SIZE, 53, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(jPanel5Layout.createSequentialGroup()
                        .addGap(24, 24, 24)
                        .addComponent(LblCiudad)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(CmbCiudad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12, 12, 12)
                        .addComponent(LblTipoCliente)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(CmbTipoCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(20, Short.MAX_VALUE))))
        );

        jPanel1.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 220, 490, 290));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1062, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 665, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void TxtNombreProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtNombreProductoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtNombreProductoActionPerformed

    private void TxtNombreProductoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxtNombreProductoKeyTyped
        char c = evt.getKeyChar();//captura la tecla
        if (Character.isLowerCase(c)){//si es minuscula
            String cad = (""+c).toUpperCase();//se convierte a mayuscula
            c = cad.charAt(0);//se toma el caracter ya convertido
            evt.setKeyChar(c);//se reemplaza por la version en mayuscula

        }         
    }//GEN-LAST:event_TxtNombreProductoKeyTyped

    private void TxtStockActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtStockActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtStockActionPerformed

    private void TxtStockKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxtStockKeyTyped
        char c = evt.getKeyChar();
        if (!Character.isDigit(c)) {
            evt.consume(); 
        }       
    }//GEN-LAST:event_TxtStockKeyTyped

    private void TxtPrecioKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxtPrecioKeyTyped
        char c = evt.getKeyChar();
        if (!Character.isDigit(c)) {
            evt.consume(); 
        }
    }//GEN-LAST:event_TxtPrecioKeyTyped

    private void BtnModificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnModificarActionPerformed
        String IdProductoTxt = TxtIdProducto.getText();
        if (IdProductoTxt.isEmpty()) {
            JOptionPane.showMessageDialog(this,"Por favor ingresa un id","Alert",JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        String nombreProducto = TxtNombreProducto.getText();
        String stockTxt = TxtStock.getText();
        String precioTxt = TxtPrecio.getText();
        
        int precio = Integer.parseInt(precioTxt);
        int stock = Integer.parseInt(stockTxt);
        int IdProducto = Integer.parseInt(IdProductoTxt);
        FerreteriaCrud.modificar(IdProducto,nombreProducto,precio, stock);
        MostrarDatosTabla();
        
    }//GEN-LAST:event_BtnModificarActionPerformed

    private void LblInstruccionesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblInstruccionesMouseClicked
        Volver();
    }//GEN-LAST:event_LblInstruccionesMouseClicked

    private void LblInstruccionesMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblInstruccionesMouseEntered
        LblInstrucciones.setForeground(Color.red);
    }//GEN-LAST:event_LblInstruccionesMouseEntered

    private void LblInstruccionesMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_LblInstruccionesMouseExited
        LblInstrucciones.setForeground(Color.black);
    }//GEN-LAST:event_LblInstruccionesMouseExited

    private void BtnGrabarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnGrabarActionPerformed
        String nombreProducto = TxtNombreProducto.getText();
        String precioTxt = TxtPrecio.getText().trim();
        String stockTxt = TxtStock.getText().trim();
        
        if(nombreProducto.isEmpty() || precioTxt.isEmpty() || stockTxt.isEmpty()){
            JOptionPane.showMessageDialog(null,"Faltan campos por completar","Advertencia", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        int precio = Integer.parseInt(precioTxt);
        int stock = Integer.parseInt(stockTxt);
        FerreteriaCrud.Grabar(nombreProducto, precio, stock);
        
    }//GEN-LAST:event_BtnGrabarActionPerformed

    private void BtnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBuscarActionPerformed
        String idProducto = TxtIdProducto.getText().trim();
        if(idProducto.isEmpty()){
           JOptionPane.showMessageDialog(null,"Ingresa un id para buscar el producto","Advertencia", JOptionPane.WARNING_MESSAGE); 
           return;
        }
        int id = Integer.parseInt(idProducto);
        try {
            ResultSet resultado = FerreteriaCrud.Buscar(id);
            if(resultado != null && resultado.next()){
                TxtNombreProducto.setText(resultado.getString("productName"));
                TxtPrecio.setText(resultado.getString("productPrice"));
                TxtStock.setText(resultado.getString("productStock"));
                
            }else{
               JOptionPane.showMessageDialog(null,"Producto no encontrado","Advertencia", JOptionPane.WARNING_MESSAGE);
             
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,"Faltan campos por completar","Advertencia", JOptionPane.WARNING_MESSAGE);
        }
        
        MostrarDatosTabla();
    }//GEN-LAST:event_BtnBuscarActionPerformed

    private void BtnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnEliminarActionPerformed
       String IdProducto = TxtIdProducto.getText();
       if(IdProducto.isEmpty()){
           JOptionPane.showMessageDialog(null,"Ingresa un rut para eliminar","Advertencia", JOptionPane.WARNING_MESSAGE);
           return;
       }
       
       int Confirm = JOptionPane.showConfirmDialog(this, "Estas seguro de eliminar a este alumno?","Confirmacion",JOptionPane.YES_NO_OPTION);
       
       if(Confirm == JOptionPane.YES_OPTION){
           FerreteriaCrud.eliminar(IdProducto);
       
       }
    }//GEN-LAST:event_BtnEliminarActionPerformed

    private void BtnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnLimpiarActionPerformed
        Limpiar();
    }//GEN-LAST:event_BtnLimpiarActionPerformed

    private void TblDatosMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TblDatosMouseClicked
        int filaSeleccionada = TblDatos.rowAtPoint(evt.getPoint());
        
        TxtIdProducto.setText(TblDatos.getValueAt(filaSeleccionada, 0).toString());
        TxtNombreProducto.setText(TblDatos.getValueAt(filaSeleccionada, 1).toString());
        TxtPrecio.setText(TblDatos.getValueAt(filaSeleccionada, 2).toString()); 
        TxtStock.setText(TblDatos.getValueAt(filaSeleccionada, 3).toString());
    }//GEN-LAST:event_TblDatosMouseClicked

    private void TxtIdProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtIdProductoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtIdProductoActionPerformed

    private void TxtIdProductoKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxtIdProductoKeyTyped
        char c = evt.getKeyChar();
        if (!Character.isDigit(c)) {
            evt.consume(); 
        }       
    }//GEN-LAST:event_TxtIdProductoKeyTyped

    private void BtnRecargarDatosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnRecargarDatosActionPerformed
        MostrarDatosTabla();
    }//GEN-LAST:event_BtnRecargarDatosActionPerformed

    private void CmbCiudadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CmbCiudadActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CmbCiudadActionPerformed

    private void BtnGenerarVentaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnGenerarVentaActionPerformed
        
        Operacion ObjOperacion = new Operacion();
        String TipoCliente = (String) CmbTipoCliente.getSelectedItem();
        if (RdoEfectivo2.isSelected()|| RdoTarjeta2.isSelected()) {
            String Precio = TxtPrecio.getText();
            String Importe = TxtImporte2.getText();
            String Cantidad = TxtCantidad.getText();
            
            if(Precio.isEmpty() || Cantidad.isEmpty()){
                JOptionPane.showMessageDialog(null,"Faltan campos por completar","Advertencia", JOptionPane.WARNING_MESSAGE);
                return;
            }

            if(Importe.isEmpty()&&RdoTarjeta2.isSelected()){
                double Total = ObjOperacion.CalcularTotal(TipoCliente, Integer.parseInt(Precio),Integer.parseInt(Cantidad));
                String VueltoFinal = "0";
                String TotalFinal = String.valueOf(Total);
                LblVuelto2.setText("Vuelto: "+VueltoFinal);
                LblTotal3.setText("Total: "+TotalFinal);
                int idProducto = Integer.parseInt(TxtIdProducto.getText());
                int stockActual = Integer.parseInt(TxtStock.getText());
                int cantidad = Integer.parseInt(TxtCantidad.getText());
                FerreteriaCrud.ActualizarStock(idProducto, cantidad, stockActual);
                MostrarDatosTabla();
                
            }else{  
                if (Importe.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Debe ingresar el monto pagado.","Advertencia", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                

                double Total = ObjOperacion.CalcularTotal(TipoCliente,Integer.parseInt(Precio),Integer.parseInt(Cantidad));
                double Vuelto = ObjOperacion.CalcularVuelto(Integer.parseInt(Importe), Total);
                String TotalFinal = String.valueOf(Total);
                LblTotal3.setText("Total: "+TotalFinal);
                
                if(Vuelto < 0){
                    JOptionPane.showMessageDialog(null, "Monto pagado insuficiente","Advertencia",JOptionPane.WARNING_MESSAGE);
                    return;
                }
                String VueltoFinal = String.valueOf(Vuelto);
                LblVuelto2.setText("Vuelto: "+VueltoFinal);
                int idProducto = Integer.parseInt(TxtIdProducto.getText());
                int stockActual = Integer.parseInt(TxtStock.getText());
                int cantidad = Integer.parseInt(TxtCantidad.getText());
                FerreteriaCrud.ActualizarStock(idProducto, cantidad, stockActual);
                MostrarDatosTabla();
                

            }
            
        } else {
            JOptionPane.showMessageDialog(null, "Debe seleccionar un método de pago.","Advertencia",JOptionPane.WARNING_MESSAGE);
        }
    }//GEN-LAST:event_BtnGenerarVentaActionPerformed

    private void TxtImporte2KeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxtImporte2KeyTyped
        char c = evt.getKeyChar();
        if (!Character.isDigit(c)) {
            evt.consume();
        }
    }//GEN-LAST:event_TxtImporte2KeyTyped

    private void TxtImporte2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtImporte2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtImporte2ActionPerformed

    private void TxtCantidadKeyTyped(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_TxtCantidadKeyTyped
        char c = evt.getKeyChar();
        if (!Character.isDigit(c)) {
            evt.consume();
        }
        
        
    }//GEN-LAST:event_TxtCantidadKeyTyped

    private void TxtCantidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtCantidadActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtCantidadActionPerformed

    private void RdoTarjeta2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RdoTarjeta2ActionPerformed
        CmbBanco2.setEnabled(true);
        CmbTipo2.setEnabled(true);

        TxtImporte2.setEnabled(false);
    }//GEN-LAST:event_RdoTarjeta2ActionPerformed

    private void RdoEfectivo2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_RdoEfectivo2ActionPerformed
        CmbBanco2.setEnabled(false);
        CmbTipo2.setEnabled(false);

        TxtImporte2.setEnabled(true);
    }//GEN-LAST:event_RdoEfectivo2ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(FrmVentas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(FrmVentas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(FrmVentas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmVentas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new FrmVentas().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnBuscar;
    private javax.swing.JButton BtnEliminar;
    private javax.swing.JButton BtnGenerarVenta;
    private javax.swing.JButton BtnGrabar;
    private javax.swing.JButton BtnLimpiar;
    private javax.swing.JButton BtnModificar;
    private javax.swing.JButton BtnRecargarDatos;
    private javax.swing.ButtonGroup BtngMedioPago;
    private javax.swing.JComboBox<String> CmbBanco2;
    private javax.swing.JComboBox<String> CmbCiudad;
    private javax.swing.JComboBox<String> CmbTipo2;
    private javax.swing.JComboBox<String> CmbTipoCliente;
    private javax.swing.JLabel LblApellido;
    private javax.swing.JLabel LblBanco2;
    private javax.swing.JLabel LblCantRegistros;
    private javax.swing.JLabel LblCiudad;
    private javax.swing.JLabel LblIdProducto;
    private javax.swing.JLabel LblImporte2;
    private javax.swing.JLabel LblInstrucciones;
    private javax.swing.JLabel LblNombre;
    private javax.swing.JLabel LblNombreProducto;
    private javax.swing.JLabel LblTipo2;
    private javax.swing.JLabel LblTipoCliente;
    private javax.swing.JLabel LblTitulo;
    private javax.swing.JLabel LblTotal2;
    private javax.swing.JLabel LblTotal3;
    private javax.swing.JLabel LblVuelto2;
    private javax.swing.JRadioButton RdoEfectivo2;
    private javax.swing.JRadioButton RdoTarjeta2;
    private javax.swing.JTable TblDatos;
    private javax.swing.JTextField TxtCantidad;
    private javax.swing.JTextField TxtIdProducto;
    private javax.swing.JTextField TxtImporte2;
    private javax.swing.JTextField TxtNombreProducto;
    private javax.swing.JTextField TxtPrecio;
    private javax.swing.JTextField TxtStock;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
