class Menu{

    //lets create user menu
    public static void mainMenu(){

            System.out.println("----------------------------------------------------------------------------------------------------");
            System.out.println("|                          -------WELCOME TO OUR PHARMACY-------                                   |");
            System.out.println("|                                        who are you?                                              |");
            System.out.println("|                                  1   Pharmacist                                                  |");
            System.out.println("|                                  2   Customer                                                    |");
            System.out.println("|                                  3   Close                                                       |");
             System.out.print("Enter your choice: ");
    }

    //pharmacist's home menu
    public static void homeMenu(){
    
    System.out.println("             choose from the following(1-5)");
    System.out.println("         1     Register New Drug");
    System.out.println("         2     Search For Drug And Sell");
    System.out.println("         3     List All Drugs");
    System.out.println("         4     Update Drug Data");
    System.out.println("         5     View Sold Drugs");
    System.out.println("         6     Add a fellow pharmacist");
    System.out.println("         7     Total stock quantity");
    System.out.println("         8     Log out");
     System.out.print("Enter your choice: ");
     
    }
     public static void searchMenu(){
         System.out.println("-----------  Searching Drug  ------------");
        System.out.println("     choose from the following(1-5)");
        System.out.println("     1  Search by chemical name");
        System.out.println("     2  Search by catagory");
        System.out.println("     3  Search by origin country");
        System.out.print("Enter your choice: ");
     }
     public static void catagories(){

      System.out.println(" 1   Antibiotics");
      System.out.println(" 2   Analgesic");
      System.out.println(" 3   Antidiabetic");
      System.out.println(" 4   Antihistamine");
      System.out.print("Enter your choice: ");

     }
     
    public static void customerMenu(){
        System.out.println("    ---choose from the following ---");
        System.out.println("    1  Search drug");
        System.out.println("    2  List all drugs");
        System.out.print("Enter your choice: ");
     }
  
}