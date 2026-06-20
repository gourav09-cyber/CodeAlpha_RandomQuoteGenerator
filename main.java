import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class main {
    
    // Array of Quotes (Aap isme aur bhi quotes add kar sakte hain)
    private static final String[] quotes = {
        "\"The only way to do great work is to love what you do.\" <br><br>- Steve Jobs",
        "\"Life is what happens when you're busy making other plans.\" <br><br>- John Lennon",
        "\"Get busy living or get busy dying.\" <br><br>- Stephen King",
        "\"You only live once, but if you do it right, once is enough.\" <br><br>- Mae West",
        "\"In the end, it's not the years in your life that count. It's the life in your years.\" <br><br>- Abraham Lincoln"
    };

    public static void main(String[] args) {
        // 1. Main Window (Frame) Setup
        JFrame frame = new JFrame("Random Quote Generator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(550, 300);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(new Color(245, 245, 245)); // Light Gray Background

        // 2. Quote Display Label Setup
        JLabel quoteLabel = new JLabel("", SwingConstants.CENTER);
        quoteLabel.setFont(new Font("Serif", Font.ITALIC, 20));
        quoteLabel.setForeground(new Color(50, 50, 50));
        quoteLabel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30)); // Padding
        
        // Initial random quote dikhane ke liye logic
        setRandomQuote(quoteLabel);

        // 3. New Quote Button Setup
        JButton newQuoteButton = new JButton("New Quote");
        newQuoteButton.setFont(new Font("Arial", Font.BOLD, 16));
        newQuoteButton.setFocusPainted(false);
        newQuoteButton.setBackground(Color.DARK_GRAY);
        newQuoteButton.setForeground(Color.WHITE);
        newQuoteButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        newQuoteButton.setOpaque(true);
        newQuoteButton.setBorderPainted(false);

        // Button ke liye ek panel taaki uski padding achhi dikhe
        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 245, 245));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
        buttonPanel.add(newQuoteButton);

        // 4. Button Click Action (Logic)
        newQuoteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setRandomQuote(quoteLabel);
            }
        });

        // 5. Add items to Frame
        frame.add(quoteLabel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);

        // Screen ke center mein display karein aur show karein
        frame.setLocationRelativeTo(null); 
        frame.setVisible(true);
    }

    // Helper method to set a random quote
    private static void setRandomQuote(JLabel label) {
        Random rand = new Random();
        int index = rand.nextInt(quotes.length);
        // HTML formatting use ki hai taaki text center align ho sake
        label.setText("<html><div style='text-align: center;'>" + quotes[index] + "</div></html>");
    }
}