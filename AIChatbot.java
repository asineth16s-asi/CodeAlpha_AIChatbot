import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

public class AIChatBot extends JFrame {
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    // Simple FAQ knowledge base (rule-based)
    private Map<String, String> faq;

    public AIChatBot() {
        setTitle("AI ChatBot");
        setSize(500, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();
        sendButton = new JButton("Send");

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        
        faq = new HashMap<>();
        faq.put("hello", "Hi there! How can I help you today?");
        faq.put("hi", "Hello! Nice to meet you.");
        faq.put("how are you", "I'm doing great, thanks for asking!");
        faq.put("hotel booking", "You can book rooms online or at the reception.");
        faq.put("payment options", "We accept credit cards, debit cards, and UPI.");
        faq.put("bye", "Goodbye! Have a great day!");

        
        sendButton.addActionListener(e -> processInput());
        inputField.addActionListener(e -> processInput());
    }

    private void processInput() {
        String userInput = inputField.getText().trim().toLowerCase();
        chatArea.append("You: " + userInput + "\n");

        String response = getResponse(userInput);
        chatArea.append("Bot: " + response + "\n\n");

        inputField.setText("");
    }

    
    private String getResponse(String input) {
        
        for (String key : faq.keySet()) {
            if (input.contains(key)) {
                return faq.get(key);
            }
        }

        
        if (input.contains("sad") || input.contains("bad")) {
            return "I'm sorry to hear that. Stay positive!";
        }
        if (input.contains("happy") || input.contains("good")) {
            return "That's wonderful! Keep smiling!";
        }

        
        return "I'm not sure about that. Could you rephrase?";
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            AIChatBot bot = new AIChatBot();
            bot.setVisible(true);
        });
    }
}