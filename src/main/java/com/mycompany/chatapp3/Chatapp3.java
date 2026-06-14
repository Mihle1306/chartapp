/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.chatapp3;

/**
 *
 * @author Student
 */




import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;



 public class Chatapp3 {


    /**
     * @param args the command line arguments
     */
    // ================= MESSAGE CLASS =================

    static class Message {

        private static boolean displayReport() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }

         private static void displaySenderRecipients() {
             throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
         }

         private static void displayLongestMessage() {
             throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
         }

         private static void searchByID() {
             throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
         }

         private static void searchByRecipient() {
             throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
         }

         private static void deleteByHash() {
             throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
         }

         private static void genarateReport() {
             throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
         }

        private String messageID;
        private String recipient;
        private String messageText;
        private int messageNumber;
        private String messageHash;

        private static ArrayList<Message> sentMessages =
                new ArrayList<>();
        private static ArrayList<Message> storedMessage =
                new ArrayList<>();
        private static ArrayList<Message> disregardedMessages =
                new ArrayList<>();
        private static ArrayList<Message> messageHashes =
                new ArrayList<>();
        private static ArrayList<Message>messageIDs =
                new ArrayList<>();
        private static int totalMessages = 0;

        // Constructor
        public Message(String recipient,
                       String messageText,
                       int messageNumber) {

            this.messageID = generateMessageID();
            this.recipient = recipient;
            this.messageText = messageText;
            this.messageNumber = messageNumber;
            this.messageHash = createMessageHash();
        }

        // Generate random 10 digit ID
        private String generateMessageID() {

            Random random = new Random();

            long number =
                    1000000000L +
                    (long)(random.nextDouble()
                    * 9000000000L);

            return String.valueOf(number);
        }

        // Getters
        public String getMessageID() {
            return messageID;
        }

        public String getRecipient() {
            return recipient;
        }

        public String getMessageText() {
            return messageText;
        }

        public String getMessageHash() {
            return messageHash;
        }

        // Check Message ID
        public boolean checkMessageID() {

            return messageID.length() <= 10;
        }

        // Check recipient number
        public String checkRecipientCell() {

            if (recipient.startsWith("+27")
                    && recipient.length() <= 13) {

                return "Cell phone number successfully captured.";

            } else {

                return "Cell phone number is incorrectly formatted "
                        + "or does not contain an international code. "
                        + "Please correct the number and try again.";
            }
        }

        // Check message length
        public String checkMessageLength() {

            if (messageText.length() <= 250) {

                return "Message ready to send.";

            } else {

                int excess =
                        messageText.length() - 250;

                return "Message exceeds 250 characters by "
                        + excess
                        + ", please reduce the size.";
            }
        }

        // Create hash
        public String createMessageHash() {

            String firstTwo =
                    messageID.substring(0, 2);

            String[] words =
                    messageText.split(" ");

            String firstWord =
                    words[0];

            String lastWord =
                    words[words.length - 1];

            return (firstTwo
                    + ":"
                    + messageNumber
                    + ":"
                    + firstWord
                    + lastWord).toUpperCase();
        }

        // Send / Store / Disregard
        public String SentMessage(int option) {
       
            switch (option) {

                case 1:

                    sentMessages.add(this);
                    totalMessages++;

                    return "Message successfully sent.";

                case 2:
                     disregardedMessages.add(this);
                    return "Message disregarded.";

                case 3:
                    
                    storeMessage();

                    return "Message successfully stored.";

                default:

                    return "Invalid option.";
            }
        }

        // Print messages
        public static String printMessages() {

            String output = "";

            for (Message msg : sentMessages) {

                output +=
                        "Message ID: "
                        + msg.getMessageID()
                        + "\n";

                output +=
                        "Message Hash: "
                        + msg.getMessageHash()
                        + "\n";

                output +=
                        "Recipient: "
                        + msg.getRecipient()
                        + "\n";

                output +=
                        "Message: "
                        + msg.getMessageText()
                        + "\n\n";
            }

            return output;
        }

        // Return total messages
        public static int returnTotalMessages() {

            return totalMessages;
        }

        // Store message in JSON
        public void storeMessage() {

            try {

                FileWriter writer =
                        new FileWriter("messages.json", true);

                writer.write("{\n");

                writer.write("\"MessageID\":\""
                        + messageID
                        + "\",\n");

                writer.write("\"Recipient\":\""
                        + recipient
                        + "\",\n");

                writer.write("\"Message\":\""
                        + messageText
                        + "\",\n");

                writer.write("\"Hash\":\""
                        + messageHash
                        + "\"\n");

                writer.write("}\n");

                writer.close();
                
                

            } catch (IOException e) {

                System.out.println("Error storing message.");
            }
        
    
        }
public static void storedMessageMenu(){
    Scanner inputUser = new Scanner(System.in);
    int choice;
    do{
        System.out.println("\nSOTRD MESSAGE");
        System.out.println("1. Display sender and recipient");
        System.out.println("2.Longest stored message");
        System.out.println("3. Search by message ID");
        System.out.println("4. Search by recipient");
        System.out.println("5.Delete by Hash");
        System.out.println("6. Genarate report");
        System.out.println("0.Back");
        choice = inputUser.nextInt();
        switch (choice){
            case 1 :
                displaySenderRecipients();
                break;
            case 2 :
                    displayLongestMessage();
                    break;
            case 3 :
                searchByID();
                break;
            case 4 :
                searchByRecipient();
                break;
            case 5:
                deleteByHash();
                break;
            case 6:
                    genarateReport();
                    break;
        }
    
    }while(choice !=0);

    }

    
 
     private int getMessage() {
            throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
        }
    }
          public static String displayReport(Iterable<Message> storedMessage) {

    String report = "";

    for (Message msg : storedMessage) {

        report +=
                "\nRecipient: "
                + msg.getRecipient()

                + "\nMessage: "
                + msg.getMessageText()

                + "\n";
    }

    return report;
}
          public static String longestStoredMessage(){
             if(storedMessages.isEmpty()){return"No stored messages."; 
          }
             Message longest = storedMessages.get(0);
        Iterable<Message> storedMessages = null;
             for(Message m : storedMessages){
                 if(m.getMessageHash().length()>longest.getMessage()){
                     longest = m;
                 }
             }
             return longest.getMessageHash();
          }
           public static String searchMessageID(String id){
        Iterable<Message> storedMessages = null;
               for(Message m : storedMessages){
                   if(m.getMessageID().equals(id)){
                       return"Recipient:"
                               +m.getRecipient()
                               +"\nMessage:"
                               +m.getMessage();
                               
                   }
               }
               return "Message not found.";
           }          
                  public static String searchRecipient(String recipient){
                      String result = "";
        Iterable<Message> storedMessages = null;
                      for(Message m : storedMessages){
                          if(m.getRecipient().equals(recipient)){
                              result += m.getMessage()+"\n";
                          }
                      }
                                     return result;
                  }
                  public static String deleteMessage(String hash){
                      for(int i =0;i<storedMessages.size();i++){
                          if(storedMessages.get(i).getMessageHash().equals(hash)){
                              storedMessages.remove(i);
                              String deleted = null;
                              return"Message:\""+deleted+"\"succesfully deleted.";
                              
                          }
                      }
                      return"Message not found";
                  }
                  
                  
    // ================= MAIN METHOD =================

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("Welcome to QuickChat.");

        System.out.print("Enter number of messages: ");
        int numMessages = input.nextInt();
        input.nextLine();

        while (true) {

            System.out.println("\n1. Send Messages");
            System.out.println("2. Show recently sent messages");
            System.out.println("3. Quit");
            System.out.println("choose ption");
      
            int choice = input.nextInt();
            input.nextLine();

            switch (choice) {

                case 1:

                    for (int i = 0; i < numMessages; i++) {

                        System.out.println("\nMessage "
                                + (i + 1));

                        System.out.print("Enter recipient: ");
                        String recipient =
                                input.nextLine();

                        System.out.print("Enter message: ");
                        String text =
                                input.nextLine();

                        Message msg =
                                new Message(
                                        recipient,
                                        text,
                                        i);

                        // Check recipient
                        System.out.println(
                                msg.checkRecipientCell());

                        // Check message length
                        System.out.println(
                                msg.checkMessageLength());

                        // Display Message ID
                        System.out.println(
                                "Message ID generated: "
                                + msg.getMessageID());

                        // Display Hash
                        System.out.println(
                                "Message Hash: "
                                + msg.getMessageHash());

                        // Options
                        System.out.println("\n1. Send Message");
                        System.out.println("2. Disregard Message");
                        System.out.println("3. Store Message");
                        System.out.println("4. quit");
             
                        int option =
                                input.nextInt();

                        input.nextLine();

                        System.out.println(
                                msg.SentMessage(option));

                        // Show full details if sent
                        if (option == 1) {

                            System.out.println(
                                    "\nFULL MESSAGE DETAILS");

                            System.out.println(
                                    "Message ID: "
                                    + msg.getMessageID());

                            System.out.println(
                                    "Message Hash: "
                                    + msg.getMessageHash());

                            System.out.println(
                                    "Recipient: "
                                    + msg.getRecipient());

                            System.out.println(
                                    "Message: "
                                    + msg.getMessageText());
                        }
                    }

                    break;

                case 2:

                    System.out.println("Coming Soon.");
                    break;

                case 3:

                    System.out.println(
                            "\nTotal messages sent: "
                            + Message.returnTotalMessages());

                    System.out.println("Goodbye!");

                    System.exit(0);

                default:

                    System.out.println("Invalid option.");
                    
                case 4:
                    System.out.println(Message.displayReport());
                    
                    
                    break;
            }
        }
    }
 }
