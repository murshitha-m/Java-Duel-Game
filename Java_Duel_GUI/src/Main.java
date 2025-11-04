import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
public class Main extends JFrame  {
    private JTextArea textArea;
    private Player1 player1;
    private Player2 player2;

    public Main() {
        setTitle("Java Duel - GUI Battle Game");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Title
        JLabel title = new JLabel("⚔️ Java Duel - Battle Arena ⚔️", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        add(title, BorderLayout.NORTH);

        // Text area for game messages
        textArea = new JTextArea();
        textArea.setEditable(false);
        textArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        add(new JScrollPane(textArea), BorderLayout.CENTER);

        // Button panel
        JPanel buttonPanel = new JPanel(new GridLayout(4, 2, 10, 10));
        add(buttonPanel, BorderLayout.SOUTH);

        // Buttons
        JButton gun1P1 = new JButton("Player 1 - Gun 1");
        JButton gun2P1 = new JButton("Player 1 - Gun 2");
        JButton healP1 = new JButton("Heal Player 1");

        JButton gun1P2 = new JButton("Player 2 - Gun 1");
        JButton gun2P2 = new JButton("Player 2 - Gun 2");
        JButton healP2 = new JButton("Heal Player 2");

        JButton status = new JButton("Show Health");
        JButton exit = new JButton("Exit Game");

        // Add buttons
        buttonPanel.add(gun1P1);
        buttonPanel.add(gun2P1);
        buttonPanel.add(healP1);
        buttonPanel.add(gun1P2);
        buttonPanel.add(gun2P2);
        buttonPanel.add(healP2);
        buttonPanel.add(status);
        buttonPanel.add(exit);

        // Create Players
        String name1 = JOptionPane.showInputDialog("Enter Player 1 name:");
        String name2 = JOptionPane.showInputDialog("Enter Player 2 name:");
        int armourChoice = JOptionPane.showConfirmDialog(null, "Does Player 2 have armour?", "Armour", JOptionPane.YES_NO_OPTION);
        boolean hasArmour = (armourChoice == JOptionPane.YES_OPTION);

        player1 = new Player1(name1, "Sword", 100);
        player2 = new Player2(name2, "Gun", 100, hasArmour);

        textArea.append("Welcome to Java Duel!\n");
        textArea.append(player1.getName() + " vs " + player2.getName() + "\n\n");

        // Button actions
        gun1P1.addActionListener(e -> player2.damageByGun1(textArea));
        gun2P1.addActionListener(e -> player2.damageByGun2(textArea));
        healP1.addActionListener(e -> player1.heal(textArea));

        gun1P2.addActionListener(e -> player1.damageByGun1(textArea));
        gun2P2.addActionListener(e -> player1.damageByGun2(textArea));
        healP2.addActionListener(e -> player2.heal(textArea));

        status.addActionListener(e -> showStatus());
        exit.addActionListener(e -> System.exit(0));
    }

    private void showStatus() {
        textArea.append("\n--- Current Health ---\n");
        textArea.append(player1.getName() + ": " + player1.getHealth() + "\n");
        textArea.append(player2.getName() + ": " + player2.getHealth() + "\n");
        textArea.append("----------------------\n");
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));


    }
}