package vista;

import javax.swing.*;
import modelo.Usuario;
import dao.UsuarioDAO;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Interfaz gráfica para actualizar los datos básicos de un usuario.
 * Hereda de JFrame y recibe un objeto Usuario para cargar los valores iniciales.
 */
public class ActualizarUsuarioView extends JFrame {

    private JLabel lblNombre;
    private JTextField txtNombre;
    private JLabel lblTelefono;
    private JTextField txtTelefono;
    private JLabel lblCiudadResidencia;
    private JTextField txtCiudadResidencia;
    private JButton btnGuardarCambios;
    private JButton btnCancelar;
    private Usuario usuario;

    /**
     * Constructor que configura la ventana y precarga los datos del usuario.
     *
     * @param usuario Usuario cuyos datos se van a actualizar
     */
    public ActualizarUsuarioView(Usuario usuario) {
        this.usuario = usuario;

        setTitle("Actualizar Usuario - Parqueadero Fernandino");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(450, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panelPrincipal = new JPanel();
        panelPrincipal.setLayout(new GridLayout(4, 2, 10, 10));
        panelPrincipal.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        lblNombre = new JLabel("Nombre:");
        txtNombre = new JTextField(usuario.getNombre());

        lblTelefono = new JLabel("Teléfono:");
        txtTelefono = new JTextField(usuario.getTelefono());

        lblCiudadResidencia = new JLabel("Ciudad de residencia:");
        txtCiudadResidencia = new JTextField(usuario.getCiudad_residencia());

        btnGuardarCambios = new JButton("Guardar Cambios");
        btnCancelar = new JButton("Cancelar");

        panelPrincipal.add(lblNombre);
        panelPrincipal.add(txtNombre);
        panelPrincipal.add(lblTelefono);
        panelPrincipal.add(txtTelefono);
        panelPrincipal.add(lblCiudadResidencia);
        panelPrincipal.add(txtCiudadResidencia);
        panelPrincipal.add(btnGuardarCambios);
        panelPrincipal.add(btnCancelar);

        add(panelPrincipal);

        btnGuardarCambios.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                guardarCambios();
            }
        });

        btnCancelar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cancelar();
            }
        });

        setVisible(true);
    }

    public JTextField getTxtNombre() {
        return txtNombre;
    }

    public JTextField getTxtTelefono() {
        return txtTelefono;
    }

    public JTextField getTxtCiudadResidencia() {
        return txtCiudadResidencia;
    }

    public JButton getBtnGuardarCambios() {
        return btnGuardarCambios;
    }

    public JButton getBtnCancelar() {
        return btnCancelar;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    private void guardarCambios() {
        try {
            String nombre = txtNombre.getText().trim();
            String telefono = txtTelefono.getText().trim();
            String ciudadResidencia = txtCiudadResidencia.getText().trim();

            usuario.setNombre(nombre);
            usuario.setTelefono(telefono);
            usuario.setCiudad_residencia(ciudadResidencia);

            boolean actualizado = UsuarioDAO.actualizarUsuario(usuario);

            if (actualizado) {
                JOptionPane.showMessageDialog(this,
                        "Datos actualizados correctamente",
                        "Actualización exitosa",
                        JOptionPane.INFORMATION_MESSAGE);
                new MenuView(usuario);
                dispose();
            } else {
                JOptionPane.showMessageDialog(this,
                        "No se pudo actualizar los datos. Intente nuevamente.",
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Error al guardar los cambios: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
            System.err.println("Error al actualizar usuario: " + e.getMessage());
        }
    }

    private void cancelar() {
        new MenuView(usuario);
        dispose();
    }
}
