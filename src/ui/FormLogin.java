package ui;

import model.User;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.function.Consumer;

public class FormLogin extends JFrame {
    private ArrayList<User> daftarUser = new ArrayList<>();
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private Consumer<User> onLoginSuccess;

    public FormLogin(Consumer<User> onLoginSuccess) {
        this.onLoginSuccess = onLoginSuccess;
        inisialisasiAkun();

        setTitle("Login Sistem Parkir");
        setSize(360, 230);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initComponents();
    }

    private void inisialisasiAkun() {
        daftarUser.add(new User("admin", "123", "Admin"));
        daftarUser.add(new User("petugas", "123", "Petugas"));
    }

    private void initComponents() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 12));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        panel.add(new JLabel("Username:"));
        txtUsername = new JTextField();
        panel.add(txtUsername);

        panel.add(new JLabel("Password:"));
        txtPassword = new JPasswordField();
        panel.add(txtPassword);

        JButton btnLogin = new JButton("Masuk");
        btnLogin.setBackground(new Color(0, 123, 255));
        btnLogin.setForeground(Color.WHITE);
        panel.add(btnLogin);

        add(panel);

        btnLogin.addActionListener(e -> prosesLogin());
        getRootPane().setDefaultButton(btnLogin); // Bisa tekan Enter untuk login
    }

    private void prosesLogin() {
        String user = txtUsername.getText().trim();
        String pass = new String(txtPassword.getPassword());

        for (User u : daftarUser) {
            if (u.cekLogin(user, pass)) {
                dispose();
                onLoginSuccess.accept(u);
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Username atau Password salah!", "Login Gagal", JOptionPane.ERROR_MESSAGE);
    }
}