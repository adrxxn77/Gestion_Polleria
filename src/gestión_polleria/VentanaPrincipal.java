package gestión_polleria;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextField;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JPasswordField;
import javax.swing.SpinnerNumberModel;
import javax.swing.BoxLayout;
import javax.swing.Box;
import javax.swing.BorderFactory;
import javax.swing.SwingUtilities;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;
import javax.swing.border.TitledBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;

public class VentanaPrincipal extends JFrame {

    private static final Color VERDE      = new Color(0, 200, 80);
    private static final Color GRIS_FONDO = new Color(225, 225, 225);
    private static final Color GRIS_BTN   = new Color(190, 190, 190);
    private static final Color AMARILLO   = new Color(255, 193, 7);
    private static final Color AZUL       = new Color(30, 120, 200);
    private static final Color ROJO       = new Color(200, 50, 50);

    private JPanel cardContainer;
    private CardLayout cardLayout;

    // Cliente
    private JTextField txtNombre;
    private JTextArea areaResumen;
    private JLabel lblTotal;
    private JLabel lblClienteMenu;

    // Cajero
    private JTextArea areaCajero;
    private JLabel lblTotalCajero;

    // Admin
    private JTextArea areaReporteAdmin;
    private JTextField txtNombreProducto;
    private JTextField txtPrecioProducto;
    private JTextField txtNombreEmpleado;
    private JTextField txtCargoEmpleado;
    private JTable tablaProductos;
    private JTable tablaEmpleados;
    private DefaultTableModel modeloProductos;
    private DefaultTableModel modeloEmpleados;

    // Datos compartidos
    private ArrayList<String> listaNombres  = new ArrayList<String>();
    private ArrayList<Double> listaPrecios  = new ArrayList<Double>();
    private ArrayList<String> listaEmpleados = new ArrayList<String>();
    private ArrayList<String> listaCargos   = new ArrayList<String>();
    private JSpinner[] spinners;

    // Historial de ventas
    private ArrayList<String> historialVentas = new ArrayList<String>();
    private double totalVentasDia = 0.0;

    // Contrasenas
    private static final String PASS_CAJERO = "cajero123";
    private static final String PASS_ADMIN  = "admin123";

    public VentanaPrincipal() {
        super("Polleria El Dorado");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);

        // Productos iniciales
        listaNombres.add("1/8 Pollo a la Brasa");
        listaNombres.add("1/4 Pollo a la Brasa");
        listaNombres.add("1/2 Pollo a la Brasa");
        listaNombres.add("1 Pollo Entero");
        listaPrecios.add(13.00);
        listaPrecios.add(23.00);
        listaPrecios.add(42.00);
        listaPrecios.add(78.00);

        // Empleados iniciales
        listaEmpleados.add("Juan Perez");
        listaCargos.add("Cajero");
        listaEmpleados.add("Maria Lopez");
        listaCargos.add("Administrador");

        cardLayout    = new CardLayout();
        cardContainer = new JPanel(cardLayout);
        cardContainer.setBackground(GRIS_FONDO);

        cardContainer.add(crearPantallaInicio(),      "INICIO");
        cardContainer.add(crearPantallaCliente(),     "CLIENTE");
        cardContainer.add(crearPantallaMenu(),        "MENU");
        cardContainer.add(crearLoginCajero(),         "LOGIN_CAJERO");
        cardContainer.add(crearPantallaCajero(),      "CAJERO");
        cardContainer.add(crearLoginAdmin(),          "LOGIN_ADMIN");
        cardContainer.add(crearPantallaAdmin(),       "ADMIN");

        add(cardContainer);
        pack();
        setMinimumSize(new Dimension(650, 650));
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // ══════════════════════════════════════════════
    // PANTALLA 1 - INICIO
    // ══════════════════════════════════════════════
    private JPanel crearPantallaInicio() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(GRIS_FONDO);
        panel.setBorder(new EmptyBorder(20, 40, 28, 40));

        JLabel lblTitulo = new JLabel("BIENVENIDOS A \"Polleria el Dorado\"");
        lblTitulo.setFont(new Font("Arial", Font.PLAIN, 15));
        lblTitulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblTitulo);
        panel.add(Box.createVerticalStrut(14));

        JLabel lblLogo = crearLogoLabel();
        lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblLogo);
        panel.add(Box.createVerticalStrut(18));

        JLabel lblIngrese = new JLabel("Ingrese como:");
        lblIngrese.setFont(new Font("Arial", Font.PLAIN, 13));
        lblIngrese.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblIngrese);
        panel.add(Box.createVerticalStrut(12));

        JPanel fila = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 0));
        fila.setBackground(GRIS_FONDO);
        fila.setAlignmentX(Component.CENTER_ALIGNMENT);

        final JButton btnCliente = crearBoton("CLIENTE", VERDE);
        btnCliente.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardContainer, "CLIENTE");
            }
        });

        final JButton btnCajero = crearBoton("CAJERO", VERDE);
        btnCajero.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardContainer, "LOGIN_CAJERO");
            }
        });

        final JButton btnAdmin = crearBoton("ADMINISTRADOR", VERDE);
        btnAdmin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardContainer, "LOGIN_ADMIN");
            }
        });

        fila.add(btnCliente);
        fila.add(btnCajero);
        fila.add(btnAdmin);
        panel.add(fila);
        return panel;
    }

    // ══════════════════════════════════════════════
    // PANTALLA 2 - CLIENTE
    // ══════════════════════════════════════════════
    private JPanel crearPantallaCliente() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(GRIS_FONDO);
        panel.setBorder(new EmptyBorder(35, 50, 35, 50));

        JLabel lbl1 = new JLabel("ACCESO DE CLIENTE");
        lbl1.setFont(new Font("Arial", Font.BOLD, 17));
        lbl1.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lbl1);
        panel.add(Box.createVerticalStrut(20));

        JLabel lbl2 = new JLabel("Ingrese su nombre para continuar:");
        lbl2.setFont(new Font("Arial", Font.PLAIN, 13));
        lbl2.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lbl2);
        panel.add(Box.createVerticalStrut(10));

        txtNombre = new JTextField();
        txtNombre.setFont(new Font("Arial", Font.PLAIN, 14));
        txtNombre.setMaximumSize(new Dimension(320, 38));
        txtNombre.setPreferredSize(new Dimension(320, 38));
        txtNombre.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtNombre.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(170, 170, 170), 1, true),
                new EmptyBorder(5, 10, 5, 10)));
        panel.add(txtNombre);
        panel.add(Box.createVerticalStrut(22));

        JPanel fila = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 0));
        fila.setBackground(GRIS_FONDO);

        final JButton btnContinuar = crearBoton("CONTINUAR", VERDE);
        btnContinuar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String nombre = txtNombre.getText().trim();
                if (nombre.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Por favor, ingrese su nombre.", "Campo requerido", JOptionPane.WARNING_MESSAGE);
                } else {
                    lblClienteMenu.setText("Cliente: " + nombre);
                    limpiarPedido();
                    cardLayout.show(cardContainer, "MENU");
                }
            }
        });

        final JButton btnVolver = crearBoton("VOLVER", GRIS_BTN);
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                txtNombre.setText("");
                cardLayout.show(cardContainer, "INICIO");
            }
        });

        fila.add(btnContinuar);
        fila.add(btnVolver);
        panel.add(fila);
        return panel;
    }

    // ══════════════════════════════════════════════
    // PANTALLA 3 - MENU DE PEDIDO
    // ══════════════════════════════════════════════
    private JPanel crearPantallaMenu() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(GRIS_FONDO);
        panel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JPanel encabezado = new JPanel();
        encabezado.setLayout(new BoxLayout(encabezado, BoxLayout.Y_AXIS));
        encabezado.setBackground(GRIS_FONDO);

        JLabel lblTit = new JLabel("MENU - POLLERIA EL DORADO", SwingConstants.CENTER);
        lblTit.setFont(new Font("Arial", Font.BOLD, 16));
        lblTit.setAlignmentX(Component.CENTER_ALIGNMENT);
        encabezado.add(lblTit);
        encabezado.add(Box.createVerticalStrut(4));

        lblClienteMenu = new JLabel("Cliente: ", SwingConstants.CENTER);
        lblClienteMenu.setFont(new Font("Arial", Font.ITALIC, 13));
        lblClienteMenu.setForeground(new Color(80, 80, 80));
        lblClienteMenu.setAlignmentX(Component.CENTER_ALIGNMENT);
        encabezado.add(lblClienteMenu);
        panel.add(encabezado, BorderLayout.NORTH);

        JPanel panelProductos = new JPanel(new GridLayout(4, 1, 5, 5));
        panelProductos.setBackground(GRIS_FONDO);
        panelProductos.setBorder(new TitledBorder(
                new LineBorder(new Color(180, 180, 180), 1),
                "Seleccione su pedido",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 12)));

        spinners = new JSpinner[listaNombres.size()];
        for (int i = 0; i < listaNombres.size(); i++) {
            spinners[i] = new JSpinner(new SpinnerNumberModel(0, 0, 20, 1));
            panelProductos.add(crearFilaProducto(i));
        }
        panel.add(panelProductos, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new BorderLayout(10, 10));
        panelInferior.setBackground(GRIS_FONDO);

        areaResumen = new JTextArea(4, 30);
        areaResumen.setEditable(false);
        areaResumen.setFont(new Font("Courier New", Font.PLAIN, 12));
        areaResumen.setBackground(Color.WHITE);
        areaResumen.setBorder(new EmptyBorder(5, 8, 5, 8));
        areaResumen.setText("-- Su pedido aparecera aqui --");
        JScrollPane scroll = new JScrollPane(areaResumen);
        scroll.setBorder(new TitledBorder(
                new LineBorder(new Color(180, 180, 180), 1),
                "Resumen del pedido",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 12)));
        panelInferior.add(scroll, BorderLayout.CENTER);

        JPanel panelBotones = new JPanel(new BorderLayout(5, 5));
        panelBotones.setBackground(GRIS_FONDO);

        lblTotal = new JLabel("TOTAL: S/ 0.00", SwingConstants.CENTER);
        lblTotal.setFont(new Font("Arial", Font.BOLD, 15));
        lblTotal.setForeground(new Color(0, 120, 0));
        panelBotones.add(lblTotal, BorderLayout.NORTH);

        JPanel filaBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 5));
        filaBotones.setBackground(GRIS_FONDO);

        final JButton btnAgregar = crearBoton("AGREGAR", VERDE);
        btnAgregar.setPreferredSize(new Dimension(120, 40));
        btnAgregar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { agregarPedido(); }
        });

        final JButton btnLimpiar = crearBoton("LIMPIAR", AMARILLO);
        btnLimpiar.setPreferredSize(new Dimension(110, 40));
        btnLimpiar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { limpiarPedido(); }
        });

        final JButton btnConfirmar = crearBoton("CONFIRMAR", AZUL);
        btnConfirmar.setForeground(Color.WHITE);
        btnConfirmar.setPreferredSize(new Dimension(120, 40));
        btnConfirmar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { confirmarPedido(); }
        });

        final JButton btnVolver = crearBoton("VOLVER", GRIS_BTN);
        btnVolver.setPreferredSize(new Dimension(100, 40));
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                limpiarPedido();
                txtNombre.setText("");
                cardLayout.show(cardContainer, "INICIO");
            }
        });

        filaBotones.add(btnAgregar);
        filaBotones.add(btnLimpiar);
        filaBotones.add(btnConfirmar);
        filaBotones.add(btnVolver);
        panelBotones.add(filaBotones, BorderLayout.CENTER);
        panelInferior.add(panelBotones, BorderLayout.SOUTH);
        panel.add(panelInferior, BorderLayout.SOUTH);
        return panel;
    }

    // ══════════════════════════════════════════════
    // LOGIN CAJERO
    // ══════════════════════════════════════════════
    private JPanel crearLoginCajero() {
        return crearPantallaLogin("ACCESO CAJERO", "CAJERO");
    }

    // ══════════════════════════════════════════════
    // PANTALLA CAJERO
    // ══════════════════════════════════════════════
    private JPanel crearPantallaCajero() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(GRIS_FONDO);
        panel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel lblTit = new JLabel("MODULO CAJERO - POLLERIA EL DORADO", SwingConstants.CENTER);
        lblTit.setFont(new Font("Arial", Font.BOLD, 15));
        panel.add(lblTit, BorderLayout.NORTH);

        areaCajero = new JTextArea();
        areaCajero.setEditable(false);
        areaCajero.setFont(new Font("Courier New", Font.PLAIN, 12));
        areaCajero.setBackground(Color.WHITE);
        areaCajero.setBorder(new EmptyBorder(8, 10, 8, 10));
        areaCajero.setText("-- No hay pedidos registrados --");
        JScrollPane scroll = new JScrollPane(areaCajero);
        scroll.setBorder(new TitledBorder(
                new LineBorder(new Color(180, 180, 180), 1),
                "Pedidos del dia",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 12)));
        panel.add(scroll, BorderLayout.CENTER);

        JPanel panelInferior = new JPanel(new BorderLayout());
        panelInferior.setBackground(GRIS_FONDO);

        lblTotalCajero = new JLabel("TOTAL RECAUDADO HOY: S/ 0.00", SwingConstants.CENTER);
        lblTotalCajero.setFont(new Font("Arial", Font.BOLD, 14));
        lblTotalCajero.setForeground(new Color(0, 100, 0));
        panelInferior.add(lblTotalCajero, BorderLayout.NORTH);

        JPanel filaBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 8));
        filaBotones.setBackground(GRIS_FONDO);

        final JButton btnActualizar = crearBoton("ACTUALIZAR", AZUL);
        btnActualizar.setForeground(Color.WHITE);
        btnActualizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { actualizarCajero(); }
        });

        final JButton btnImprimir = crearBoton("IMPRIMIR CIERRE", AMARILLO);
        btnImprimir.setPreferredSize(new Dimension(160, 40));
        btnImprimir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { imprimirCierre(); }
        });

        final JButton btnLimpiarCaja = crearBoton("CERRAR CAJA", ROJO);
        btnLimpiarCaja.setForeground(Color.WHITE);
        btnLimpiarCaja.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int op = JOptionPane.showConfirmDialog(null,
                    "Desea cerrar la caja y limpiar el historial del dia?",
                    "Cerrar caja", JOptionPane.YES_NO_OPTION);
                if (op == JOptionPane.YES_OPTION) {
                    historialVentas.clear();
                    totalVentasDia = 0.0;
                    actualizarCajero();
                    JOptionPane.showMessageDialog(null, "Caja cerrada correctamente.", "Caja cerrada", JOptionPane.INFORMATION_MESSAGE);
                }
            }
        });

        final JButton btnVolver = crearBoton("VOLVER", GRIS_BTN);
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardContainer, "INICIO");
            }
        });

        filaBotones.add(btnActualizar);
        filaBotones.add(btnImprimir);
        filaBotones.add(btnLimpiarCaja);
        filaBotones.add(btnVolver);
        panelInferior.add(filaBotones, BorderLayout.CENTER);
        panel.add(panelInferior, BorderLayout.SOUTH);
        return panel;
    }

    // ══════════════════════════════════════════════
    // LOGIN ADMIN
    // ══════════════════════════════════════════════
    private JPanel crearLoginAdmin() {
        return crearPantallaLogin("ACCESO ADMINISTRADOR", "ADMIN");
    }

    // ══════════════════════════════════════════════
    // PANTALLA ADMINISTRADOR
    // ══════════════════════════════════════════════
    private JPanel crearPantallaAdmin() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(GRIS_FONDO);
        panel.setBorder(new EmptyBorder(15, 20, 15, 20));

        JLabel lblTit = new JLabel("MODULO ADMINISTRADOR - POLLERIA EL DORADO", SwingConstants.CENTER);
        lblTit.setFont(new Font("Arial", Font.BOLD, 14));
        panel.add(lblTit, BorderLayout.NORTH);

        // Pestanas simuladas con CardLayout interno
        final JPanel cardAdmin = new JPanel(new CardLayout());
        cardAdmin.setBackground(GRIS_FONDO);
        cardAdmin.add(crearTabProductos(), "PRODUCTOS");
        cardAdmin.add(crearTabEmpleados(), "EMPLEADOS");
        cardAdmin.add(crearTabReporte(),   "REPORTE");

        // Botones de navegacion interna
        JPanel navAdmin = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 5));
        navAdmin.setBackground(new Color(50, 50, 50));

        final JButton btnTabProd = crearBoton("Productos", new Color(70, 70, 70));
        btnTabProd.setForeground(Color.WHITE);
        btnTabProd.setPreferredSize(new Dimension(120, 35));
        btnTabProd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                actualizarTablaProductos();
                ((CardLayout) cardAdmin.getLayout()).show(cardAdmin, "PRODUCTOS");
            }
        });

        final JButton btnTabEmp = crearBoton("Empleados", new Color(70, 70, 70));
        btnTabEmp.setForeground(Color.WHITE);
        btnTabEmp.setPreferredSize(new Dimension(120, 35));
        btnTabEmp.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                actualizarTablaEmpleados();
                ((CardLayout) cardAdmin.getLayout()).show(cardAdmin, "EMPLEADOS");
            }
        });

        final JButton btnTabRep = crearBoton("Ventas del dia", new Color(70, 70, 70));
        btnTabRep.setForeground(Color.WHITE);
        btnTabRep.setPreferredSize(new Dimension(140, 35));
        btnTabRep.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                verReporteAdmin();
                ((CardLayout) cardAdmin.getLayout()).show(cardAdmin, "REPORTE");
            }
        });

        final JButton btnVolverAdmin = crearBoton("SALIR", ROJO);
        btnVolverAdmin.setForeground(Color.WHITE);
        btnVolverAdmin.setPreferredSize(new Dimension(90, 35));
        btnVolverAdmin.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(cardContainer, "INICIO");
            }
        });

        navAdmin.add(btnTabProd);
        navAdmin.add(btnTabEmp);
        navAdmin.add(btnTabRep);
        navAdmin.add(btnVolverAdmin);

        panel.add(navAdmin, BorderLayout.NORTH);
        panel.add(cardAdmin, BorderLayout.CENTER);
        return panel;
    }

    // ── Tab Productos ──────────────────────────────
    private JPanel crearTabProductos() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(GRIS_FONDO);
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        String[] cols = {"Producto", "Precio (S/)"};
        modeloProductos = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tablaProductos = new JTable(modeloProductos);
        tablaProductos.setFont(new Font("Arial", Font.PLAIN, 13));
        tablaProductos.setRowHeight(28);
        tablaProductos.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        actualizarTablaProductos();

        JScrollPane scrollTabla = new JScrollPane(tablaProductos);
        scrollTabla.setBorder(new TitledBorder(
                new LineBorder(new Color(180, 180, 180), 1),
                "Lista de productos",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 12)));
        panel.add(scrollTabla, BorderLayout.CENTER);

        // Formulario agregar/editar
        JPanel formPanel = new JPanel(new GridLayout(3, 2, 8, 8));
        formPanel.setBackground(GRIS_FONDO);
        formPanel.setBorder(new TitledBorder(
                new LineBorder(new Color(180, 180, 180), 1),
                "Agregar nuevo producto",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 12)));

        formPanel.add(new JLabel("  Nombre del producto:"));
        txtNombreProducto = new JTextField();
        txtNombreProducto.setFont(new Font("Arial", Font.PLAIN, 13));
        formPanel.add(txtNombreProducto);

        formPanel.add(new JLabel("  Precio (S/):"));
        txtPrecioProducto = new JTextField();
        txtPrecioProducto.setFont(new Font("Arial", Font.PLAIN, 13));
        formPanel.add(txtPrecioProducto);

        final JButton btnAgregarProd = crearBoton("AGREGAR", VERDE);
        btnAgregarProd.setPreferredSize(new Dimension(120, 35));
        btnAgregarProd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { agregarProducto(); }
        });

        final JButton btnEliminarProd = crearBoton("ELIMINAR", ROJO);
        btnEliminarProd.setForeground(Color.WHITE);
        btnEliminarProd.setPreferredSize(new Dimension(120, 35));
        btnEliminarProd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { eliminarProducto(); }
        });

        formPanel.add(btnAgregarProd);
        formPanel.add(btnEliminarProd);
        panel.add(formPanel, BorderLayout.SOUTH);
        return panel;
    }

    // ── Tab Empleados ──────────────────────────────
    private JPanel crearTabEmpleados() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(GRIS_FONDO);
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        String[] cols = {"Nombre", "Cargo"};
        modeloEmpleados = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        tablaEmpleados = new JTable(modeloEmpleados);
        tablaEmpleados.setFont(new Font("Arial", Font.PLAIN, 13));
        tablaEmpleados.setRowHeight(28);
        tablaEmpleados.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        actualizarTablaEmpleados();

        JScrollPane scrollEmp = new JScrollPane(tablaEmpleados);
        scrollEmp.setBorder(new TitledBorder(
                new LineBorder(new Color(180, 180, 180), 1),
                "Lista de empleados",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 12)));
        panel.add(scrollEmp, BorderLayout.CENTER);

        JPanel formEmp = new JPanel(new GridLayout(3, 2, 8, 8));
        formEmp.setBackground(GRIS_FONDO);
        formEmp.setBorder(new TitledBorder(
                new LineBorder(new Color(180, 180, 180), 1),
                "Gestionar empleado",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 12)));

        formEmp.add(new JLabel("  Nombre del empleado:"));
        txtNombreEmpleado = new JTextField();
        txtNombreEmpleado.setFont(new Font("Arial", Font.PLAIN, 13));
        formEmp.add(txtNombreEmpleado);

        formEmp.add(new JLabel("  Cargo:"));
        txtCargoEmpleado = new JTextField();
        txtCargoEmpleado.setFont(new Font("Arial", Font.PLAIN, 13));
        formEmp.add(txtCargoEmpleado);

        final JButton btnAgregarEmp = crearBoton("AGREGAR", VERDE);
        btnAgregarEmp.setPreferredSize(new Dimension(120, 35));
        btnAgregarEmp.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { agregarEmpleado(); }
        });

        final JButton btnEliminarEmp = crearBoton("ELIMINAR", ROJO);
        btnEliminarEmp.setForeground(Color.WHITE);
        btnEliminarEmp.setPreferredSize(new Dimension(120, 35));
        btnEliminarEmp.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { eliminarEmpleado(); }
        });

        formEmp.add(btnAgregarEmp);
        formEmp.add(btnEliminarEmp);
        panel.add(formEmp, BorderLayout.SOUTH);
        return panel;
    }

    // ── Tab Reporte ────────────────────────────────
    private JPanel crearTabReporte() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(GRIS_FONDO);
        panel.setBorder(new EmptyBorder(10, 10, 10, 10));

        areaReporteAdmin = new JTextArea();
        areaReporteAdmin.setEditable(false);
        areaReporteAdmin.setFont(new Font("Courier New", Font.PLAIN, 12));
        areaReporteAdmin.setBackground(Color.WHITE);
        areaReporteAdmin.setBorder(new EmptyBorder(8, 10, 8, 10));
        JScrollPane scroll = new JScrollPane(areaReporteAdmin);
        scroll.setBorder(new TitledBorder(
                new LineBorder(new Color(180, 180, 180), 1),
                "Reporte de ventas del dia",
                TitledBorder.LEFT, TitledBorder.TOP,
                new Font("Arial", Font.BOLD, 12)));
        panel.add(scroll, BorderLayout.CENTER);

        final JButton btnActualizar = crearBoton("ACTUALIZAR REPORTE", AZUL);
        btnActualizar.setForeground(Color.WHITE);
        btnActualizar.setPreferredSize(new Dimension(180, 40));
        btnActualizar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) { verReporteAdmin(); }
        });

        JPanel sur = new JPanel(new FlowLayout(FlowLayout.CENTER));
        sur.setBackground(GRIS_FONDO);
        sur.add(btnActualizar);
        panel.add(sur, BorderLayout.SOUTH);
        return panel;
    }

    // ══════════════════════════════════════════════
    // LOGIN GENERICO
    // ══════════════════════════════════════════════
    private JPanel crearPantallaLogin(String titulo, final String destino) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(GRIS_FONDO);
        panel.setBorder(new EmptyBorder(60, 80, 60, 80));

        JLabel lblTit = new JLabel(titulo, SwingConstants.CENTER);
        lblTit.setFont(new Font("Arial", Font.BOLD, 16));
        lblTit.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblTit);
        panel.add(Box.createVerticalStrut(25));

        JLabel lblPass = new JLabel("Ingrese la contrasena:");
        lblPass.setFont(new Font("Arial", Font.PLAIN, 13));
        lblPass.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblPass);
        panel.add(Box.createVerticalStrut(8));

        final JPasswordField txtPass = new JPasswordField();
        txtPass.setFont(new Font("Arial", Font.PLAIN, 14));
        txtPass.setMaximumSize(new Dimension(280, 38));
        txtPass.setPreferredSize(new Dimension(280, 38));
        txtPass.setAlignmentX(Component.CENTER_ALIGNMENT);
        txtPass.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(170, 170, 170), 1, true),
                new EmptyBorder(5, 10, 5, 10)));
        panel.add(txtPass);
        panel.add(Box.createVerticalStrut(20));

        JPanel fila = new JPanel(new FlowLayout(FlowLayout.CENTER, 14, 0));
        fila.setBackground(GRIS_FONDO);

        final JButton btnEntrar = crearBoton("ENTRAR", VERDE);
        btnEntrar.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String pass = new String(txtPass.getPassword()).trim();
                String correcta = destino.equals("CAJERO") ? PASS_CAJERO : PASS_ADMIN;
                if (pass.equals(correcta)) {
                    txtPass.setText("");
                    if (destino.equals("CAJERO")) actualizarCajero();
                    if (destino.equals("ADMIN"))  { actualizarTablaProductos(); actualizarTablaEmpleados(); verReporteAdmin(); }
                    cardLayout.show(cardContainer, destino);
                } else {
                    JOptionPane.showMessageDialog(null, "Contrasena incorrecta.", "Acceso denegado", JOptionPane.ERROR_MESSAGE);
                    txtPass.setText("");
                }
            }
        });

        final JButton btnVolver = crearBoton("VOLVER", GRIS_BTN);
        btnVolver.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                txtPass.setText("");
                cardLayout.show(cardContainer, "INICIO");
            }
        });

        fila.add(btnEntrar);
        fila.add(btnVolver);
        panel.add(fila);

        panel.add(Box.createVerticalStrut(15));
        String hint = destino.equals("CAJERO") ? "Contrasena: cajero123" : "Contrasena: admin123";
        JLabel lblHint = new JLabel(hint);
        lblHint.setFont(new Font("Arial", Font.ITALIC, 10));
        lblHint.setForeground(Color.GRAY);
        lblHint.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(lblHint);

        return panel;
    }

    // ══════════════════════════════════════════════
    // LOGICA CLIENTE / PEDIDO
    // ══════════════════════════════════════════════
    private JPanel crearFilaProducto(final int index) {
        JPanel fila = new JPanel(new BorderLayout(10, 0));
        fila.setBackground(Color.WHITE);
        fila.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(new Color(220, 220, 220), 1),
                new EmptyBorder(8, 12, 8, 12)));

        JLabel lblNombre = new JLabel(listaNombres.get(index));
        lblNombre.setFont(new Font("Arial", Font.BOLD, 13));

        JLabel lblPrecio = new JLabel("S/ " + String.format("%.2f", listaPrecios.get(index)));
        lblPrecio.setFont(new Font("Arial", Font.PLAIN, 13));
        lblPrecio.setForeground(new Color(0, 130, 0));

        JPanel izq = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        izq.setBackground(Color.WHITE);
        izq.add(lblNombre);

        JPanel der = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        der.setBackground(Color.WHITE);
        der.add(lblPrecio);
        der.add(new JLabel("Cantidad:"));
        der.add(spinners[index]);

        fila.add(izq, BorderLayout.WEST);
        fila.add(der, BorderLayout.EAST);
        return fila;
    }

    private void agregarPedido() {
        boolean hayAlgo = false;
        StringBuilder resumen = new StringBuilder();
        double total = 0.0;

        for (int i = 0; i < spinners.length; i++) {
            int cantidad = (Integer) spinners[i].getValue();
            if (cantidad > 0) {
                double sub = cantidad * listaPrecios.get(i);
                total += sub;
                resumen.append(cantidad).append("x  ")
                       .append(listaNombres.get(i))
                       .append("  ->  S/ ").append(String.format("%.2f", sub)).append("\n");
                hayAlgo = true;
            }
        }

        if (!hayAlgo) {
            JOptionPane.showMessageDialog(null, "Seleccione al menos un producto.", "Pedido vacio", JOptionPane.WARNING_MESSAGE);
        } else {
            areaResumen.setText(resumen.toString());
            lblTotal.setText("TOTAL: S/ " + String.format("%.2f", total));
        }
    }

    private void limpiarPedido() {
        for (int i = 0; i < spinners.length; i++) spinners[i].setValue(0);
        areaResumen.setText("-- Su pedido aparecera aqui --");
        lblTotal.setText("TOTAL: S/ 0.00");
    }

    private void confirmarPedido() {
        String resumen = areaResumen.getText().trim();
        if (resumen.equals("-- Su pedido aparecera aqui --") || resumen.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Primero agregue productos al pedido.", "Pedido vacio", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String nombre   = txtNombre.getText().trim();
        String totalStr = lblTotal.getText().replace("TOTAL: ", "");
        double total    = Double.parseDouble(totalStr.replace("S/ ", ""));

        String registro = "Cliente: " + nombre + "\n" + resumen + "TOTAL: " + totalStr + "\n" + "------------------------------";
        historialVentas.add(registro);
        totalVentasDia += total;

        JOptionPane.showMessageDialog(null,
            "Pedido confirmado para: " + nombre + "\n\n" + resumen +
            "------------------------\nTOTAL A PAGAR: " + totalStr,
            "Comprobante", JOptionPane.INFORMATION_MESSAGE);

        limpiarPedido();
        txtNombre.setText("");
        cardLayout.show(cardContainer, "INICIO");
    }

    // ══════════════════════════════════════════════
    // LOGICA CAJERO
    // ══════════════════════════════════════════════
    private void actualizarCajero() {
        if (historialVentas.isEmpty()) {
            areaCajero.setText("-- No hay pedidos registrados hoy --");
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < historialVentas.size(); i++) {
                sb.append("PEDIDO #").append(i + 1).append("\n");
                sb.append(historialVentas.get(i)).append("\n\n");
            }
            areaCajero.setText(sb.toString());
        }
        lblTotalCajero.setText("TOTAL RECAUDADO HOY: S/ " + String.format("%.2f", totalVentasDia));
    }

    private void imprimirCierre() {
        if (historialVentas.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay pedidos para imprimir.", "Sin pedidos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("====== CIERRE DE CAJA ======\n");
        sb.append("Total pedidos: ").append(historialVentas.size()).append("\n");
        sb.append("Total recaudado: S/ ").append(String.format("%.2f", totalVentasDia)).append("\n");
        sb.append("============================\n\n");
        for (int i = 0; i < historialVentas.size(); i++) {
            sb.append("PEDIDO #").append(i + 1).append("\n");
            sb.append(historialVentas.get(i)).append("\n\n");
        }
        JOptionPane.showMessageDialog(null, sb.toString(), "Comprobante de cierre", JOptionPane.INFORMATION_MESSAGE);
    }

    // ══════════════════════════════════════════════
    // LOGICA ADMINISTRADOR
    // ══════════════════════════════════════════════
    private void actualizarTablaProductos() {
        if (modeloProductos == null) return;
        modeloProductos.setRowCount(0);
        for (int i = 0; i < listaNombres.size(); i++) {
            modeloProductos.addRow(new Object[]{listaNombres.get(i), String.format("%.2f", listaPrecios.get(i))});
        }
    }

    private void actualizarTablaEmpleados() {
        if (modeloEmpleados == null) return;
        modeloEmpleados.setRowCount(0);
        for (int i = 0; i < listaEmpleados.size(); i++) {
            modeloEmpleados.addRow(new Object[]{listaEmpleados.get(i), listaCargos.get(i)});
        }
    }

    private void agregarProducto() {
        String nombre = txtNombreProducto.getText().trim();
        String precioStr = txtPrecioProducto.getText().trim();
        if (nombre.isEmpty() || precioStr.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Complete nombre y precio.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            double precio = Double.parseDouble(precioStr);
            listaNombres.add(nombre);
            listaPrecios.add(precio);
            actualizarTablaProductos();
            txtNombreProducto.setText("");
            txtPrecioProducto.setText("");
            JOptionPane.showMessageDialog(null, "Producto agregado.", "Exito", JOptionPane.INFORMATION_MESSAGE);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "El precio debe ser un numero.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eliminarProducto() {
        int fila = tablaProductos.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(null, "Seleccione un producto de la tabla.", "Sin seleccion", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int op = JOptionPane.showConfirmDialog(null,
            "Eliminar el producto: " + listaNombres.get(fila) + "?",
            "Confirmar", JOptionPane.YES_NO_OPTION);
        if (op == JOptionPane.YES_OPTION) {
            listaNombres.remove(fila);
            listaPrecios.remove(fila);
            actualizarTablaProductos();
        }
    }

    private void agregarEmpleado() {
        String nombre = txtNombreEmpleado.getText().trim();
        String cargo  = txtCargoEmpleado.getText().trim();
        if (nombre.isEmpty() || cargo.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Complete nombre y cargo.", "Error", JOptionPane.WARNING_MESSAGE);
            return;
        }
        listaEmpleados.add(nombre);
        listaCargos.add(cargo);
        actualizarTablaEmpleados();
        txtNombreEmpleado.setText("");
        txtCargoEmpleado.setText("");
        JOptionPane.showMessageDialog(null, "Empleado agregado.", "Exito", JOptionPane.INFORMATION_MESSAGE);
    }

    private void eliminarEmpleado() {
        int fila = tablaEmpleados.getSelectedRow();
        if (fila < 0) {
            JOptionPane.showMessageDialog(null, "Seleccione un empleado de la tabla.", "Sin seleccion", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int op = JOptionPane.showConfirmDialog(null,
            "Eliminar al empleado: " + listaEmpleados.get(fila) + "?",
            "Confirmar", JOptionPane.YES_NO_OPTION);
        if (op == JOptionPane.YES_OPTION) {
            listaEmpleados.remove(fila);
            listaCargos.remove(fila);
            actualizarTablaEmpleados();
        }
    }

    private void verReporteAdmin() {
        if (areaReporteAdmin == null) return;
        if (historialVentas.isEmpty()) {
            areaReporteAdmin.setText("Sin ventas registradas hoy.");
        } else {
            StringBuilder sb = new StringBuilder();
            sb.append("=== REPORTE DEL DIA ===\n");
            sb.append("Total ventas: ").append(historialVentas.size()).append("\n");
            sb.append("Total recaudado: S/ ").append(String.format("%.2f", totalVentasDia)).append("\n");
            sb.append("-".repeat(25)).append("\n\n");
            for (int i = 0; i < historialVentas.size(); i++) {
                sb.append("Pedido #").append(i + 1).append("\n");
                sb.append(historialVentas.get(i)).append("\n\n");
            }
            areaReporteAdmin.setText(sb.toString());
        }
    }

    // ══════════════════════════════════════════════
    // HELPERS
    // ══════════════════════════════════════════════
    private JButton crearBoton(String texto, Color colorBase) {
        final JButton btn = new JButton(texto);
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        btn.setBackground(colorBase);
        btn.setForeground(Color.BLACK);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setOpaque(true);
        btn.setPreferredSize(new Dimension(148, 40));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        final Color hover = colorBase.darker();
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(hover); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(colorBase); }
        });
        return btn;
    }

    private JLabel crearLogoLabel() {
        JLabel lbl = new JLabel("[ Logo Polleria El Dorado ]", SwingConstants.CENTER);
        lbl.setFont(new Font("Arial", Font.ITALIC, 14));
        lbl.setForeground(new Color(120, 120, 120));
        lbl.setPreferredSize(new Dimension(480, 280));
        lbl.setMaximumSize(new Dimension(480, 280));
        lbl.setOpaque(true);
        lbl.setBackground(Color.WHITE);
        lbl.setBorder(new LineBorder(new Color(200, 200, 200), 1));
        return lbl;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new VentanaPrincipal();
            }
        });
    }
}