import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CalculadoraDivision extends JFrame {

    public CalculadoraDivision() {
        // Configuración básica de la ventana
        setTitle("Calculadora de División");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null); // Sin layout, posiciones manuales

        // Etiquetas y campos de texto
        JLabel label1 = new JLabel("Primer número:");
        label1.setBounds(20, 20, 150, 30);
        add(label1);

        JTextField campo1 = new JTextField();
        campo1.setBounds(180, 20, 150, 30);
        add(campo1);

        JLabel label2 = new JLabel("Segundo número:");
        label2.setBounds(20, 60, 150, 30);
        add(label2);

        JTextField campo2 = new JTextField();
        campo2.setBounds(180, 60, 150, 30);
        add(campo2);

        // Botón para dividir
        JButton botonDividir = new JButton("Dividir");
        botonDividir.setBounds(120, 100, 100, 30);
        add(botonDividir);

        // Etiqueta para mostrar resultados
        JLabel resultado = new JLabel();
        resultado.setBounds(20, 140, 350, 200);
        add(resultado);

        // Acción del botón
        botonDividir.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    double num1 = Double.parseDouble(campo1.getText());
                    double num2 = Double.parseDouble(campo2.getText());

                    if (num2 == 0) {
                        resultado.setText("Error: No dividir por cero.");
                        return;
                    }

                    double res = num1 / num2;

                    // Mostrar en diferentes tipos
                    String texto = "<html>";
                    texto += "Byte: " + (byte) res + "<br>";
                    texto += "Short: " + (short) res + "<br>";
                    texto += "Int: " + (int) res + "<br>";
                    texto += "Long: " + (long) res + "<br>";
                    texto += "Float: " + (float) res + "<br>";
                    texto += "Double: " + res;
                    texto += "</html>";

                    resultado.setText(texto);

                } catch (Exception ex) {
                    resultado.setText("Error: Números no válidos.");
                }
            }
        });
    }

    public static void main(String[] args) {
        CalculadoraDivision ventana = new CalculadoraDivision();
        ventana.setVisible(true);
    }
}