/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class chatapp03 {
    
 private static boolean SendMessage(int string){
     return true;
 }
 private static boolean StoreMessage(int StoreMessage){
     return true;
 }
 private static boolean DisregardMessage(String disregardMessages){
     return true;
 }
 private static boolean returnTotalMessages(String totalMessages){
     return true;
 }
 private static boolean DisplayReport(String report){
     return true;
 }


    // MESSAGE ID TEST

    @Test
    void testMessageIDCorrect() {

        boolean result =
        Messages.checkMessageID("1234567890");

        assertTrue(result);

    }

    @Test
    void testMessageIDIncorrect() {

        boolean result =
        Messages.checkMessageID("123456789012");

        assertFalse(result);

    }


    // RECIPIENT TEST

    @Test
    void testRecipientCorrectFormat() {

        boolean result =
        Messages.checkRecipientCell(
        "+27718693002");

        assertTrue(result);

    }

    @Test
    void testRecipientIncorrectFormat() {

        boolean result =
        Messages.checkRecipientCell(
        "08966533");

        assertFalse(result);

    }


    // HASH TEST

    @Test
    void testHashCreated() {

        boolean result =
        Messages.createMessageHash(
        "0012345678",
        0,
        "Hi Mike can you join us for dinner tonight"
        );

        assertTrue(result);

    }


    // MESSAGE LENGTH TEST

    @Test
    void testMessageLengthCorrect() {

        boolean result =
        Messages.checkMessageLength(
        "Hi Mike can you join us for dinner tonight"
        );

        assertTrue(result);

    }

    @Test
    void testMessageLengthIncorrect() {

        boolean result =
        Messages.checkMessageLength(
        "A".repeat(260)
        );

        assertFalse(result);

    }


    // — SEND MESSAGE

    @Test
    void testSendMessage() {

        boolean result =
        Messages.sendMessage(1);

        assertTrue(result);

    }


    // — STORE MESSAGE

    @Test
    void testStoreMessage() {

        boolean result =
        Messages.storeMessage(3);

        assertTrue(result);

    }


    // — DISREGARD MESSAGE

    @Test
    void testDisregardMessage() {

        boolean result =
        Messages.disregardMessage(2);

        assertTrue(result);

    }


    //— TOTAL MESSAGE

    @Test
    void testReturnTotalMessages() {

        boolean result =
        Messages.returnTotalMessages(1);

        assertTrue(result);

    }


    //  — DISPLAY REPORT

    @Test
    void testDisplayReport() {

        boolean result =
        Messages.displayReport(
        "Stored Message");

        assertTrue(result);

    }

}
    
    

