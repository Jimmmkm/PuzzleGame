package ui;

import javax.swing.*;
import javax.swing.border.BevelBorder;
import java.awt.event.*;
import java.io.IOException;
import java.util.Random;

import static ui.LoginJFrame.readFile;

public class GameJFrame extends JFrame implements KeyListener, MouseListener, ActionListener {
    private int[][] data;
    private final int[][] win = new int[][]{
            {0, 15, 14, 13},
            {12, 11, 10, 9},
            {8, 7, 6, 5},
            {4, 3, 2, 1}
    };
    private int emptyX;
    private int emptyY;
    private final String path = "module2\\image\\Clorinde\\";
    private int count = 0;
    private final JMenuItem replay = new JMenuItem("Replay");
    private final JMenuItem relog = new JMenuItem("Relog");
    private final JMenuItem close = new JMenuItem("Exit");
    private final JMenuItem account = new JMenuItem("Account");
    private boolean test;

    private boolean ifWin(int[][] arr1, int[][] arr2) {
        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr1[0].length; j++) {
                if (arr1[i][j] != arr2[i][j]) {
                    return false;
                }
            }
        }
        return true;
    }

    public GameJFrame() {
        initInterface();
        initMenu();
        initData();
        initImage();

        this.setVisible(true);
    }

    private void initData() {
        if (LoginJFrame.accounts.get(LoginJFrame.currentUser).getProgress().equals("null")) {
            int[] arr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
            Random r = new Random();
            for (int i = 0; i < arr.length; i++) {
                int idx = r.nextInt(arr.length);
                int tmp = arr[i];
                arr[i] = arr[idx];
                arr[idx] = tmp;
            }
            String pattern = "";
            this.data = new int[4][4];
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == 0) {
                    this.emptyX = i / 4;
                    this.emptyY = i % 4;
                }
                this.data[i / 4][i % 4] = arr[i];
                pattern += this.data[i / 4][i % 4] + "-";
            }
            LoginJFrame.accounts.get(LoginJFrame.currentUser).setProgress(pattern.substring(0, pattern.length() - 1));
        } else {
            this.data = new int[4][4];
            String[] cur = LoginJFrame.accounts.get(LoginJFrame.currentUser).getProgress().split("-");
            for (int i = 0; i < cur.length; i++) {
                if (Integer.parseInt(cur[i]) == 0) {
                    this.emptyX = i / 4;
                    this.emptyY = i % 4;
                }
                this.data[i / 4][i % 4] = Integer.parseInt(cur[i]);
            }
        }
        System.out.println(LoginJFrame.accounts);
    }

    private void initImage() {
        this.getContentPane().removeAll();

        if (ifWin(this.data, this.win)) {
            JLabel winLabel = new JLabel(new ImageIcon("module2\\image\\victory.jpg"));
            winLabel.setBounds(203, 283, 197, 73);
            this.getContentPane().add(winLabel);
        }

        JLabel step = new JLabel("Step: " + count);
        step.setBounds(50, 30, 100, 20);
        this.getContentPane().add(step);

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                ImageIcon icon = new ImageIcon(path + this.data[i][j] + ".jpg");
                JLabel jLabel = new JLabel(icon);
                jLabel.setBounds(105 * j + 83, 105 * i + 124, 105, 105);
                jLabel.setBorder(new BevelBorder(BevelBorder.LOWERED));
                this.getContentPane().add(jLabel);
            }
        }

        ImageIcon bg = new ImageIcon("module2\\image\\background.jpg");
        JLabel background = new JLabel(bg);
        background.setBounds(40, 40, 508, 560);
        this.getContentPane().add(background);

        this.getContentPane().repaint();
    }

    private void initMenu() {
        JMenuBar jMenuBar = new JMenuBar();

        JMenu functionJMenu = new JMenu("Function");
        JMenu about = new JMenu("About");

        functionJMenu.add(replay);
        functionJMenu.add(relog);
        functionJMenu.add(close);

        about.add(account);

        replay.addActionListener(this);
        relog.addActionListener(this);
        close.addActionListener(this);
        account.addActionListener(this);

        jMenuBar.add(functionJMenu);
        jMenuBar.add(about);
        this.setJMenuBar(jMenuBar);


    }

    private void initInterface() {
        this.setSize(603, 680);

        this.setTitle("User: " + LoginJFrame.accounts.get(LoginJFrame.currentUser).getUsername());

        this.setAlwaysOnTop(true);

        this.setLocationRelativeTo(null);

        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        this.setLayout(null);

        this.addKeyListener(this);

        this.setResizable(false);


    }


    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (ifWin(this.data, this.win)) {
            return;
        }
        int code = e.getKeyCode();
        if (code == 65) {
            this.getContentPane().removeAll();
            ImageIcon as = new ImageIcon(path + "all.jpg");
            JLabel answer = new JLabel(as);
            answer.setBounds(83, 134, 420, 420);
            this.getContentPane().add(answer);


            ImageIcon bg = new ImageIcon("module2\\image\\background.jpg");
            JLabel background = new JLabel(bg);
            background.setBounds(40, 40, 508, 560);
            this.getContentPane().add(background);

            this.getContentPane().repaint();
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {
        if (ifWin(this.data, this.win)) {
            return;
        }

        int code = e.getKeyCode();
        if (code == 37) {
            System.out.println("left");
            if (this.emptyY == 3) {
                return;
            }
            count++;
            this.data[this.emptyX][this.emptyY] = this.data[this.emptyX][this.emptyY+1];
            this.data[this.emptyX][this.emptyY+1] = 0;
            this.emptyY++;
            String pattern = "";
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    pattern += this.data[i][j] + "-";
                }
            }
            LoginJFrame.accounts.get(LoginJFrame.currentUser).setProgress(pattern.substring(0, pattern.length() - 1));
            System.out.println(LoginJFrame.accounts);
            initImage();

        } else if (code == 38) {
            System.out.println("up");
            if (this.emptyX == 3) {
                return;
            }
            count++;
            this.data[this.emptyX][this.emptyY] = this.data[this.emptyX+1][this.emptyY];
            this.data[this.emptyX+1][this.emptyY] = 0;
            this.emptyX++;
            String pattern = "";
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    pattern += this.data[i][j] + "-";
                }
            }
            LoginJFrame.accounts.get(LoginJFrame.currentUser).setProgress(pattern.substring(0, pattern.length() - 1));
            System.out.println(LoginJFrame.accounts);
            initImage();

        } else if (code == 39) {
            System.out.println("right");
            if (this.emptyY == 0) {
                return;
            }
            count++;
            this.data[this.emptyX][this.emptyY] = this.data[this.emptyX][this.emptyY-1];
            this.data[this.emptyX][this.emptyY-1] = 0;
            this.emptyY--;
            String pattern = "";
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    pattern += this.data[i][j] + "-";
                }
            }
            LoginJFrame.accounts.get(LoginJFrame.currentUser).setProgress(pattern.substring(0, pattern.length() - 1));
            System.out.println(LoginJFrame.accounts);
            initImage();
        } else if (code == 40) {
            System.out.println("down");
            if (this.emptyX == 0) {
                return;
            }
            count++;
            this.data[this.emptyX][this.emptyY] = this.data[this.emptyX-1][this.emptyY];
            this.data[this.emptyX-1][this.emptyY] = 0;
            this.emptyX--;
            String pattern = "";
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    pattern += this.data[i][j] + "-";
                }
            }
            LoginJFrame.accounts.get(LoginJFrame.currentUser).setProgress(pattern.substring(0, pattern.length() - 1));
            System.out.println(LoginJFrame.accounts);
            initImage();
        } else if (code == 65) {
            initImage();
        } else if (code == 87) {
            this.data = new int[][]{
                    {0, 15, 14, 13},
                    {12, 11, 10, 9},
                    {8, 7, 6, 5},
                    {4, 3, 2, 1}
            };
            String pattern = "";
            for (int i = 0; i < 4; i++) {
                for (int j = 0; j < 4; j++) {
                    pattern += this.data[i][j] + "-";
                }
            }
            LoginJFrame.accounts.get(LoginJFrame.currentUser).setProgress(pattern.substring(0, pattern.length() - 1));
            System.out.println(LoginJFrame.accounts);
            initImage();
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        System.out.println("clicked");
    }

    @Override
    public void mousePressed(MouseEvent e) {
        System.out.println("pressed");
    }

    @Override
    public void mouseReleased(MouseEvent e) {
        System.out.println("released");
    }

    @Override
    public void mouseEntered(MouseEvent e) {
        System.out.println("entered");
    }

    @Override
    public void mouseExited(MouseEvent e) {
        System.out.println("exited");
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object obj = e.getSource();
        if (obj == this.replay) {
            System.out.println("replay");
            this.count = 0;
            int[] arr = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15};
            Random r = new Random();
            for (int i = 0; i < arr.length; i++) {
                int idx = r.nextInt(arr.length);
                int tmp = arr[i];
                arr[i] = arr[idx];
                arr[idx] = tmp;
            }
            String pattern = "";
            this.data = new int[4][4];
            for (int i = 0; i < arr.length; i++) {
                if (arr[i] == 0) {
                    this.emptyX = i / 4;
                    this.emptyY = i % 4;
                }
                this.data[i / 4][i % 4] = arr[i];
                pattern += this.data[i / 4][i % 4] + "-";
            }
            LoginJFrame.accounts.get(LoginJFrame.currentUser).setProgress(pattern.substring(0, pattern.length() - 1));
            initImage();

        } else if (obj == this.relog) {
//            System.out.println("relog in");
            this.setVisible(false);
            new LoginJFrame();
        } else if (obj == this.close) {
            System.exit(0);
        } else if (obj == this.account) {
//            System.out.println("account");
            JDialog jDialog = new JDialog();
            JLabel jLabel = new JLabel(new ImageIcon("module2\\image\\account.jpg"));
            jLabel.setBounds(0, 0, 864, 1245);
            jDialog.getContentPane().add(jLabel);
            jDialog.setSize(1300, 1300);
            jDialog.setAlwaysOnTop(true);
            jDialog.setLocationRelativeTo(null);

            jDialog.setModal(true);

            jDialog.setVisible(true);
        }
    }
}
