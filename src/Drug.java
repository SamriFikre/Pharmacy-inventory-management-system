import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Scanner;

public class Drug implements Serializable {
    private static final long serialVersionUID = 1L;

    protected String chemicalName;
    protected String chemicalComposition;
    protected String originCountry;
    protected LocalDate manufacturingDate;
    protected LocalDate expiryDate;
    protected String catagory;
    protected double quantity;
    protected double price;
    protected boolean isExpired=false;

    static String[] catagories = {
        "Antibiotics",
        "Analgesic",
        "Antidiabetic",
        "Antihistamine"
    };
    static ArrayList<Drug> Drugs = new ArrayList<>();

    public Drug(String name, String composition,String country,LocalDate mDate,LocalDate eDate,String catagory,double quant,double price){
        chemicalName = name;
        chemicalComposition = composition;
        originCountry = country;
        manufacturingDate = mDate;
        expiryDate = eDate;
        this.catagory =catagory;
        quantity = quant;
        this.price = price;
    }
    public Drug(){
        //deafult constructor
        //this is for object drugs initialized just to access methods
    }

    public void setChemicalName(String chemicalName){
        this.chemicalName = chemicalName;
    }
    public void setChemicalComposition(String chemicalComposition){
        this.chemicalComposition = chemicalComposition;
    }
    public void setOriginCountry(String OriginCountry){
        this.originCountry = OriginCountry;
    }
    public void setManufacturingDate(LocalDate manufacturingDate){
        this.manufacturingDate = manufacturingDate;
    }
    public void setExpiryDate(LocalDate expiryDate){
        this.expiryDate = expiryDate;
    }
    public void setCatagory(String catagory){
        this.catagory = catagory;
    }
    public void setQuantity(double quantity){
        this.quantity = quantity;
    }

    public String getChemicalName(){
        return chemicalName;
    }
    public String getChemicalComposition(){
        return chemicalComposition;
    }
    public String getOriginCountry(){
        return originCountry;
    }
    public LocalDate getManufacturingDate(){
        return manufacturingDate;
    }
    public LocalDate getExpiryDate(){
        return expiryDate;
    }
    public String getCatagory(){
        return catagory;
    }
    public double getQuantity(){
        return quantity;
    }

    static Scanner scanner = new Scanner(System.in);
    public static void  GetNewDrug(){
        System.out.println("------------------------------Registering a new drug -------------------------------");
        System.out.print("Enter the chemical name of the drug: ");
         String chemicalName = scanner.nextLine();
        System.out.print("Enter the chemical composition of the drug: ");
         String chemicalComposition = scanner.nextLine();
        System.out.print("Enter the origin country of the drug: ");
         String originCountry = scanner.nextLine();
        System.out.println("To which Category do the drug blongs  choose the corresponding number");
            Menu.catagories();
            int catagoryNo = Integer.parseInt(scanner.nextLine());
         String catagory = catagories[catagoryNo-1];
        System.out.print("Enter the quantity of the drug: ");
         double quantity = scanner.nextDouble();
        System.out.print("Enter the price of the drug: ");
         double price = scanner.nextDouble();
        System.out.println("Enter the manufacturing date of the format of yyyy-MM-dd");
             String date = scanner.next();
             LocalDate mDate = LocalDate.parse(date);
        System.out.println("Enter the expiry date of the drug in a format of yyyy-MM-dd");
            String expiry = scanner.next();
            LocalDate eDate = LocalDate.parse(expiry);

        //now we have all attributes
        Drug d = new Drug(chemicalName,chemicalComposition,originCountry,mDate,eDate ,catagory,quantity,price);
            //adding the new drug to the list
            Drugs.add(d);
            sortTheDrug();//sorting the drug right after a new drug is added
            Storage.writeToFileDrug("registered Drugs.txt");
            Storage.storeDrug(Drug.Drugs, "drags.dat");

        System.out.println("----------------*******Drug registered Successfuly *******---------------------");
    }
    //differentiating expired drugs
    public void differentiateExpiredDrugs(LocalDate now){
        ListIterator<Drug> itrator = Drugs.listIterator();
        while ((itrator.hasNext())) {
            Drug temp = itrator.next();
            if(temp.expiryDate.isBefore(now)){
                temp.isExpired = true;
            }  
        }

        //now display expired drugs
        Storage.writeToFileExpiredDrug("expired Drugs.txt");
        
    }

    //sorting the drug list based on the expiry date
    public static void sortTheDrug(){
       for(int i=1;i<Drugs.size();i++){
              Drug temp = Drugs.get(i);
              for(int j=i;j>0;j--){
                    Drug temp2 = Drugs.get(j-1);
                    if(temp.expiryDate.isBefore(temp2.expiryDate)){
                        //swap
                        Drugs.set(j,temp2);
                        Drugs.set(j-1,temp);
                }
              }
       }
       //   System.out.println("-----Sorted----");
    }

    public static void UpdateDrug(){
        System.out.print("Enter the chemical name of the drug to update: ");
        String name = scanner.nextLine();
        boolean found = false;
        for(Drug d : Drugs){
            if(d.chemicalName.equals(name)){
                found = true;
                System.out.print("Enter the new quantity of the drug: ");
                double quantity = Double.parseDouble(scanner.nextLine());
                d.quantity = quantity;
                Storage.writeToFileDrug("registered Drugs.txt");
                Storage.storeDrug(Drug.Drugs, "drags.dat");
            }
        }
            if(found){
                System.out.println("------ Drug updated successfuly -------");
            }
            else{
                System.out.println("----Drug not found----");
            }
    }

    public static void GetTotlaStockQuantity(){
        double total = 0;
        for(Drug d : Drugs){
            total += d.quantity;
        }
        System.out.println("Total quantity of all drugs: "+total);
    }
    public static void Search(){
         Menu.searchMenu();
                int subchoice = Integer.parseInt(scanner.nextLine());
                switch (subchoice) {
                    case 1: System.out.print("  Enter drug chemical name to search: ");
                            String query = scanner.nextLine();
                            Drug.searchByname(query);
                              break;
                    case 2: System.out.println("--- Choose a Category to filter out --");
                            Menu.catagories();
                            int catagoryChoosen = Integer.parseInt(scanner.nextLine());
                            Drug.searchByCatagory(catagoryChoosen);
                            break;
                    case 3: System.out.print("  Enter drug origin Country to search: ");
                            String country = scanner.nextLine();
                            Drug.searchByCountry(country);;
                            break;
                    default: System.out.println("Wrong input");
                            break;
                    }
                                                            
    }


    //for searching
    public static void searchByname(String name){
        System.out.println("Search result...");
        System.out.println("No   Chemical name       Chemical composition        Category         Country         Price         Quantity       manufactured date       expiry date");
        for(Drug d : Drugs){
        int rollNo=1;
            //filter the mathing ones
            if(d.matchesName(name) && !d.isExpired){
                System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                System.out.println(rollNo+"   "+d.chemicalName+"       "+d.chemicalComposition+"        "+d.catagory+"           "+d.originCountry+"       "+ d.price+"         "+d.quantity +"           "+d.manufacturingDate+"       "+d.expiryDate);
                rollNo++;
            }
        }
                System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------");
    }
    public static void searchByCountry(String country){
        System.out.println("Search result...");
        System.out.println("No   Chemical name       Chemical composition        Category        Country         Price         Quantity       manufactured date       expiry date");
        int rollNo=1;
        for(Drug d : Drugs){
            if(d.matchesCountry(country) && !d.isExpired){
                System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                System.out.println(rollNo+"   "+d.chemicalName+"       "+d.chemicalComposition+"        "+d.catagory+"            "+d.originCountry+"       "+ d.price+"         "+d.quantity +"             "+d.manufacturingDate+"       "+d.expiryDate);
                rollNo++;
            }
        }
                System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------");
    }
    public static void searchByCatagory(int no){
        String Catagory = catagories[no-1];
        System.out.println("Search result...");
        System.out.println("No   Chemical name       Chemical composition        Category        Country         Price         Quantity       manufactured date       expiry date");
        int rollNo=1;
        for(Drug d : Drugs){
            if(d.matchesCatagory(Catagory) && !d.isExpired){
                System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                System.out.println(rollNo+"   "+d.chemicalName+"       "+d.chemicalComposition+"        "+d.catagory+"           "+d.originCountry+"       "+ d.price+"         "+d.quantity +"                "+d.manufacturingDate+"       "+d.expiryDate);
                rollNo++;
            }
        }
        
    }
     // Search checker (case-insensitive)
    public boolean matchesName(String keyword) {
        return chemicalName.toLowerCase().contains(keyword.toLowerCase());
    }
    public boolean matchesCountry(String keyword) {
        return originCountry.toLowerCase().contains(keyword.toLowerCase());
    }
    public boolean matchesCatagory(String keyword){
        return catagory.toLowerCase().contains(keyword.toLowerCase());
    }

    public static void displayAll(){
                System.out.println("No    Chemical name       Chemical composition        Category         Country        Price         Quantity       manufactured date       expiry date");
                int rollNo=1;
          for(Drug d : Drugs){
                if(!d.isExpired){
                    System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                    System.out.println(rollNo +"    "+ d.chemicalName+"       "+d.chemicalComposition+"          "+d.catagory+"            "+d.originCountry+"       "+ d.price+"         "+d.quantity +"       "+d.manufacturingDate+"       "+d.expiryDate);
                    rollNo++;
                }
            }
                System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------");
    }

    public static void sell(){
        System.out.print("Do you want to sell a drug now? (Y/yes)  :  ");
        String response = scanner.nextLine().toLowerCase();
        if(response.equals("yes") || response.equals( "y")){
            System.out.print("Enter the exact name of the drug you are looking for: ");
            String drugname = scanner.nextLine();
            Drug toBeSold = findDrugByName(drugname);
            if(toBeSold.chemicalName == null){
                    //this means the findDrugByName method is giving an empty drug object which means didn't found any
                    System.out.println("---------Couldn't find drug. please try again and make sure you entered the right name---------");
            }
            else{
                //which means we found the drug to be sold so good to go...since if the drug isn't found it will return a Drug of empty name
                int enoughAmount = 0;
                do{ 
                    System.out.print("Enter the amount to be sold: ");
                    double amount = Double.parseDouble(scanner.nextLine());
                    if(amount<=toBeSold.quantity){
                        enoughAmount=1;
                        double totalCost = toBeSold.price * amount;
                        System.out.println("The total cost is: "+totalCost+"   to confirm payment insert 1");
                        boolean confrim = scanner.nextLine().equals("1");
                        if(confrim){
                            toBeSold.quantity -= amount; //decreasing the drug amount
                            SoldDrug s = new SoldDrug(toBeSold.chemicalName,toBeSold.chemicalComposition,toBeSold.originCountry,toBeSold.manufacturingDate,toBeSold.expiryDate,toBeSold.catagory,toBeSold.price,toBeSold.quantity,amount,totalCost);
                            SoldDrug.SoldDrugs.add(s);//adding to the list
                            Storage.writeToFileSoldDrug("Sold Drugs.txt");
                            System.out.println("-------------Drug selling successful------------------");
                        }

                    }
                    else{
                        System.out.println("Insufficent amount available!! please enter again ");
                    }
                }while(enoughAmount!=1);
            }
        }
    }
    private static Drug findDrugByName(String name){
        ListIterator<Drug> itrator = Drugs.listIterator();
        while (itrator.hasNext()) {
            Drug tempo = itrator.next();
            if(tempo.chemicalName.toLowerCase().equals(name.toLowerCase())){
                return tempo;
            }
        }
        return new Drug();
    }
}

class SoldDrug extends Drug{
        double soldAmount;
        double soldPriceAmount;
        LocalDate soldDate;
        static ArrayList<SoldDrug> SoldDrugs = new ArrayList<>();

        public SoldDrug(String name, String composition,String country,LocalDate mDate,LocalDate eDate,String catagory,double price,double quantity,double amount,double Soldprice){
            chemicalName = name;
            chemicalComposition = composition;
            originCountry = country;
            manufacturingDate = mDate;
            expiryDate = eDate;
            this.catagory =catagory;
            this.price = price;
            this.quantity =quantity;
            soldAmount = amount;
            soldPriceAmount = Soldprice;
            soldDate = LocalDate.now();
    }

    
    public static void displayAllSoldDrugs(){
                System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                System.out.println("No    Chemical name       Chemical composition        Category        Country         Sold Price        Sold amount      Sold Date         Remaining Amount    manufactured date       expiry date");
                int rollNo=1;
          for(SoldDrug d : SoldDrugs){
                    System.out.println("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
                    System.out.println(rollNo+"    "+d.chemicalName+"       "+d.chemicalComposition+"        "+d.catagory+"        "+d.originCountry+"       "+ d.soldPriceAmount+"               "+d.soldAmount+"       "+d.soldDate+"       "+ d.quantity+"       "+d.manufacturingDate+"       "+d.expiryDate);
                    rollNo++;
            }
                System.out.println("-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------");
    }
}

/*
class Date{
    int day;
    String month;
    int year;

    String[] monthList = {"january","february","march","april","may","june","july","august","september","october","november","december"};

    public Date(int day, int month ,int year){
        this.day = day;
        this.month = monthList[month];
        this.year =year;
    }
    
}
*/
