import java.util.ArrayList;
import java.util.ListIterator;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.ObjectOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class Storage {


    //permanent stores
    public static void storePharmacists(ArrayList<Pharmacist> pharmacists, String filename){
        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(pharmacists);
            System.out.println("Saved successfuly");
        } catch (IOException e) {
            
            System.out.println("Error while saving pharmacists data..");
        }
    }

    public static ArrayList<Pharmacist> loadPharmacists(String filename){
        try(ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))){
            return (ArrayList<Pharmacist>) in.readObject();
        }catch(IOException | ClassNotFoundException ex){
            //System.out.println("Error while loading pharmacists data : "+ ex.getMessage());
            return new ArrayList<Pharmacist>();
        }
    }
      
        
    // to save drugs permanently
    public static void storeDrug(ArrayList<Drug> drugs,String filename){

        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(drugs);
            System.out.println("Drug saved successfuly.");
        } catch (IOException e) {

            System.out.println("Error saving drugs: " + e.getMessage());
        }
        
    }

    public static ArrayList<Drug> loadDrugs(String filename){
        try(ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))){
            return (ArrayList<Drug> ) in.readObject();
        }catch(IOException | ClassNotFoundException ex){
            System.out.println("Error while loading drug data : "+ ex.getMessage());
            return new ArrayList<Drug>();
        }
    }

    //readable storages

    public static void writeToFilePharmacist(String name){
        try(FileWriter fw = new FileWriter(name,false)){
            fw.write("              Registered pharmacists" +System.lineSeparator());
            fw.write("--------------------------------------------------------------------------"+System.lineSeparator());
            fw.write("First Name            Last Name" + System.lineSeparator());

            ListIterator<Pharmacist>  pharmIterator = Pharmacist.pharmacists.listIterator();
            while (pharmIterator.hasNext()) {
                Pharmacist p = pharmIterator.next();
                fw.write(p.firstname + "              " + p.lastname + System.lineSeparator());
            }
        }
        catch(IOException e){
            System.out.println("Error to write to file..");
        }
        
    }
    public static void writeToFileDrug(String name){
        try(FileWriter fw = new FileWriter(name,false)){
            fw.write("Registered drugs"+System.lineSeparator());
            fw.write("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------"+System.lineSeparator());
            fw.write("    Chemical name       Chemical composition        Catagory        Country         Price         Quantity       manufactured date       expiry date"+System.lineSeparator());
            int rollNo=1;
        for(Drug d : Drug.Drugs){
                if(!d.isExpired){
                    fw.write("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------"+System.lineSeparator());
                    fw.write(rollNo+"    "+d.chemicalName+"       "+d.chemicalComposition+"        "+d.catagory+"           "+d.originCountry+"       "+ d.price+"         "+d.quantity +"       "+d.manufacturingDate+"       "+d.expiryDate+System.lineSeparator());
                    rollNo++;
                }
            }
                fw.write("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------"+System.lineSeparator());
        }
        catch(IOException e){
            System.out.println("Error to write to file..");
        }
        
    }
    public static void writeToFileExpiredDrug(String name){
        try(FileWriter fw = new FileWriter(name,false)){
            fw.write("Expired drugs"+System.lineSeparator());
            fw.write("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------"+System.lineSeparator());
            fw.write("    Chemical name       Chemical composition        Category       Country         Price         Quantity       manufactured date       expiry date"+System.lineSeparator());
            int rollNo=1;
        for(Drug d : Drug.Drugs){
                if(d.isExpired){
                    fw.write("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------"+System.lineSeparator());
                    fw.write(rollNo+"    "+d.chemicalName+"       "+d.chemicalComposition+"        "+d.catagory+"              "+d.originCountry+"       "+ d.price+"          "+d.quantity +"             "+d.manufacturingDate+"           "+d.expiryDate+System.lineSeparator());
                    rollNo++;
                }
            }
                fw.write("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------"+System.lineSeparator());
        }
        catch(IOException e){
            System.out.println("Error to write to file..");
        }
        
    }

        // to save solddrugs permanently
    public static void storeSoldDrug(ArrayList<SoldDrug> SoldDrugs ,String filename){

        try(ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(SoldDrugs);
            System.out.println("Sold Drug saved successfuly.");
        } catch (IOException e) {

            System.out.println("Error saving sold drugs: " + e.getMessage());
        }
        
    }

    public static ArrayList<SoldDrug> loadSoldDrugs(String filename){
        try(ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))){
            return (ArrayList<SoldDrug> ) in.readObject();
        }catch(IOException | ClassNotFoundException ex){
            System.out.println("Error while loading drug data : "+ ex.getMessage());
            return new ArrayList<SoldDrug>();
        }
    }

    //to save in written form

     //writing sold drugs
    public static void writeToFileSoldDrug(String name){
        try(FileWriter fw = new FileWriter(name,false)){
            fw.write("Sold drugs"+System.lineSeparator());
            fw.write("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------"+System.lineSeparator());
            fw.write("No    Chemical name       Chemical composition        Category        Country         Sold Price        Sold amount      Sold Date    Remaining Amount    manufactured date       expiry date"+System.lineSeparator());
            int rollNo=1;
        for(SoldDrug d : SoldDrug.SoldDrugs){
                
                    fw.write("------------------------------------------------------------------------------------------------------------------------------------------------------------------------------"+System.lineSeparator());
                    fw.write(rollNo+"    "+d.chemicalName+"       "+d.chemicalComposition+"      "+d.catagory+"         "+d.originCountry+"       "+ d.soldPriceAmount+"               "+d.soldAmount+"       "+d.soldDate+"   "+ d.quantity+"   "+d.manufacturingDate+"       "+d.expiryDate+System.lineSeparator());
                    rollNo++;
             }
                fw.write("---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------"+System.lineSeparator());
        }
        catch(IOException e){
            System.out.println("Error to write to file..");
        }
        
    }
}
