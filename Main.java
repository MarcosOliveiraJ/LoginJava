import javax.swing.*;

public class Main {

    public static void main() {

        JFrame janela = new JFrame("Login");
        janela.setSize(900, 800);
        janela.setLayout(null);

        JLabel label = new JLabel("Senha:");
        label.setBounds(400, 40, 150, 40);

        JTextField input = new JTextField();
        input.setBounds(400, 70, 150, 40);

        JLabel label2 = new JLabel("Email:");
        label2.setBounds(400, 120, 150, 40);

        JTextField input2 = new JTextField();
        input2.setBounds(400, 150, 150, 40);

        JButton buttonLogin = new JButton("Logar");
        buttonLogin.setBounds(400, 200, 150, 40);

        JButton buttonLimpar = new JButton("Limpar campos");
        buttonLimpar.setBounds(400, 250, 150, 40);

        buttonLogin.addActionListener(e -> {
            String emailDigitado = input2.getText();
            String senhaDigitada = input.getText();

            if (emailDigitado.equals("admin@senai.com") && senhaDigitada.equals("123456")) {
                JOptionPane.showMessageDialog(null, "Login realizado com sucesso!");
            } else {
                JOptionPane.showMessageDialog(null, "E-mail ou senha incorretos.");
            }
        });
        
        buttonLimpar.addActionListener(e -> {
            input.setText("");
            input2.setText("");
        });


        janela.add(label);
        janela.add(input);
        janela.add(label2);
        janela.add(input2);
        janela.add(buttonLogin);
        janela.add(buttonLimpar);
        janela.setVisible(true);
    }
}
