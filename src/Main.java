import java.util.Scanner;
import service.LibraryService;

public class Main {
    public static void main(String[] args){
        LibraryService service = new LibraryService();
        Scanner sc = new Scanner(System.in);
        while (true){
            System.out.println("\n1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Exit");
            System.out.println("Choose Option: ");

            int choice = sc.nextInt();

            switch (choice){
                case 1:
                    sc.nextLine();
                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();
                    System.out.print("Enter Quantity: ");
                    int quantity = sc.nextInt();
                    service.addBook(title, author,quantity);
                    break;
                case 2:
                    service.viewBooks();
                    break;
                case 3:
                    System.exit(0);
            }
        }
    }
}
