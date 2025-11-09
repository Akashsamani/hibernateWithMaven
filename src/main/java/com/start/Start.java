package com.start;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.Buffer;

public class Start {
    public static void main(String[] args) throws IOException {

        System.out.println("Wellcome to Student mang:");
        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
        while (true){
            System.out.println("Press 1 to add student");
            System.out.println("Press 2 to Delete student");
            System.out.println("Press 3 to dispaly student");
            System.out.println("Press 4 to exit");
            int c= Integer.parseInt(br.readLine());

            if (c==1){
                System.out.println("Enter username : ");
                String name= br.readLine();
                System.out.println("Enter your phone no : ");
                String phone= br.readLine();
                System.out.println("Enter you city : ");
                String city= br.readLine();

                //create student obj  to store student
                Student st= new Student(name,phone,city);
                boolean answer= StudentDao.insertStudentToDB(st);
                if (answer){
                    System.out.println("Student added successfully...");
                }else {
                    System.out.println("Something went worng...");
                }
                System.out.println(st);

            } else if (c==2) {

            } else if (c==3) {

            } else if (c==4)  {
                break;
            }
            else {

            }
        }
        System.out.println("Thank you my using  App");
    }
}
