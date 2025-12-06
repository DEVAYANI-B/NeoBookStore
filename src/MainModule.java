import main.java.com.examly.entity.*;
import main.java.com.examly.service.*;
import main.java.com.examly.util.*;
import java.sql.*;
import java.util.*;
import main.java.com.examly.exception.*;





public class MainModule {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);

        BookService bookService=new BookServiceImpl();
        OrderService orderService=new OrderServiceImpl();
        CustomerService customerService=new CustomerServiceImpl();
    while(true){
        System.out.println("===WELCOME TO NEO BOOK STORE===");
        System.out.println("1.Admin Menu");
        System.out.println("2.Customer Menu");
        System.out.println("3.Exit");

        System.out.print("Enter choice: ");
        int ch=sc.nextInt();
        sc.nextLine();

        switch(ch){
            
            case 1: adminMenu(bookService,sc); break;
            case 2: customerMenu(bookService,customerService,orderService,sc); break;
            case 3:System.exit(0); break;
            default: System.out.println("Invalid Choice");

        }
    }
        
    }

    public static void adminMenu(BookService bookService,Scanner sc){
        while(true){
            
            System.out.println("1.Add Book");
            System.out.println("2.Update book quantity");
            System.out.println("3.Delete book");
            System.out.println("4.View all books");
            System.out.println("5.Back to main menu");
            System.out.print("Enter choice: ");

            int ch=sc.nextInt();
            sc.nextLine();
            if(ch==5)return;

            switch(ch){
                case 1:
                    System.out.print("Enter title: ");
                    String title=sc.nextLine();
                    System.out.print("Enter author: ");
                    String author=sc.nextLine();
                    System.out.print("Enter price: ");
                    double price=sc.nextDouble();
                    sc.nextLine();
                    System.out.print("Enter quantity: ");
                    int quantity=sc.nextInt();
                    sc.nextLine();
                    Book bk=new Book(title,author,price,quantity);

                    System.out.println(bookService.addBook(bk) ? "Book added successfully" : "Failed to add Book");
                    break;
                case 2: 
                    System.out.print("Enter bookId: ");
                    int bookId=sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter new quantity: ");
                    int uquantity=sc.nextInt();
                    System.out.println(bookService.updateQuantity(bookId,uquantity) ?"Book updated successfully" :"Failed to update");
                    break;
                case 3:
                    System.out.print("Enter bookId to delete: ");
                    int dbookid=sc.nextInt();
                    sc.nextLine();
                    System.out.println(bookService.deleteBook(dbookid)? "Book deleted successfully" : "Failed to delete book");
                    break;
                case 4:
                    List<Book> bklist=bookService.getAllBooks();
                    for(Book b: bklist){
                        System.out.println(b.getBookId()+"|"+b.getTitle()+"|"+b.getAuthor()+"|"+b.getPrice()+"|"+b.getQuantity());

                    }
                    break;
                default:
                    System.out.println("Invalid choice!");

            }
        }
        
    }
    public static void customerMenu(BookService bookService,CustomerService customerService,OrderService orderService,Scanner sc){
        
        Customer logc=null;
        int logcid=0;
        while(true){
            try{

           
            System.out.println("1.Signup");
            System.out.println("2.Login");
            System.out.println("3.Exit");
            System.out.print("Enter choice: ");

            int ch=sc.nextInt();
            sc.nextLine();
            if(ch==3)return;

            switch(ch){
                case 1:
                    System.out.print("Enter name: ");
                    String name=sc.nextLine();
                    System.out.print("Enter email: ");
                    String email=sc.nextLine();
                    System.out.print("Enter password: ");
                    String password=sc.nextLine();
                    Customer cu=new Customer(name,email,password);
                    System.out.println(customerService.signupCustomer(cu) ? "Customer registered successfully" : "Failed to register customer");
                    break;
                case 2:
                    System.out.print("Enter email: ");
                    String lemail=sc.nextLine();
                    System.out.print("Enter password: ");
                    String pass=sc.nextLine();
                    try{
                        logc=customerService.loginCustomer(lemail,pass);
                        logcid=logc.getCustomerId();
                        System.out.println("Login successful");
                        copmenu(bookService,orderService,sc,logc);
                    }
                    catch(Exception e){
                        System.out.println("Invalid credentials");
                        

                    }
                    break;
                default:
                    System.out.println("Invalid choice");
                     
            }}

                     catch(EmailAlreadyExistsException e){
                        System.out.println(e.getMessage());
                     }

        }
                    
            

        
    }

    public static void copmenu(BookService bookService,OrderService orderService,Scanner sc,Customer cust){
        int id=cust.getCustomerId();

        while(true){
            System.out.println("1.View Avaiable books");
            System.out.println("2.Purchase book");
            System.out.println("3.View profile");
            System.out.println("4.View order history");
            System.out.println("5.Logout");
            System.out.print("Enter choice: ");
            int ch=sc.nextInt();
            sc.nextLine();
            if(ch==5){
                System.out.println("Logged out successfully");
                return;
            }
            switch(ch){
                case 1:
                    List<Book> ll=bookService.getAllBooks();
                    for(Book bb: ll){
                        System.out.println(bb.getBookId()+"|"+bb.getTitle()+"|"+bb.getPrice());
                    }
                    break;
                case 2:
                    System.out.print("Enter book id: ");
                    int bbid=sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter quantity: ");
                    int req=sc.nextInt();
                    sc.nextLine();
                    System.out.println(orderService.placeOrder(id,bbid,req)? "Order placed successfully": "");
                    break;
                case 3:
                    System.out.println("Customer ID: "+cust.getCustomerId());
                    System.out.println("Name: "+cust.getName());
                    System.out.println("Email: "+cust.getEmail());
                    break;
                case 4:
                    List<Order> last=orderService.getOrderByCustomer(id);
                    if(last.isEmpty()){
                        System.out.println("No orders found");
                    }
                    else{
                        for(Order o : last){
                            System.out.println(o.getOrderId()+"|"+o.getTotalamt()+"|"+o.getOrderDate());
                        }
                    }
                    break;
                default:
                    System.out.println("Invalid choice");

            }
        }

    }

}
