/**
 * 
 */
package com.bpi.JavaTraining;

/**
 * 
 */
public class Seatwork1 {

	/**
	 * @param args
	 */

    public static void main(String[] args) {
        // --- Book Example ---
        Book myBook = new Book();
        myBook.title = "Effective Java";
        myBook.author = "Joke Lang Rowling ";
        myBook.read();

        System.out.println(); // spacer

        // --- House Example ---
        House myHouse = new House();
        myHouse.address = "123 Ayala Ave., Makati City";
        myHouse.openDoor();

        System.out.println(); // spacer

        // --- Tree Example ---
        Tree myTree = new Tree();
        myTree.height = 2.5; // meters
        System.out.println("Initial tree height: " + myTree.height + "m");
        myTree.grow();
        myTree.grow();
        myTree.grow();        
    }
}

/* ======== Classes ========

class Book {
    public String author;
	String title; // attribute
    public void read() { // method
        System.out.println("Reading the book: " + title);
    }
}

class House {
    String address; // attribute
    public void openDoor() { // method
        System.out.println("Opening the door at: " + address);
    }
}

class Tree {
    double height; // attribute
    int day; // attribute
    public void grow() { // method
        height += 1.0;
        day += 1;
        System.out.println("The tree grew! New height: " + height + "m at Day " + day);
    }


}
*/