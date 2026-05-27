package vista;

import javax.swing.*;
import modelo.Usuario;
import dao.UsuarioDAO;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Interfaz gráfica del menú principal después de iniciar sesión.
 * Hereda de JFrame para crear la ventana principal.
 * Muestra opciones para gestionar la cuenta del usuario.
 */
public class MenuView extends JFrame {

    // Componentes de la interfaz
    private JLabel lblBienvenida;
    private JButton btnActualizarDatos;
    private JButton btnEliminarCuenta;
    private JButton btnCerrarSesion;
    private Usuario usuarioActual;

    /**
     * Constructor que configura la ventana y recibe un objeto Usuario.
     *
     * @param usuario Objeto Usuario que contiene los datos del usuario autenticado
     */
    public MenuView(Usuario usuario) {
        this.usuarioActual = usuario;

        // Configuración de la ventana
        setTitle("Menú Principal - Parqueadero Fernandino");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 250);
        setLocationRelativeTo(null); // Centrar en pantalla
        setResizable(false);

        // Panel principal con GridLayout
        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new GridLayout(4, 1, 10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        // Crear componentes
        lblBienvenida = new JLabel("Bienvenido " + usuario.getNombre(), SwingConstants.CENTER);
        lblBienvenida.setFont(new Font("Arial", Font.BOLD, 16));

        btnActualizarDatos = new JButton("Actualizar Datos");
        btnEliminarCuenta = new JButton("Eliminar Cuenta");
        btnCerrarSesion = new JButton("Cerrar Sesión");

        // Añadir componentes al panel
        panelPrincipal.add(lblBienvenida);
        panelPrincipal.add(btnActualizarDatos);
        panelPrincipal.add(btnEliminarCuenta);
        panelPrincipal.add(btnCerrarSesion);

        // Añadir el panel a la ventana
        add(panelPrincipal);

        // Configurar acciones de botones
        btnActualizarDatos.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                abrirActualizarUsuario();
            }
        });

        btnEliminarCuenta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarCuenta();
            }
        });

        btnCerrarSesion.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cerrarSesion();
            }
        });

        setVisible(true);
    }

    // Getters para acceder a los componentes desde otras clases

    public JButton getBtnActualizarDatos() {
        return btnActualizarDatos;
    }

    public JButton getBtnEliminarCuenta() {
        return btnEliminarCuenta;
    }

    public JButton getBtnCerrarSesion() {
        return btnCerrarSesion;
    }

    public Usuario getUsuarioActual() {
        return usuarioActual;
    }

    private void abrirActualizarUsuario() {
        new ActualizarUsuarioView(usuarioActual);
        dispose();
    }

    private void eliminarCuenta() {
        int opcion = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de eliminar su cuenta?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION);

        if (opcion == JOptionPane.YES_OPTION) {
            boolean eliminado = UsuarioDAO.eliminarUsuario(usuarioActual.getId_usuario());
            if (eliminado) {
                JOptionPane.showMessageDialog(
                        this,
                        "Cuenta eliminada correctamente",
                        "Eliminación exitosa",
                        JOptionPane.INFORMATION_MESSAGE);
                new LoginView();
                dispose();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "No se pudo eliminar la cuenta. Intente nuevamente.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    private void cerrarSesion() {
        new LoginView();
        dispose();
    }

}
