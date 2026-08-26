import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

// AQUÍ CAMBIAMOS A "App" PARA QUE COINCIDA CON EL ARCHIVO
public class App { 
    public static void main(String[] args) {
        JFrame ventana = new JFrame("Programa en VS Code");
        ventana.setSize(350, 150);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        JLabel etiqueta = new JLabel("Ingrese su nombre:");
        JLabel etiquetaEdad = new JLabel("Ingrese su edad:");
        JTextField cajaTexto = new JTextField(15);
        JTextField cajaEdad = new JTextField(5);
        JButton boton = new JButton("Saludar");

        boton.addActionListener(e -> {
            String texto = cajaTexto.getText();
            String edad = cajaEdad.getText();
            JOptionPane.showMessageDialog(ventana, "¡Hola, " + texto + " de " + edad + " años!");
        });

        panel.add(etiqueta);
        panel.add(cajaTexto);
        panel.add(boton);
        panel.add(etiquetaEdad);
        panel.add(cajaEdad);

        ventana.add(panel);
        ventana.setVisible(true);
    }
}