package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import dao.UsuarioDAO;
import modelo.Usuario;

/**
 * Interfaz gráfica de registro de usuario utilizando Java Swing.
 * Hereda de JFrame para crear la ventana principal.
 * Contiene campos para registrar un nuevo usuario.
 */
public class RegistroView extends JFrame {

    // Componentes de la interfaz
    private JLabel lblNombre;
    private JTextField txtNombre;
    private JLabel lblApellidos;
    private JTextField txtApellidos;
    private JLabel lblTelefono;
    private JTextField txtTelefono;
    private JLabel lblCorreo;
    private JTextField txtCorreo;
    private JLabel lblFechaNacimiento;
    private JTextField txtFechaNacimiento;
    private JLabel lblCiudadResidencia;
    private JTextField txtCiudadResidencia;
    private JLabel lblCedula;
    private JTextField txtCedula;
    private JLabel lblContrasena;
    private JPasswordField txtContrasena;
    private JButton btnGuardar;
    private JButton btnVolver;

    /**
     * Constructor que configura la ventana y los componentes.
     */
    public RegistroView() {
        // Configuración de la ventana
        setTitle("Registro - Parqueadero Fernandino");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(500, 450);
        setLocationRelativeTo(null); // Centrar en pantalla
        setResizable(false);

        // Panel principal con GridLayout (9 filas x 2 columnas)
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new GridLayout(9, 2, 10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Crear componentes
        lblNombre = new JLabel("Nombre:");
        txtNombre = new JTextField();

        lblApellidos = new JLabel("Apellidos:");
        txtApellidos = new JTextField();

        lblTelefono = new JLabel("Teléfono:");
        txtTelefono = new JTextField();

        lblCorreo = new JLabel("Correo:");
        txtCorreo = new JTextField();

        lblFechaNacimiento = new JLabel("Fecha de Nacimiento (YYYY-MM-DD):");
        txtFechaNacimiento = new JTextField();

        lblCiudadResidencia = new JLabel("Ciudad de Residencia:");
        txtCiudadResidencia = new JTextField();

        lblCedula = new JLabel("Cédula:");
        txtCedula = new JTextField();

        lblContrasena = new JLabel("Contraseña:");
        txtContrasena = new JPasswordField();

        btnGuardar = new JButton("Guardar");
        btnVolver = new JButton("Volver");

        // Añadir componentes al panel en orden
        panelPrincipal.add(lblNombre);
        panelPrincipal.add(txtNombre);
        panelPrincipal.add(lblApellidos);
        panelPrincipal.add(txtApellidos);
        panelPrincipal.add(lblTelefono);
        panelPrincipal.add(txtTelefono);
        panelPrincipal.add(lblCorreo);
        panelPrincipal.add(txtCorreo);
        panelPrincipal.add(lblFechaNacimiento);
        panelPrincipal.add(txtFechaNacimiento);
        panelPrincipal.add(lblCiudadResidencia);
        panelPrincipal.add(txtCiudadResidencia);
        panelPrincipal.add(lblCedula);
        panelPrincipal.add(txtCedula);
        panelPrincipal.add(lblContrasena);
        panelPrincipal.add(txtContrasena);
        panelPrincipal.add(btnGuardar);
        panelPrincipal.add(btnVolver);

        // Añadir el panel a la ventana
        add(panelPrincipal);

        // Configurar ActionListener para el botón Volver
        btnVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Abrir ventana de login
                new LoginView();
                // Cerrar ventana de registro
                dispose();
            }
        });

        // Configurar ActionListener para el botón Guardar
        btnGuardar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarUsuario();
            }
        });

        setVisible(true);
    }

    // Getters para acceder a los componentes desde otras clases

    public JTextField getTxtNombre() {
        return txtNombre;
    }

    public JTextField getTxtApellidos() {
        return txtApellidos;
    }

    public JTextField getTxtTelefono() {
        return txtTelefono;
    }

    public JTextField getTxtCorreo() {
        return txtCorreo;
    }

    public JTextField getTxtFechaNacimiento() {
        return txtFechaNacimiento;
    }

    public JTextField getTxtCiudadResidencia() {
        return txtCiudadResidencia;
    }

    public JTextField getTxtCedula() {
        return txtCedula;
    }

    public JPasswordField getTxtContrasena() {
        return txtContrasena;
    }

    public JButton getBtnGuardar() {
        return btnGuardar;
    }

    public JButton getBtnVolver() {
        return btnVolver;
    }

    /**
     * Método para guardar un nuevo usuario en la base de datos.
     * Obtiene los datos del formulario, crea un Usuario, y lo registra.
     */
    private void guardarUsuario() {
        try {
            // Obtener datos de los campos del formulario
            String nombre = txtNombre.getText().trim();
            String apellidos = txtApellidos.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String correo = txtCorreo.getText().trim();
            String fechaNacimientoStr = txtFechaNacimiento.getText().trim();
            String ciudadResidencia = txtCiudadResidencia.getText().trim();
            String cedula = txtCedula.getText().trim();
            String contrasena = new String(txtContrasena.getPassword()).trim();

            // Validar que no haya campos vacíos
            if (nombre.isEmpty() || apellidos.isEmpty() || telefono.isEmpty() ||
                correo.isEmpty() || fechaNacimientoStr.isEmpty() || 
                ciudadResidencia.isEmpty() || cedula.isEmpty() || contrasena.isEmpty()) {
                JOptionPane.showMessageDialog(this, 
                    "Por favor, complete todos los campos", 
                    "Campos vacíos", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Convertir fecha de nacimiento
            LocalDate fechaNacimiento = LocalDate.parse(fechaNacimientoStr);

            // Crear objeto Usuario
            Usuario usuario = new Usuario();
            usuario.setNombre(nombre);
            usuario.setApellidos(apellidos);
            usuario.setTelefono(telefono);
            usuario.setCorreo(correo);
            usuario.setFecha_nacimiento(fechaNacimiento);
            usuario.setCiudad_residencia(ciudadResidencia);
            usuario.setCedula(cedula);
            usuario.setContrasena(contrasena);
            usuario.setEstado("activo");

            // Registrar usuario en la base de datos
            boolean registroExitoso = UsuarioDAO.registrarUsuario(usuario);

            if (registroExitoso) {
                // Mostrar mensaje de éxito
                JOptionPane.showMessageDialog(this, 
                    "Usuario registrado exitosamente", 
                    "Éxito", 
                    JOptionPane.INFORMATION_MESSAGE);

                // Abrir ventana de login
                new LoginView();
                // Cerrar ventana de registro
                dispose();
            } else {
                // Mostrar mensaje de error
                JOptionPane.showMessageDialog(this, 
                    "Error al registrar el usuario. Intente nuevamente.", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            // Mostrar mensaje de error si hay excepciones
            JOptionPane.showMessageDialog(this, 
                "Error: " + e.getMessage() + "\nVerifique que la fecha sea en formato YYYY-MM-DD", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            System.err.println("Error al guardar usuario: " + e.getMessage());
        }
    }

}
