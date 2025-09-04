package ui;

import database.User;

import javax.swing.*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.util.List;

public class RegisterJFrame extends JFrame implements MouseListener {
    private final JTextField newUsername = new JTextField();
    private final JTextField newPassword = new JTextField();
    private final JButton confirm = new JButton("Register");
    private final JMenuItem homepage = new JMenuItem("Log in");
    private final JMenuItem close = new JMenuItem("Exit");
    private JLabel background;
    private JLabel warning;

    public RegisterJFrame() {
        registerInterface();
        registerMenu();
        registerButton();
        registerContent();
        registerImage();
        this.setVisible(true);
    }

    private void registerInterface() {
        this.setSize(488, 500);
        this.setTitle("Register");
        this.setAlwaysOnTop(true);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setResizable(false);
    }

    private void registerButton() {
        newUsername.setBounds(150, 125, 250, 40);
        newPassword.setBounds(150, 185, 250, 40);
        confirm.setBounds(180, 380, 100, 50);
        this.add(newUsername);
        this.add(newPassword);
        this.add(confirm);
        confirm.addMouseListener(this);
    }

    private void registerMenu() {
        JMenuBar jMenuBar = new JMenuBar();
        JMenu functionJMenu = new JMenu("Help");
        homepage.addMouseListener(this);
        close.addMouseListener(this);

        functionJMenu.add(homepage);
        functionJMenu.add(close);
        jMenuBar.add(functionJMenu);
        this.setJMenuBar(jMenuBar);

    }

    private void registerContent() {
        JLabel userInput = new JLabel("New username");
        userInput.setBounds(50, 135, 300, 20);
        JLabel passwordInput = new JLabel("New password");
        passwordInput.setBounds(50, 190, 300, 20);
        this.getContentPane().add(userInput);
        this.getContentPane().add(passwordInput);
    }

    private void registerImage() {
        this.background = new JLabel(new ImageIcon("module2\\image\\registerBackground.jpg"));
        this.background.setBounds(0, 0, 488, 500);
        this.getContentPane().add(background);
    }

    private boolean ifUserExist(List<User> arr, String username) {
        for (User a : arr) {
            if (a.getUsername().equals(username)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void mouseClicked(MouseEvent e) {

    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {
        Object obj = e.getSource();
        if (obj == this.homepage) {
            this.setVisible(false);
            new LoginJFrame();
        } else if (obj == this.close) System.exit(0);
         else if (obj == this.confirm) {
            if (this.newUsername.getText().isEmpty() || this.newPassword.getText().isEmpty()) {
                warningPage("Username or password shouldn\'t be empty.");
            } else if (ifUserExist(LoginJFrame.accounts, this.newUsername.getText())) {
                 warningPage("This username has been used by other players.");
             } else {
                LoginJFrame.accounts.add(new User(this.newUsername.getText(), this.newPassword.getText(), "null", "null"));
                LoginJFrame.saveUsers();
                warningPage("Registered. Have fun!");
                this.setVisible(false);
                new LoginJFrame();
            }
        }

    }

    private void warningPage(String message) {
        JDialog jDialog = new JDialog();
        JLabel jLabel = new JLabel(message);
        jDialog.setLayout(null);
        jLabel.setBounds(20, 20, 300, 150);
        jDialog.getContentPane().add(jLabel);
        jDialog.setSize(320, 220);
        jDialog.setAlwaysOnTop(true);
        jDialog.setLocationRelativeTo(null);
        jDialog.setModal(true);
        jDialog.setVisible(true);
    }



    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
