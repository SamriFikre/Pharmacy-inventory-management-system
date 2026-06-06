import java.util.Scanner;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.ListIterator;

public class User{
    protected String firstname;
    protected String lastname;
    protected String address;

    public User(String firstname,String lastname,String address){
        this.firstname = firstname;
        this.lastname = lastname;
        this.address = address;
    }
}
class Pharmacist extends User implements Serializable{
    private static final long serialVersionUID = 2L;

    protected String username;
    protected String password;
    protected double salary;

  //list of all pharmacists
    protected static ArrayList<Pharmacist> pharmacists = new ArrayList<>(); 
    //admin default user password

    
    public Pharmacist(String firstname,String lastname,String address,String username,String password,double salary){
        super(firstname, lastname, address);
        this.username = username;
        this.password = password;
        this.salary = salary;
    }
    
    static Scanner sc = new Scanner(System.in);
    static boolean CreatePharmacist(){

        System.out.println("Enter your firstname");
            String firstname = sc.nextLine();
        System.out.println("Enter your lastname");
            String lastname = sc.nextLine();
        System.out.println("Enter your address");
            String address = sc.nextLine();
        System.out.println("Create a username");
            String username =  sc.nextLine();
        System.out.println("Enter a password");
            String password = sc.nextLine();
            Pharmacist p = new Pharmacist(firstname, lastname, address, username, password,0);
            pharmacists.add(p);
            //save the list permanently
                Storage.storePharmacists(pharmacists, "pharmacists.dat");
                 Storage.writeToFilePharmacist("pharmacist.txt");
            System.out.println("-------------------Added a pharmacists successfuly----------------");

            return true;
    }

   static boolean Authenticate(String username, String password){
        //loop through pharmacists to vlidate the inputs
        
        ListIterator<Pharmacist> iterator = pharmacists.listIterator();
        while (iterator.hasNext()) {
            Pharmacist temp = iterator.next();
            String storedUsername = temp.username;
            String storedPassword = temp.password;
            
            if( username.equals(storedUsername) && password.equals(storedPassword) ){
                
                 //System.out.println("user found...");
                 return true;
            }
                // else{ System.out.println("user not found..."); }
         }
         return false;
    }
}

class Customer extends User{
        //to keep records of the customer incase something happens..
    protected boolean haveBought;

    public Customer(String firstname,String lastname,String address){
        super(firstname, lastname, address);
        haveBought=true;
    }
}

