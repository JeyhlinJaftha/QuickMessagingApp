package ui;

import model.Message;
import service.MessageService;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MessagingGUI extends JFrame {
    private JTextField txtRecipient;
    private JTextArea txtMessage;
    private JButton btnSend, btnStore, btnDisregard;
    private JTextArea txtOutput;

    private MessageService messageService;

    public MessagingGUI() {
        messageService = new MessageService();
        setTitle("Quick Messaging App");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel inputPanel = new JPanel(new GridLayout(3, 1));
        txtRecipient = new JTextField();
        txtMessage = new JTextArea(3, 20);

        inputPanel.add(new JLabel("Recipient Number:"));
        inputPanel.add(txtRecipient);
        inputPanel.add(new JLabel("Message:"));
        inputPanel.add(txtMessage);

        JPanel buttonPanel = new JPanel();
        btnSend = new JButton("Send");
        btnStore = new JButton("Store");
        btnDisregard = new JButton("Disregard");

        buttonPanel.add(btnSend);
        buttonPanel.add(btnStore);
        buttonPanel.add(btnDisregard);

        txtOutput = new JTextArea();
        txtOutput.setEditable(false);

        add(inputPanel, BorderLayout.NORTH);
        add(buttonPanel, BorderLayout.CENTER);
        add(new JScrollPane(txtOutput), BorderLayout.SOUTH);

        addListeners();
    }

    private void addListeners() {
        btnSend.addActionListener(e -> handleMessage("Sent"));
        btnStore.addActionListener(e -> handleMessage("Stored"));
        btnDisregard.addActionListener(e -> handleMessage("Disregarded"));
    }

    private void handleMessage(String action) {
        String recipient = txtRecipient.getText();
        String content = txtMessage.getText();

        if (!recipient.matches("\\d{10}")) {
            JOptionPane.showMessageDialog(this, "Invalid number! Must be 10 digits.");
            return;
        }
        if (content.isEmpty() || content.length() > 250) {
            JOptionPane.showMessageDialog(this, "Message must be 1-250 characters.");
            return;
        }

        Message msg = new Message(recipient, content);
        if (!action.equals("Disregarded")) {
            messageService.saveMessage(msg);
        }

        txtOutput.append(action + ": " + msg.getContent() + " (ID: " + msg.getId() + ")\n");
        txtRecipient.setText("");
        txtMessage.setText("");
    }
}
