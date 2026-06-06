import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main{

    public static void main(String[] args) {
        //reading from file
        Drug.Drugs = Storage.loadDrugs("drags.dat");
        SoldDrug.SoldDrugs = Storage.loadSoldDrugs("soldDrugs.dat");
        Pharmacist.pharmacists = Storage.loadPharmacists("pharmacists.dat");
        
        Pharmacist admin = new Pharmacist("Administrator", "one", "HU", "admin", "admin", 0);
        Pharmacist.pharmacists.add(admin);
        int choice;
        Scanner scanner = new Scanner(System.in);
        
        /*
        System.out.println(Drug.Drugs.get(0));
        
        LocalDate parsedDate = LocalDate.parse("2025-04-20");
        System.out.println(parsedDate.getDayOfMonth());
        */
        
        do{
                  Menu.mainMenu();
                  try{
                        choice = Integer.parseInt(scanner.nextLine());
                         
                        switch (choice) {
                            case 1: System.out.print("Enter user name: ");
                                String username = scanner.nextLine();
                                    System.out.print("Enter password: ");
                                String password = scanner.nextLine();
                                
                                boolean result = Pharmacist.Authenticate(username,password);
                                        if(result){
                                            System.out.println("Log in successful");
                                            System.out.println("----------------------------------------------------------------------------------------------------");//to the interface good
                                            //home of pharmacist or login successful
                                            int option;
                                            do{
                                                Menu.homeMenu();
                                                Drug sampleDrug = new Drug();
                                                LocalDate today = LocalDate.now();
                                                sampleDrug.differentiateExpiredDrugs(today);
                                                option = Integer.parseInt(scanner.nextLine());
                                                switch(option){
                                                    case 1: Drug.GetNewDrug();
                                                        break;
                                                    case 2: Drug.Search();
                                                            //after seeing the list, let the pharmacist to sell the drug if required
                                                            Drug.sell();
                                                        break;
                                                    case 3: Drug.displayAll();
                                                        break;
                                                    case 4: Drug.UpdateDrug();
                                                        break;
                                                    case 5: SoldDrug.displayAllSoldDrugs();
                                                        break;
                                                    case 6: boolean create = Pharmacist.CreatePharmacist();
                                                            if(create){
                                                                System.out.println("Created ..");
                                                            }
                                                            else{
                                                                System.out.println("Unable to create...");
                                                            }
                                                        break;
                                                    case 7: Drug.GetTotlaStockQuantity();
                                                        break;
                                                    case  8: System.out.println("Loged out..");
                                                            break;
                                                    default:
                                                            System.out.println("You have chosed a wrong number!!");
                                                }
                                            }while (option !=8);
                                         }
                                         else{
                                            System.out.println("Wrong username or password");
                                         }
                                break;
                            case 2: Menu.customerMenu();
                                    int option = Integer.parseInt(scanner.nextLine());
                                    switch (option) {
                                        case 1: Drug.Search();
                                            break;
                                        case 2: Drug.displayAll();
                                            break;
                                        default: System.out.println("Wrong input!!");
                                            break;
                                    }
                                    break;
                            case 3: System.out.println("Exiting....");
                                    break;
                            default:  
                                    System.out.println("Wrong input!!");
                            break;
                        }
                  }catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number.");
                        choice = 0;
                 } catch(DateTimeParseException e){
                        System.out.println("Please enter an aproprate date format of the form yyyy-mm-dd");
                        choice = 0;
                 }
                 catch (NoSuchElementException e) {
                      System.out.println("No input found. Ending the program.");
                      break;
                 }
    
                  
        }while(choice != 3);

        scanner.close();
        //saving data permanently for next time
        Storage.storeDrug(Drug.Drugs, "drags.dat");
        Storage.storeSoldDrug(SoldDrug.SoldDrugs, "soldDrugs.dat");
    }

}
