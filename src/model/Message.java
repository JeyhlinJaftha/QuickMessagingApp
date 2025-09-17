
package model;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

public class Message {
    private String id;
    private String recipientNumber;
    private String content;
    private String hash;

    public Message(String recipientNumber, String content) {
        this.id = UUID.randomUUID().toString(); // Unique ID
        this.recipientNumber = recipientNumber;
        this.content = content;
        this.hash = generateHash();
    }

    private String generateHash() {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            String text = id + recipientNumber + content;
            byte[] hashBytes = md.digest(text.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : hashBytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    // Getters
    public String getId() { return id; }
    public String getRecipientNumber() { return recipientNumber; }
    public String getContent() { return content; }
    public String getHash() { return hash; }
}
