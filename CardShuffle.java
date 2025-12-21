/*  Name : Sarthak Vijay Fatale
    Batch : S2 | Roll No : 39 | Div : SYCSE-A
    AIM :  Java program on arrays
 */

import java.util.Random;

public class CardShuffle {
    public static void main(String[] args) {
        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] faces = {"Ace", "2", "3", "4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};

        String[] deck = new String[52];
        int index = 0;

        // Create deck
        for (String suit : suits) {
            for (String face : faces) {
                deck[index++] = face + " of " + suit;
            }
        }

        // Shuffle the deck using Fisher–Yates algorithm
        Random rand = new Random();
        for (int i = 0; i < deck.length; i++) {
            int j = rand.nextInt(52);
            String temp = deck[i];
            deck[i] = deck[j];
            deck[j] = temp;
        }

        // Deal first 5 cards
        System.out.println("Shuffled deck – First 5 cards dealt:\n");
        for (int i = 0; i < 5; i++) {
            System.out.println(deck[i]);
        }
    }
}


/* 
   ==========================================================  Output ========================================================== 
  
Shuffled deck – First 5 cards dealt:

7 of Hearts
King of Clubs
2 of Spades
Ace of Diamonds
10 of Hearts
   
*/