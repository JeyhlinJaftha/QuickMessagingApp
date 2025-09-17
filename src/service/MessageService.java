package service;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import model.Message;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class MessageService {
    private final String filePath = "messages.json";
    private final Gson gson = new Gson();
    private List<Message> messages;

    public MessageService() {
        messages = loadMessages();
    }

    private List<Message> loadMessages() {
        try (Reader reader = new FileReader(filePath)) {
            Type listType = new TypeToken<ArrayList<Message>>() {}.getType();
            List<Message> msgs = gson.fromJson(reader, listType);
            return msgs != null ? msgs : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    public void saveMessage(Message message) {
        messages.add(message);
        saveToFile();
    }

    public void saveToFile() {
        try (Writer writer = new FileWriter(filePath)) {
            gson.toJson(messages, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<Message> getMessages() {
        return messages;
    }
}
