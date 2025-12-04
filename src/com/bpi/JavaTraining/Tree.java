/**
 * 
 */
package com.bpi.JavaTraining;

/**
 * 
 */
public class Tree {
    double height; // attribute
    int day; // attribute
    
    public void grow() { // method
        height += 1.0;
        day += 1;
        System.out.println("The tree grew! New height: " + height + "m at Day " + day);
    }
}
