import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

public class StartMenu {

    JFrame frame = new JFrame("Kuromi Match");
    JPanel panel = new JPanel();
    JButton startButton = new JButton("Game Kuromi");
    JButton startButton2 = new JButton("Game Math");
    JButton quitButton = new JButton("Quit");

    public StartMenu() {
        frame.setLayout(new BorderLayout());
        frame.setSize(300, 150);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panel.setLayout(new GridLayout(3, 1, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        startButton.setFont(new Font("Arial", Font.PLAIN, 16));
        startButton2.setFont(new Font("Arial", Font.PLAIN, 16));
        quitButton.setFont(new Font("Arial", Font.PLAIN, 16));

        // กด Start → เปิด GamePanel
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose(); // ปิดเมนู
                new MatchPicture("kuromi"); // เปิดเกม
            }
        });

        // กด Start → เปิด GamePanel
        startButton2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose(); // ปิดเมนู
                new MatchPicture("math"); // เปิดเกม
            }
        });

        // กด Quit → ปิดโปรแกรม
        quitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                frame.dispose();
                System.exit(0);
            }
        });

        panel.add(startButton);
        panel.add(startButton2);
        panel.add(quitButton);

        frame.add(panel, BorderLayout.CENTER);
        frame.setVisible(true);
    }
}
