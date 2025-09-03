
package Main;

import config.config;
import java.util.Scanner;

public class Main {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        config conf = new config();
        int option;
        boolean x = true;
        String responce;
        do{
        
            System.out.println("WELCOME TO MY SYSTEM!");
            System.out.println("1. Add");
            System.out.println("2. View");
            System.out.println("3. Update");
            System.out.println("4. Delete");
            System.out.println("5. Back");

            System.out.print("Choose an option: ");
            option = sc.nextInt();
            sc.nextLine();

            switch(option){

                case 1:

                    System.out.print("\nStudent First Name: ");
                    String fname = sc.nextLine();
                    System.out.print("Student Last Name: ");
                    String lname = sc.nextLine();
                    System.out.print("Student Email: ");
                    String email = sc.nextLine();
                    System.out.print("Student Status: ");
                    String status = sc.nextLine();

                    String sql = "INSERT INTO Student (s_fname, s_lname, s_email, s_status) VALUES (?, ?, ?, ?)";


                    conf.addRecord(sql, fname, lname, email, status);

                break;

                case 2:
                    String votersQuery = "SELECT * FROM Student";
                    String[] votersHeaders = {"ID", "First Name", "Last Name", "Email", "Status"};
                    String[] votersColumns = {"s_id", "s_fname", "s_lname", "s_email", "s_status"};


                    conf.viewRecords(votersQuery, votersHeaders, votersColumns);
                break;
                
                case 3:
                    System.out.print("\nEnter Student Id to update: ");
                    int Sid = sc.nextInt();
                    sc.nextLine();
                    
                    System.out.println("\nWhich do you want to update");
                    System.out.println("1. First Name");
                    System.out.println("2. Last Name");
                    System.out.println("3. Email");
                    System.out.println("4. Status");
                    System.out.println("5. All faild");
                    
                    System.out.print("Choose want to update: ");
                    int updateChoice = sc.nextInt();
                    sc.nextLine();
                    
                    String column = "";
                    switch(updateChoice){
                        case 1: column = "s_fname"; break;
                        case 2: column = "s_lname"; break;
                        case 3: column = "s_email"; break;
                        case 4: column = "s_status"; break;
                    }
                    
                    if(!column.isEmpty()){
                        System.out.print("\nEnter new value to update: ");
                        String newValue = sc.nextLine();
                        
                        String sqlUpdate = "UPDATE Student SET " + column + " = ? WHERE s_id = ?";
                        conf.updateRecord(sqlUpdate, newValue, Sid);
                    }else if(updateChoice == 5){
                        System.out.print("\nEnter new First Name: ");
                        String newFname = sc.nextLine();
                        System.out.print("Enter new Last Name: ");
                        String newLname = sc.nextLine();
                        System.out.print("Enter new Email: ");
                        String newEmail = sc.nextLine();
                        System.out.print("Enter new Status: ");
                        String newStatus = sc.nextLine();
                        
                        String sqlUpdate = "UPDATE Student SET s_fname = ?, s_lname = ?, s_email = ?, s_status = ? WHERE s_id = ?";
                        conf.updateRecord(sqlUpdate, newFname, newLname, newEmail, newStatus, Sid);
                        
                    }
                break;
                
                case 4:
                    System.out.print("\nEnter Student Id to Delete: ");
                    int Sidd = sc.nextInt();
                    sc.nextLine();
                    
                    String sqlDelete = "DELETE FROM Student WHERE s_id = ?";
                    conf.deleteRecord(sqlDelete, Sidd);
                    
                break;
                
                case 5:
                    x = false;
                break;
            }
            if(x){
                System.out.print("\nDo you want to continue: ");
                responce = sc.next();
            }else{
                responce = "yes";
                x = true;
            }
           
        }while(responce.equals("yes") || responce.equals("1"));
        
      
    }
    
}
