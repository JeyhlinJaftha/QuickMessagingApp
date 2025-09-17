# Quick Messaging App

## Overview
The Quick Messaging App is a **Java desktop application** that allows users to **send, store, or disregard messages**. Each message is uniquely identified with a **unique ID** and **SHA-256 hash** to ensure integrity. The app validates inputs such as recipient phone numbers and message length, and stores messages in **JSON format** for persistent storage.

This project demonstrates **GUI development**, **object-oriented programming**, **input validation**, **hashing**, and **JSON storage**.

---

## Features
- **Send Messages** – Validate recipient number and message length before sending.  
- **Store Messages** – Save messages to a local JSON file without sending.  
- **Disregard Messages** – Ignore messages without saving.  
- **Unique ID & Hash** – Each message is assigned a UUID and SHA-256 hash.  
- **Input Validation**:
  - Recipient number must be exactly 10 digits.  
  - Message length must be between 1 and 250 characters.  
- **GUI Interface** – User-friendly interface built with Java Swing.  
- **JSON Storage** – Messages are serialized and saved using the Gson library.  

---

## Technologies Used
- **Programming Language:** Java  
- **GUI Framework:** Swing  
- **Data Storage:** JSON (Gson library)  
- **Version Control:** Git & GitHub  

---

## Installation
1. **Clone the repository:**
```bash
git clone https://github.com/yourusername/QuickMessagingApp.git
Open the project in NetBeans or IntelliJ IDEA.

Add the Gson library to your project:

Download the latest Gson JAR.

In NetBeans: Right-click project → Properties → Libraries → Add JAR/Folder → Select gson-<version>.jar.

Run Main.java to launch the application.

Usage
Enter a recipient number (10 digits).
Type your message (1–250 characters).

Click:
Send – Saves the message and marks it as sent.
Store – Saves the message without sending.
Disregard – Ignores the message without saving.
Messages appear in the output area, showing content, ID, and action.

How It Works

-Message Creation: Each message is created with recipient, content, unique ID, and SHA-256 hash.
-JSON Storage: Messages are serialized and saved to messages.json using Gson.
-GUI: Java Swing provides a simple interface for sending, storing, or disregarding messages.
-Validation: Recipient number and message content are validated before saving.

Skills Demonstrated

GUI Development (Java Swing)
-Object-Oriented Programming
-Input Validation (phone number & message length)
-Unique ID & SHA-256 Hash Generation
-JSON Storage with Gson
-Version Control with Git & GitHub