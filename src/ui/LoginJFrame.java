package ui;

import database.User;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.*;
import java.util.*;
import java.util.List;
import javax.swing.Timer;

public class LoginJFrame extends JFrame implements MouseListener {
    private final JButton login = new JButton("Log in");
    private final JButton register = new JButton("Register");
    private final JTextField username = new JTextField();
    private final JTextField password = new JTextField();
    private final JLabel label = new JLabel();
    private JLabel background;
    public static List<User> accounts = new ArrayList<>();
    public int chance = 3;
    private int cur = 3;
    public static int currentUser;



    public LoginJFrame() {
        loginInterface();
        loginContent();
        loginButton();
        initImage();

        try {
            readFile();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        this.setVisible(true);
    }

    private void loginInterface() {
        this.setSize(488, 430);
        this.setTitle("login");
        this.setAlwaysOnTop(true);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setLayout(null);
        this.setResizable(false);
    }

    private void loginButton() {
        this.username.setBounds(130, 120, 250, 50);
        this.password.setBounds(130, 180, 250, 50);
        this.login.setBounds(80, 320, 100, 50);
        this.register.setBounds(280, 320, 100, 50);
        this.login.addMouseListener(this);
        this.register.addMouseListener(this);
        this.add(this.username);
        this.add(this.password);
        this.add(this.login);
        this.add(this.register);

    }

    private void loginContent() {
        JLabel userInput = new JLabel("User Name");
        userInput.setBounds(50, 130, 300, 20);
        JLabel passwordInput = new JLabel("Password");
        passwordInput.setBounds(50, 190, 300, 20);
        this.getContentPane().add(userInput);
        this.getContentPane().add(passwordInput);
    }

    private void initImage() {
        this.background = new JLabel(new ImageIcon("module2\\image\\loginBackground.jpg"));
        this.background.setBounds(0, 0, 488, 430);
        this.getContentPane().add(background);
    }

    private boolean ifUserExist(List<User> arr, String username, String password) {
        for (int i = 0; i < arr.size(); i++) {
            if (arr.get(i).getUsername().equals(username) && arr.get(i).getPassword().equals(password)) {
                currentUser = i;
                return true;
            }
        }
        return false;
    }

    public static void readFile() throws IOException {
        File file = new File("D:\\Java practice\\module2\\account\\users.txt");
        if (file.exists()) {
            if (!accounts.isEmpty()) {
                System.out.println(accounts);
                System.out.println("fds");
                saveUsers();
            } else if (accounts.isEmpty()) {
                BufferedReader reader = new BufferedReader(new FileReader(file));
                String line;
                while ((line = reader.readLine()) != null) {
                    String[] info = line.split("&");
                    String rightUsername = info[0].split("=")[1];
                    String rightPassword = info[1].split("=")[1];
                    String rightStep = info[2].split("=")[1];
                    String rightProgress = info[3].split("=")[1];
                    accounts.add(new User(rightUsername, rightPassword, rightStep, rightProgress));
                    System.out.println(accounts);
                }
                reader.close();
            }
        } else {
            saveUsers();
        }

//        System.out.println(accounts);
//        saveUsers();



    }

    public static void saveUsers() {
        try {
            BufferedWriter writer = new BufferedWriter(new FileWriter("D:\\Java practice\\module2\\account\\users.txt"));
            for (User user : accounts) {
                writer.write("username=" + user.getUsername() + "&password=" + user.getPassword() + "&step=" + user.getStep() + "&progress=" + user.getProgress());
                writer.newLine();
            }
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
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
        if (obj == this.login) {
            if (ifUserExist(LoginJFrame.accounts, this.username.getText(), this.password.getText())) {
                this.setVisible(false);
                new GameJFrame();
            } else {
                System.out.println("clicked");

                this.getContentPane().remove(this.background);
                label.setText("Wrong username or password. You have " + '\n' + this.chance + " retry chance.");
                label.setBounds(80, 260, 1000, 20);
//                label.setFont(new Font("Times New Roman", Font.PLAIN, 20));
                label.setForeground(Color.RED);
                this.getContentPane().add(label);
                this.getContentPane().add(this.background);
                this.getContentPane().revalidate();
                this.getContentPane().repaint();
                this.chance--;

                if (this.chance < 0) {
//                    System.exit(0);
                    this.login.setEnabled(false);
                    this.login.removeMouseListener(this);
                    label.setText("Detect frequent unsafe manipulation");
                    label.setBounds(150, 260, 1000, 20);

                    Timer timer = new Timer(1000, new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            if (cur > 0) {
                                label.setText("Please retry it after " + LoginJFrame.this.cur + " seconds!");
                                label.setBounds(150, 260, 1000, 20);
                                LoginJFrame.this.cur--;
                            } else {
                                ((Timer)e.getSource()).stop();  // 停止计时器
                                login.setEnabled(true);
                                login.addMouseListener(LoginJFrame.this);  // 恢复监听器
                                label.setText("Please input your username and password again.");
                                label.setBounds(120, 260, 1000, 20);
                            }
                        }
                    });
                    timer.start();
                    this.chance = 3;
                    cur = 3;
                }


            }
        } else if (obj == this.register) {
            this.setVisible(false);
            new RegisterJFrame();
        }


    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }
}
