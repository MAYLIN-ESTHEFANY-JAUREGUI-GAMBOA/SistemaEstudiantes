package vallegrande.edu.pe.crudestudiante.view;


import vallegrande.edu.pe.crudestudiante.controller.EstudianteController;
import vallegrande.edu.pe.crudestudiante.model.Estudiante;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;


import java.awt.*;


public class EstudianteView extends JFrame {
    private JTextField txtNombre, txtEdad, txtCarrera, txtCorreo, txtTelefono, txtDireccion;
    private JTable table;
    private DefaultTableModel model;


    EstudianteController controller = new EstudianteController();


    public EstudianteView() {
        setTitle("📚 Sistema de Registro de Estudiantes");
        setSize(800,600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(245, 245, 245));

        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout(10, 10));
        panel.setBackground(new Color(245, 245, 245));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        // Título de bienvenida
        JLabel lblTitulo = new JLabel("REGISTRO DE ESTUDIANTES", SwingConstants.CENTER);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitulo.setForeground(new Color(44, 62, 80));
        lblTitulo.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        JPanel formulario = new JPanel();
        formulario.setBackground(Color.WHITE);
        formulario.setLayout(new GridLayout(7, 2, 10, 10));
        formulario.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        // Personalizar etiquetas
        Font labelFont = new Font("Arial", Font.BOLD, 12);
        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setFont(labelFont);
        lblNombre.setForeground(new Color(52, 73, 94));
        formulario.add(lblNombre);
        txtNombre = new JTextField(15);
        txtNombre.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 1));
        formulario.add(txtNombre);

        JLabel lblEdad = new JLabel("Edad:");
        lblEdad.setFont(labelFont);
        lblEdad.setForeground(new Color(52, 73, 94));
        formulario.add(lblEdad);
        txtEdad = new JTextField(15);
        txtEdad.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 1));
        formulario.add(txtEdad);

        JLabel lblCarrera = new JLabel("Carrera:");
        lblCarrera.setFont(labelFont);
        lblCarrera.setForeground(new Color(52, 73, 94));
        formulario.add(lblCarrera);
        txtCarrera = new JTextField(15);
        txtCarrera.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 1));
        formulario.add(txtCarrera);

        JLabel lblCorreo = new JLabel("Correo:");
        lblCorreo.setFont(labelFont);
        lblCorreo.setForeground(new Color(52, 73, 94));
        formulario.add(lblCorreo);
        txtCorreo = new JTextField(15);
        txtCorreo.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 1));
        formulario.add(txtCorreo);

        JLabel lblTelefono = new JLabel("Teléfono:");
        lblTelefono.setFont(labelFont);
        lblTelefono.setForeground(new Color(52, 73, 94));
        formulario.add(lblTelefono);
        txtTelefono = new JTextField(15);
        txtTelefono.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 1));
        formulario.add(txtTelefono);

        JLabel lblDireccion = new JLabel("Dirección:");
        lblDireccion.setFont(labelFont);
        lblDireccion.setForeground(new Color(52, 73, 94));
        formulario.add(lblDireccion);
        txtDireccion = new JTextField(15);
        txtDireccion.setBorder(BorderFactory.createLineBorder(new Color(189, 195, 199), 1));
        formulario.add(txtDireccion);

        JButton btnIngresar = new JButton("Agregar Estudiante");
        btnIngresar.setBackground(new Color(52, 152, 219));
        btnIngresar.setForeground(Color.WHITE);
        btnIngresar.setFont(new Font("Arial", Font.BOLD, 12));
        btnIngresar.setBorder(BorderFactory.createLineBorder(new Color(41, 128, 185), 1));
        btnIngresar.setFocusPainted(false);
        btnIngresar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        formulario.add(btnIngresar);
        formulario.add(new JLabel("")); // Empty cell for spacing

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(245, 245, 245));
        topPanel.add(lblTitulo, BorderLayout.NORTH);
        topPanel.add(formulario, BorderLayout.CENTER);
        
        panel.add(topPanel, BorderLayout.NORTH);

        model = new DefaultTableModel();
        model.addColumn("Nombre");
        model.addColumn("Edad");
        model.addColumn("Carrera");
        model.addColumn("Correo");
        model.addColumn("Teléfono");
        model.addColumn("Dirección");

        table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 11));
        table.getTableHeader().setFont(new Font("Arial", Font.BOLD, 12));
        table.getTableHeader().setBackground(new Color(44, 62, 80));
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setBorder(BorderFactory.createLineBorder(new Color(44, 62, 80), 1));
        table.setRowHeight(25);
        table.setShowHorizontalLines(true);
        table.setShowVerticalLines(true);
        table.setGridColor(new Color(189, 195, 199));
        
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(189, 195, 199), 1),
            BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
        scrollPane.setBackground(Color.WHITE);
        
        panel.add(scrollPane, BorderLayout.CENTER);
        btnIngresar.addActionListener(e -> agregarEstudiante());
        add(panel);
    }


    private void agregarEstudiante(){
        String nombre = txtNombre.getText();
        String edadStr = txtEdad.getText();
        String carrera = txtCarrera.getText();
        String correo = txtCorreo.getText();
        String telefono = txtTelefono.getText();
        String direccion = txtDireccion.getText();
        
        if (nombre.isEmpty() || edadStr.isEmpty() || carrera.isEmpty() || correo.isEmpty() || telefono.isEmpty() || direccion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor complete todos los campos", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        try {
            int edad = Integer.parseInt(edadStr);
            if (edad <= 0) {
                JOptionPane.showMessageDialog(this, "La edad debe ser un número positivo", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            
            controller.agregarEstudiante(nombre, edad, carrera, correo, telefono, direccion);
            model.setRowCount(0);

            for(Estudiante es: controller.listar()) {
                model.addRow(new Object[]{
                        es.getNombre(),
                        es.getEdad(),
                        es.getCarrera(),
                        es.getCorreo(),
                        es.getTelefono(),
                        es.getDireccion()
                });
            }
            txtNombre.setText("");
            txtEdad.setText("");
            txtCarrera.setText("");
            txtCorreo.setText("");
            txtTelefono.setText("");
            txtDireccion.setText("");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Por favor ingrese un número válido para la edad", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    public static void main ( String [] args ){
        new EstudianteView().setVisible(true);
    }
}
