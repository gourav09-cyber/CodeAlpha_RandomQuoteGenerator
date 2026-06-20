import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;

public class main {
    

    private static final String[] quotes = {
        "\"The only way to do great work is to love what you do.\" <br><br>- Steve Jobs",
        "\"Life is what happens when you're busy making other plans.\" <br><br>- John Lennon",
        "\"Get busy living or get busy dying.\" <br><br>- Stephen King",
        "\"You only live once, but if you do it right, once is enough.\" <br><br>- Mae West",
        "\"In the end, it's not the years in your life that count. It's the life in your years.\" <br><br>- Abraham Lincoln"
    };

    public static void main(String[] args) {

        JFrame frame = new JFrame("Random Quote Generator");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(550, 300);
        frame.setLayout(new BorderLayout());
        frame.getContentPane().setBackground(new Color(245, 245, 245)); 


        JLabel quoteLabel = new JLabel("", SwingConstants.CENTER);
        quoteLabel.setFont(new Font("Serif", Font.ITALIC, 20));
        quoteLabel.setForeground(new Color(50, 50, 50));
        quoteLabel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30)); 
        

        setRandomQuote(quoteLabel);


        JButton newQuoteButton = new JButton("New Quote");
        newQuoteButton.setFont(new Font("Arial", Font.BOLD, 16));
        newQuoteButton.setFocusPainted(false);
        newQuoteButton.setBackground(Color.DARK_GRAY);
        newQuoteButton.setForeground(Color.WHITE);
        newQuoteButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        newQuoteButton.setOpaque(true);
        newQuoteButton.setBorderPainted(false);


        JPanel buttonPanel = new JPanel();
        buttonPanel.setBackground(new Color(245, 245, 245));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 20, 10));
        buttonPanel.add(newQuoteButton);


        newQuoteButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setRandomQuote(quoteLabel);
            }
        });


        frame.add(quoteLabel, BorderLayout.CENTER);
        frame.add(buttonPanel, BorderLayout.SOUTH);


        frame.setLocationRelativeTo(null); 
        frame.setVisible(true);
    }


    private static void setRandomQuote(JLabel label) {
        Random rand = new Random();
        int index = rand.nextInt(quotes.length);

        label.setText("<html><div style='text-align: center;'>" + quotes[index] + "</div></html>");
    }
}