package vista;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import dao.UsuarioDAO;
import modelo.Usuario;

/**
 * Interfaz gráfica de login utilizando Java Swing.
 * Hereda de JFrame para crear la ventana principal.
 * Contiene campos para correo, contraseña y botones de acción.
 */
public class LoginView extends JFrame {

    // Componentes de la interfaz
    private JLabel lblCorreo;
    private JTextField txtCorreo;
    private JLabel lblContrasena;
    private JPasswordField txtContrasena;
    private JButton btnIniciarSesion;
    private JButton btnRegistrarse;

    /**
     * Constructor que configura la ventana y los componentes.
     */
    public LoginView() {
        // Configuración de la ventana
        setTitle("Login - Parqueadero Fernandino");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
        setLocationRelativeTo(null); // Centrar en pantalla
        setResizable(false);

        // Panel principal con GridLayout
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new GridLayout(4, 1, 10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Crear componentes
        lblCorreo = new JLabel("Correo:");
        txtCorreo = new JTextField();

        lblContrasena = new JLabel("Contraseña:");
        txtContrasena = new JPasswordField();

        btnIniciarSesion = new JButton("Iniciar Sesión");
        btnRegistrarse = new JButton("Registrarse");

        // Añadir componentes al panel
        panelPrincipal.add(lblCorreo);
        panelPrincipal.add(txtCorreo);
        panelPrincipal.add(lblContrasena);
        panelPrincipal.add(txtContrasena);
        panelPrincipal.add(btnIniciarSesion);
        panelPrincipal.add(btnRegistrarse);

        // Añadir el panel a la ventana
        add(panelPrincipal);

        // Configurar ActionListener para el botón Iniciar Sesión
        btnIniciarSesion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarSesion();
            }
        });

        // Configurar ActionListener para el botón Registrarse
        btnRegistrarse.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Abrir ventana de registro
                new RegistroView();
                // Cerrar ventana de login
                dispose();
            }
        });

        setVisible(true);
    }

    // Getters para acceder a los componentes desde otras clases

    public JTextField getTxtCorreo() {
        return txtCorreo;
    }

    public JPasswordField getTxtContrasena() {
        return txtContrasena;
    }

    public JButton getBtnIniciarSesion() {
        return btnIniciarSesion;
    }

    public JButton getBtnRegistrarse() {
        return btnRegistrarse;
    }

    /**
     * Método para validar las credenciales y realizar el inicio de sesión.
     * Obtiene el correo y contraseña del formulario, consulta la base de datos
     * y abre el menú principal si las credenciales son correctas.
     */
    private void iniciarSesion() {
        try {
            // Obtener correo y contraseña del formulario
            String correo = txtCorreo.getText().trim();
            String contrasena = new String(txtContrasena.getPassword()).trim();

            // Validar que los campos no estén vacíos
            if (correo.isEmpty() || contrasena.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "Por favor, complete los campos de correo y contraseña",
                    "Campos vacíos",
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Ejecutar el método de inicio de sesión
            Usuario usuario = UsuarioDAO.iniciarSesion(correo, contrasena);

            if (usuario != null) {
                // Inicio de sesión exitoso
                JOptionPane.showMessageDialog(this,
                    "Bienvenido " + usuario.getNombre(),
                    "Inicio de sesión exitoso",
                    JOptionPane.INFORMATION_MESSAGE);

                // Abrir MenuView con el usuario
                new MenuView(usuario);

                // Cerrar ventana de login
                dispose();
            } else {
                // Credenciales inválidas
                JOptionPane.showMessageDialog(this,
                    "Correo o contraseña incorrectos",
                    "Error de autenticación",
                    JOptionPane.ERROR_MESSAGE);

                // Limpiar los campos de contraseña
                txtContrasena.setText("");
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                "Error al iniciar sesión: " + e.getMessage(),
                "Error",
                JOptionPane.ERROR_MESSAGE);
            System.err.println("Error al iniciar sesión: " + e.getMessage());
        }
    }

}
