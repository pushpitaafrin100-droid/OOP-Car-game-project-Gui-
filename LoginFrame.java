
import javax.swing.*; // Java GUI তৈরির জন্য Swing লাইব্রেরি
import java.awt.*;    // Color, Font এবং Graphics ব্যবহারের জন্য

// LoginFrame নামে Class তৈরি করা হয়েছে এবং JFrame-এর বৈশিষ্ট্য নেওয়া হয়েছে
public class LoginFrame extends JFrame {

    JTextField usernameField;       // Username লেখার Text Field
    JPasswordField passwordField;   // Password লেখার Password Field

    // Constructor: Object তৈরি হলে স্বয়ংক্রিয়ভাবে চালু হয়
    public LoginFrame() {

        setTitle("Car Game Login"); // Window-এর নাম নির্ধারণ
        setSize(400, 350); // Window-এর Width 400 এবং Height 350 নির্ধারণ
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Window বন্ধ করলে Program বন্ধ হবে
        setResizable(false); // Window-এর Size পরিবর্তন বন্ধ
        setLocationRelativeTo(null); // Window-কে Screen-এর মাঝখানে রাখা

        // Window-এর ভিতরে Panel তৈরি
        JPanel panel = new JPanel();

        panel.setLayout(null); // নিজের ইচ্ছামতো Component-এর Position দেওয়া
        panel.setBackground(Color.DARK_GRAY); // Panel-এর Background গাঢ় ধূসর করা

        // Game-এর Title তৈরি
        JLabel title = new JLabel("CAR RACING GAME");

        title.setBounds(80, 25, 260, 35); // Title-এর Position ও Size নির্ধারণ
        title.setFont(new Font("Arial", Font.BOLD, 24)); // Font, Style ও Size নির্ধারণ
        title.setForeground(Color.YELLOW); // Title-এর লেখার রং হলুদ করা
        panel.add(title); // Title-কে Panel-এর ভিতরে যুক্ত করা

        // Username-এর Label তৈরি
        JLabel userLabel = new JLabel("Username:");

        userLabel.setBounds(50, 90, 100, 25); // Label-এর Position ও Size নির্ধারণ
        userLabel.setForeground(Color.WHITE); // Label-এর লেখার রং সাদা করা
        panel.add(userLabel); // Label-কে Panel-এ যুক্ত করা

        // Username লেখার Text Field তৈরি
        usernameField = new JTextField();

        usernameField.setBounds(150, 90, 180, 25); // Text Field-এর Position ও Size
        panel.add(usernameField); // Text Field-কে Panel-এ যুক্ত করা

        // Password-এর Label তৈরি
        JLabel passLabel = new JLabel("Password:");

        passLabel.setBounds(50, 135, 100, 25); // Label-এর Position ও Size নির্ধারণ
        passLabel.setForeground(Color.WHITE); // Label-এর লেখার রং সাদা করা
        panel.add(passLabel); // Label-কে Panel-এ যুক্ত করা

        // Password লেখার Field তৈরি
        passwordField = new JPasswordField();

        passwordField.setBounds(150, 135, 180, 25); // Password Field-এর Position ও Size
        panel.add(passwordField); // Password Field-কে Panel-এ যুক্ত করা

        // Login Button তৈরি
        JButton loginButton = new JButton("Login");

        loginButton.setBounds(50, 190, 130, 35); // Login Button-এর Position ও Size
        panel.add(loginButton); // Login Button-কে Panel-এ যুক্ত করা

        // Guest Button তৈরি
        JButton guestButton = new JButton("Play as Guest");

        guestButton.setBounds(200, 190, 150, 35); // Guest Button-এর Position ও Size
        panel.add(guestButton); // Guest Button-কে Panel-এ যুক্ত করা

        // Exit Button তৈরি
        JButton exitButton = new JButton("Exit");

        exitButton.setBounds(130, 245, 130, 35); // Exit Button-এর Position ও Size
        panel.add(exitButton); // Exit Button-কে Panel-এ যুক্ত করা

        // Login Button-এ Click করলে login() Method চালু হবে
        loginButton.addActionListener(e -> login());

        // Guest Button-এ Click করলে Game চালু হবে
        guestButton.addActionListener(e -> startGame());

        // Exit Button-এ Click করলে Program বন্ধ হবে
        exitButton.addActionListener(e -> System.exit(0));

        // Panel-কে JFrame-এর ভিতরে যুক্ত করা
        add(panel);

        // Login Window Screen-এ প্রদর্শন করা
        setVisible(true);
    }

    // Login পরীক্ষা করার Method
    public void login() {

        // Username Field থেকে Username সংগ্রহ করা
        String username = usernameField.getText();

        // Password Field থেকে Password সংগ্রহ করে String-এ রাখা
        String password =
                new String(passwordField.getPassword());

        // Username এবং Password সঠিক কি না পরীক্ষা করা
        if (username.equals("player") &&
            password.equals("1234")) {

            // Login সফল হলে Message Box দেখানো
            JOptionPane.showMessageDialog(
                    this,
                    "Login Successful!"
            );

            // Login সফল হলে Game চালু করা
            startGame();

        } else {

            // Username অথবা Password ভুল হলে Error Message দেখানো
            JOptionPane.showMessageDialog(
                    this,
                    "Invalid Username or Password!"
            );
        }
    }

    // Game চালু করার Method
    public void startGame() {

        // নতুন GameFrame তৈরি করে Game Window চালু করা
        new GameFrame();

        // Login Window বন্ধ করা
        dispose();
    }
}
