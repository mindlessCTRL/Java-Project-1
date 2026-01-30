import java.util.Scanner;

//Project 1
//Project1.java
//Written by: Marcus Lane
//Date: 9/17-22/2025

public class Project1
{
   public static void main(String[] args)
    {
       Scanner keyboard = new Scanner(System.in);
         
         String name;                                   //Student First and Lane name
         double studentID;                              //Student ID
         double training_cat_average;                    //Training category average
         double labs_cat_average;                        //Labs category average
         double projects_average;                        //Projects category average
         double Tests;                                   //Tests
         
         System.out.println("Greetings Faculty!");
         
         System.out.print("Enter student's first and last name:");
            name = keyboard.nextLine();
            
         System.out.print("Enter student's ID:");
            studentID = keyboard.nextInt();
            
         System.out.print("Enter Training's category average:");        //10%
            training_cat_average = keyboard.nextDouble();
            System.out.println(name + "'s" + " Training average is " + training_cat_average);
            
         System.out.print("Enter Lab's category average:");             //20%
            labs_cat_average = keyboard.nextDouble();
            System.out.println(name + "'s" + " Labs average is " + labs_cat_average);
            
         System.out.print("Enter Project's category average:");        //40%
            projects_average = keyboard.nextDouble();
            System.out.println(name + "'s" + " Projects average is " + projects_average);
            
         System.out.print("Enter Test's category average:");            //30%
            Tests = keyboard.nextDouble();
            System.out.println(name + "'s" + " Tests average is " + Tests);
            
                                                                         
         final double weightedAverage = (training_cat_average * 0.10) +    // Calculate weighted average
                                 (labs_cat_average * 0.20) +
                                 (projects_average * 0.40) +
                                 (Tests * 0.30); 
                     
         System.out.println("Student " + name + " (ID: " + studentID + ") has a weighted average of " + weightedAverage);
         
         System.out.println("Thank you Faculty for using my program!!");
         
         
     }
 }
            
      
      
      
