import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
       
        System.out.print("My poin test : ");

        int score = scanner.nextInt();

        if (score >=50) {
            System.out.println("Pass");
        }
            else {
                System.out.println("Fail");
            }
            
        }
    }

