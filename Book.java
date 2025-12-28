import java.util.ArrayList;
import java.util.Scanner;

public class Book {

    String bookId;
    String title;
    String author;
    String genre;
    int quantity;

    public Book(String bookId, String title, String author, String genre, int quantity) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.quantity = quantity;
    }

    public String toString() {
        return "BookID: " + bookId + ", Title: " + title + ", Author: " + author + ", Genre: " + genre + ", Quantity: " + quantity;
    }

    static ArrayList<Book> books = new ArrayList<>();
    static ArrayList<Member> members = new ArrayList<>();
    static ArrayList<IssuedBook> issuedBookIds = new ArrayList<>();


    public static void main(String[] args) {
        String username = "admin";
        String password = "CMJD111";

        Scanner input = new Scanner(System.in);

        System.out.print("User Name: ");
        String enteredUsername = input.next();

        System.out.print("Password: ");
        String enteredPassword = input.next();

        if (enteredUsername.equals(username) && enteredPassword.equals(password)) {
            System.out.println("Login Successful!");
            homepage();
        } else {
            System.out.println("Invalid Credentials. Try again.");
        }
    }

    public static void homepage() {
        Scanner input = new Scanner(System.in);
        int choice;


        while (true) {
            System.out.println("\n============== Home Page ====================");
            System.out.println("1. Manage Books");
            System.out.println("2. Manage Members");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. View Report");
            System.out.println("6. Exit System");
            System.out.print("Select an Option (1-6): ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    manageBook();
                    break;
                case 2:
                    manageMember();
                    break;
                case 3:
                    issueBook(input);
                    break;
                case 4:
                    returnBook(input);
                    break;
                case 5:
                    viewReport();
                    break;
                case 6:
                    System.out.println("Exiting System...");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice! Please select a number from 1 to 6.");
                    break;
            }
        }
    }

    // ======Book management ====== //

    public static void manageBook() {
        Scanner input = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n============= Manage Books ====================");
            System.out.println("1. Add Book");
            System.out.println("2. Update Book");
            System.out.println("3. Delete Book");
            System.out.println("4. Search Book");
            System.out.println("5. View All Books");
            System.out.println("6. Back To Home Page");
            System.out.print("Select an Option (1-6): ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    addBook(input);
                    break;
                case 2:
                    updateBook(input);
                    break;
                case 3:
                    deleteBook(input);
                    break;
                case 4:
                    searchBook(input);
                    break;
                case 5:
                    viewAllBooks();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice! Please select a valid option.");
            }
        }
    }

    public static void addBook(Scanner input) {
        System.out.print("Enter Book ID: ");
        String bookId = input.nextLine();

        for (Book book : books) {
            if (book.bookId.equals(bookId)) {
                System.out.println("Book ID already exists! Please enter a new Book ID.");
                return;
            }
        }

        System.out.print("Enter Book Title: ");
        String title = input.nextLine();

        System.out.print("Enter Author: ");
        String author = input.nextLine();

        System.out.print("Enter Genre: ");
        String genre = input.nextLine();

        System.out.print("Enter Quantity: ");
        int quantity = input.nextInt();

        books.add(new Book(bookId, title, author, genre, quantity));
        System.out.println("Book added successfully!");
    }

    public static void updateBook(Scanner input) {
        System.out.print("Enter Book ID to Update: ");
        String bookId = input.nextLine();

        for (Book book : books) {
            if (book.bookId.equals(bookId)) {
                System.out.print("Enter New Title: ");
                book.title = input.nextLine();

                System.out.print("Enter New Author: ");
                book.author = input.nextLine();

                System.out.print("Enter New Genre: ");
                book.genre = input.nextLine();

                System.out.print("Enter New Quantity: ");
                book.quantity = input.nextInt();

                System.out.println("Book updated successfully!");
                return;
            }
        }
        System.out.println("Book not found!");
    }

    public static void deleteBook(Scanner input) {
        System.out.print("Enter Book ID to Delete: ");
        String bookId = input.nextLine();

        for (Book book : books) {
            if (book.bookId.equals(bookId)) {
                books.remove(book);
                System.out.println("Book deleted successfully!");
                return;
            }
        }
        System.out.println("Book not found!");
    }

    public static void searchBook(Scanner input) {
        System.out.print("Enter Book ID to Search: ");
        String bookId = input.nextLine();

        for (Book book : books) {
            if (book.bookId.equals(bookId)) {
                System.out.println("Book found: " + book);
                return;
            }
        }
        System.out.println("Book not found!");
    }

    public static void viewAllBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available!");
        } else {
            System.out.println("All Books:");
            for (Book book : books) {
                System.out.println(book);
            }
        }
    }

    // ======= Member management ====== //

    public static void manageMember() {
        Scanner input = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("\n=============== Manage Members ====================");
            System.out.println("1. Add Member");
            System.out.println("2. Update Member");
            System.out.println("3. Delete Member");
            System.out.println("4. Search Member");
            System.out.println("5. View All Members");
            System.out.println("6. Back To Home Page");
            System.out.print("Select an Option (1-6): ");
            choice = input.nextInt();
            input.nextLine();

            switch (choice) {
                case 1:
                    addMember(input);
                    break;
                case 2:
                    updateMember(input);
                    break;
                case 3:
                    deleteMember(input);
                    break;
                case 4:
                    searchMember(input);
                    break;
                case 5:
                    viewAllMembers();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice! Please select a valid option.");
                    break;
            }
        }
    }

    public static void addMember(Scanner input) {
        System.out.print("Enter Member ID: ");
        String memberId = input.nextLine();

        for (Member member : members) {
            if (member.memberId.equals(memberId)) {
                System.out.println("Member ID already exists!");
                return;
            }
        }

        System.out.print("Enter Name: ");
        String name = input.nextLine();

        System.out.print("Enter Email: ");
        String email = input.nextLine();

        System.out.print("Enter Phone Number: ");
        String phoneNumber = input.nextLine();

        members.add(new Member(memberId, name, email, phoneNumber));
        System.out.println("Member added successfully!");
    }

    public static void updateMember(Scanner input) {
        System.out.print("Enter Member ID to Update: ");
        String memberId = input.nextLine();

        for (Member member : members) {
            if (member.memberId.equals(memberId)) {
                System.out.print("Enter New Name: ");
                member.name = input.nextLine();

                System.out.print("Enter New Email: ");
                member.email = input.nextLine();

                System.out.print("Enter New Phone Number: ");
                member.phoneNumber = input.nextLine();

                System.out.println("Member updated successfully!");
                return;
            }
        }
        System.out.println("Member not found!");
    }

    public static void deleteMember(Scanner input) {
        System.out.print("Enter Member ID to Delete: ");
        String memberId = input.nextLine();

        for (Member member : members) {
            if (member.memberId.equals(memberId)) {
                members.remove(member);
                System.out.println("Member deleted successfully!");
                return;
            }
        }
        System.out.println("Member not found!");
    }

    public static void searchMember(Scanner input) {
        System.out.print("Enter Member ID to Search: ");
        String memberId = input.nextLine();

        for (Member member : members) {
            if (member.memberId.equals(memberId)) {
                System.out.println("Member found: " + member);
                return;
            }
        }
        System.out.println("Member not found!");
    }

    public static void viewAllMembers() {
        if (members.isEmpty()) {
            System.out.println("No members available!");
        } else {
            System.out.println("All Members:");
            for (Member member : members) {
                System.out.println(member);
            }
        }
    }

    // ======= Issue a book ====== //

    public static void issueBook(Scanner input) {
        System.out.print("Enter Member ID: ");
        String memberId = input.nextLine();
    
        boolean memberFound = false;
    
        for (Member member : members) {
            if (member.memberId.equals(memberId)) {
                memberFound = true;
    
                System.out.print("Enter Book ID to Issue: ");
                String bookId = input.nextLine();
    
                boolean bookFound = false;
    
                for (Book book : books) {
                    if (book.bookId.equals(bookId)) {
                        bookFound = true;
                        
                        
                        System.out.print("Enter Due Date (e.g., 2025-05-15): ");
                        String dueDate = input.nextLine();    
                       
                        book.quantity--;

                        IssuedBook issued = new IssuedBook(bookId, memberId, dueDate);
                        issuedBookIds.add(issued);
                        for (Member m : members) {
                            if (m.memberId.equals(memberId)) {
                               m.issuedBookIds.add(bookId);
                            }
                        }
                        
                        System.out.println("Book issued successfully!");                      
                            
                    }
                }
                if (!bookFound) {
                    System.out.println("Book not found!");
                }
                return;
            }
        }
        if (!memberFound) {
            System.out.println("Member not found!");
        }
    }

    // ======= Return a book ====== //

    public static void returnBook(Scanner input) {
        System.out.print("Enter Member ID to Return Book: ");
        String memberId = input.nextLine();
    
        boolean memberFound = false;
    
        for (Member member : members) {
            if (member.memberId.equals(memberId)) {
                memberFound = true;
    
                System.out.print("Enter Book ID to Return: ");
                String bookId = input.nextLine();
    
                boolean bookFound = false;
    
                for (Book book : books) {
                    if (book.bookId.equals(bookId)) {
                        bookFound = true;
    
                        book.quantity++;
                        System.out.println("Book returned successfully!");
                        return;
                    }
                }
    
                if (!bookFound) {
                    System.out.println("Book not found!");
                }
                return;
            }
        }
    
        if (!memberFound) {
            System.out.println("Member not found!");
        }
    }

    // ======= View the report ====== //

    public static void viewReport() {
    
        boolean anyIssued = false;
    
        for (Member member : members) {
            if (!member.issuedBookIds.isEmpty()) {
                anyIssued = true;
                System.out.println("Member: " + member.name + " (ID: " + member.memberId + ")");
                System.out.println("Issued Books: " + member.issuedBookIds + "\n");
            }
        }
    
        if (!anyIssued) {
            System.out.println("No books currently issued by any member.");
        }
    }
    
    
}

// Member class
class Member {
    String memberId;
    String name;
    String email;
    String phoneNumber;

    ArrayList<String> issuedBookIds = new ArrayList<>();

    public Member(String memberId, String name, String email, String phoneNumber) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        
    }

    public String toString() {
        return "MemberID: " + memberId + ", Name: " + name + ", Email: " + email + ", PhoneNumber: " + phoneNumber + ", IssuedBooks: " + issuedBookIds;
    }
}

// Issued Book class
class IssuedBook {
    String bookId;
    String memberId;
    String dueDate;

    public IssuedBook(String bookId, String memberId, String dueDate) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.dueDate = dueDate;
    }

    public String toString() {
        return "BookID: " + bookId + ", MemberID: " + memberId + ", DueDate: " + dueDate;
    }
}


   