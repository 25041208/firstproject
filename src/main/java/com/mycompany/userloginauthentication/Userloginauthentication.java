/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.userloginauthentication;

/**
 *
 * @author faith
 */
import java.util.Scanner;
import java.util.ArrayList;
public class Userloginauthentication {
   
        String name, surname, username;
      int age, pin;
      
      
    public Userloginauthentication(String name, String surname, String username, int age, int pin){
        this.name = name;
        this.surname = surname;
        this.username = username;
        this.age = age;
        this.pin = pin;
           username = name + age;
   }
    public String getusername(){
       return username;
   }
    public int getpin(){
        return pin;
    }
    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      ArrayList<Userloginauthentication> users = new ArrayList<>();
     
      
        System.out.println("====Create Profile====");
        System.out.println("Name: ");
       sc.nextLine();
        System.out.println("Surname: ");
        sc.nextLine();
        System.out.println("Age: ");
        sc.nextLine();
        System.out.println("Create pin: ");
        sc.nextLine();
     
        
        System.out.println("====Login====");
        System.out.println("Enter Username: ");
        String loginusername = sc.nextLine();
        System.out.println("Enter pin: ");
        int loginpin = sc.nextInt();
        sc.nextLine();
        
        boolean found = false;
        
       for (Userloginauthentication i : users){
           if (loginusername.equals(i.getusername()) && loginpin == i.getpin()){
               System.out.println("Access granted!");
              
               
           } 
              
           }
       found = true;
       if (!found){
           System.out.println("User not found.");
       }
    }
}

