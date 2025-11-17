import javax.swing.*;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

public class Ventana {
    private JPanel principal;
    private JTabbedPane tabbedPane1;
    private JTextField txtID;
    private JComboBox cboNombreProducto;
    private JTextField txtPrecio;
    private JSpinner spiDia;
    private JComboBox cboMes;
    private JButton btnAgregar;
    private JButton btnActualizar;
    private JList lstVentas;
    private JButton btnMostrar;
    private JButton btnOrdenID;
    private JButton btnOrdenAlfabetico;

    Tienda tienda = new Tienda();

    public Ventana() {
        SpinnerNumberModel snm = new SpinnerNumberModel(15, 1, 30, 1);
        spiDia.setModel(snm);
        btnAgregar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = Integer.parseInt(txtID.getText());
                String nombre = cboNombreProducto.getSelectedItem().toString();
                float precio = Float.parseFloat(txtPrecio.getText());
                int dia = Integer.parseInt(spiDia.getValue().toString());
                int mes = Integer.parseInt(cboMes.getSelectedItem().toString());
                int anio = 2025;
                Venta venta = new Venta(id, nombre, precio, dia, mes, anio);
                tienda.agregar(venta);
                JOptionPane.showMessageDialog(null, "Venta registrada");
            }
        });

        btnActualizar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int id = Integer.parseInt(txtID.getText());
                String nombre = cboNombreProducto.getSelectedItem().toString();
                float precio = Float.parseFloat(txtPrecio.getText());
                int dia = Integer.parseInt(spiDia.getValue().toString());
                int mes = Integer.parseInt(cboMes.getSelectedItem().toString());
                int anio = 2025;
                Venta editada = new Venta(id, nombre, precio, dia, mes, anio);
                if(tienda.buscarEditarPorId(id, editada) && tienda.buscarEditarPorNombre(nombre, editada)){
                    JOptionPane.showMessageDialog(null, "Se actualizó el precio");
                } else {
                    JOptionPane.showMessageDialog(null, "No se pudo actualizar el precio con los datos proporcionados");
                }
            }

        });
        btnMostrar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                List<Venta> ventas = tienda.obtenerVentas();
                DefaultListModel dlm = new DefaultListModel();
                for (Venta v: ventas){
                    dlm.addElement(v.toString());
                }
                lstVentas.setModel(dlm);
            }
        });
        lstVentas.addListSelectionListener(new ListSelectionListener() {
            @Override
            public void valueChanged(ListSelectionEvent e) {
                if(lstVentas.getSelectedIndex()!=-1){
                    int indice = lstVentas.getSelectedIndex();
                    Venta seleccionada = tienda.obtenerVentas().get(indice);
                    txtPrecio.setText("" + seleccionada.getPrecio());
                    JOptionPane.showMessageDialog(null, "Revise los campos de ingreso");
                }
            }
        });
        btnOrdenID.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tienda.ordenarPorId();
            }
        });
        btnOrdenAlfabetico.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                tienda.ordenarAlfabeto();
            }
        });
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Ventana");
        frame.setContentPane(new Ventana().principal);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}
