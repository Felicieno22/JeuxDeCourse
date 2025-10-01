// package com.racing.client;

// import javax.swing.*;

// public class Main {
 
//     public static void main(String[] args) {
//         JFrame frame = new JFrame("Course Maivana - Cedy / Feli");
//         frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
//         frame.setSize(Settings.W_WIDTH, Settings.W_HEIGHT);

//         GameHelper gameHelper = new GameHelper();
//         frame.add(gameHelper.getPanel());
//         frame.setVisible(true);
//     }
// }


package com.racing.client;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Course Maivana - Cedy / Feli");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(Settings.W_WIDTH, Settings.W_HEIGHT);
        
        JLabel titleLabel = new JLabel("Choisissez votre rôle");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        titleLabel.setHorizontalAlignment(SwingConstants.CENTER);
        frame.add(titleLabel, BorderLayout.NORTH);

        JPanel menuPanel = new JPanel();
        menuPanel.setLayout(new GridLayout(2, 1));

        JButton joueurButton = new JButton("Joueur");
        joueurButton.setFont(new Font("Arial", Font.PLAIN, 14));
        joueurButton.setPreferredSize(new Dimension(150, 50));
        joueurButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                startGameAsPlayer();
            }
        });
        menuPanel.add(joueurButton);

        JButton spectateurButton = new JButton("Spectateur");
        spectateurButton.setFont(new Font("Arial", Font.PLAIN, 14));
        spectateurButton.setPreferredSize(new Dimension(150, 50));
        spectateurButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                startGameAsSpectator();
            }
        });
        menuPanel.add(spectateurButton);

        frame.add(menuPanel, BorderLayout.CENTER);
        frame.setVisible(true);
    }

    private static void startGameAsPlayer() {
        JFrame gameFrame = new JFrame("Course Maivana - Joueur");
        gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gameFrame.setSize(Settings.W_WIDTH, Settings.W_HEIGHT);

        GameHelper gameHelper = new GameHelper();
        gameFrame.add(gameHelper.getPanel());
        gameFrame.setVisible(true);
    }

    private static void startGameAsSpectator() {
        JFrame gameFrame = new JFrame("Course Maivana - Spectateur");
        gameFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        gameFrame.setSize(Settings.W_WIDTH, Settings.W_HEIGHT);

        GameHelper gameHelper = new GameHelper();
        gameFrame.add(gameHelper.getPanel());
        gameFrame.setVisible(true);
    }
}

