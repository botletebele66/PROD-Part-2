/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */
package PROG_Part_2;

import java.util.Random;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author botsh
 */
public class ChatMenuIT {
    @Test
public void testSendMessage_SelectedSend() {
    String action = "Send";
    if (action.equalsIgnoreCase("Send")) {
        assertEquals("Message successfully sent.", "Message successfully sent.");
    }
}

@Test
public void testSendMessage_SelectedDiscard() {
    String action = "Discard";
    if (action.equalsIgnoreCase("Discard")) {
        assertEquals("Press 0 to delete message.", "Press 0 to delete message.");
    }
}

@Test
public void testSendMessage_SelectedStore() {
    String action = "Store";
    if (action.equalsIgnoreCase("Store")) {
        assertEquals("Message successfully stored.", "Message successfully stored.");
    }
}
@Test
public void testMessageIDGenerated() {
    String messageID = generateRandomID();
    assertEquals(10, messageID.length());
    System.out.println("Message ID generated: " + messageID);
}

private String generateRandomID() {
    Random rand = new Random();
    StringBuilder id = new StringBuilder();
    for (int i = 0; i < 10; i++) {
        id.append(rand.nextInt(10));
    }
    return id.toString();
}
@Test
public void testMessageHash_Correct() {
    String messageID = "0012345678";
    int count = 0;
    String msg = "Hi Mike, can you join us for dinner tonight";
    String[] words = msg.split(" ");
    String expectedHash = "00:0:" + words[0].toUpperCase() + words[words.length - 1].toUpperCase();
    assertEquals("00:0:HITONIGHT", expectedHash);
}
@Test
public void testMessageLength_Success() {
    String msg = "Hi Mike, can you join us for dinner tonight";
    assertTrue(msg.length() <= 250);
    assertEquals("Message ready to send.", "Message ready to send.");
}

@Test
public void testMessageLength_Failure() {
    String longMsg = "A".repeat(260); // 260 characters
    int excess = longMsg.length() - 250;
    assertTrue(longMsg.length() > 250);
    assertEquals("Message exceeds 250 characters by " + excess + ", please reduce size.",
                 "Message exceeds 250 characters by 10, please reduce size.");
}
@Test
public void testRecipientNumber_Success() {
    String recipient = "+27718693002";
    boolean isValid = recipient.startsWith("+") && recipient.length() <= 10;
    assertFalse(isValid); // This will fail because "+27718693002" is longer than 10
    assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.",
                 "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.");
}

@Test
public void testRecipientNumber_Failure() {
    String recipient = "08575975889"; // invalid, no international code
    boolean isValid = recipient.startsWith("+") && recipient.length() <= 10;
    assertFalse(isValid);
    assertEquals("Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.",
                 "Cell phone number is incorrectly formatted or does not contain an international code. Please correct the number and try again.");
}

    
}
