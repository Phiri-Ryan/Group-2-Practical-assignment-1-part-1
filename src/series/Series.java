package series;

import java.util.Scanner;

public class Series {
    public SeriesModel[] seriesArray = new SeriesModel[100];
    private int seriesCount = 0;
    
    Scanner input = new Scanner(System.in);
    
    public Series(){
        
        seriesArray[0] = new SeriesModel();
        seriesArray[0].SeriesId = "1";    
        seriesArray[0].SeriesName = "None";
        seriesArray[0].SeriesAge = "0";
        seriesArray[0].SeriesNumberOfEpisodes = "0";
        seriesCount = 1;
    }
      
    public int getSeriesCount() {
        return seriesCount;
    }
    
 
    public SeriesModel getSeries(int index) {
        if (index >= 0 && index < seriesCount) {
            return seriesArray[index];
        }
        return null;
    }
    
   
    public boolean validateAgeRestriction(String ageInput) {
        
        if (!ageInput.matches("\\d+")) {
            return false;
        }
        
        
        int age = Integer.parseInt(ageInput);
        return age >= 2 && age <= 18;
    }
    
    
    public SeriesModel searchSeriesById(String id) {
        for(int k = 0; k < seriesCount; k++) {
            if (seriesArray[k].SeriesId.equals(id)) {
                return seriesArray[k];
            }
        }
        return null;
    }
    
    public static void main(String[] args) {
        Series ser = new Series();
        ser.Menu();
    }
    
    public void Menu(){
        String hold;
        System.out.println("LATEST SERIES - 2025");
        System.out.println("*******************************");
        System.out.println("Enter (1) to launch menu or any other key to exit");
        hold = input.next();
        
        if (hold.equals("1")){
            Launch();    
        } else {
           System.out.println("You have exited the application, thank you for your time"); 
        }   
    }
    
    public void Launch(){
        int hold;    
        System.out.println("\nPlease select one of the following menu items:");    
        System.out.println("(1) Capture a new series.");
        System.out.println("(2) Search for a series.");
        System.out.println("(3) Update series age restriction");
        System.out.println("(4) Delete a series.");
        System.out.println("(5) Print series report - 2025");
        System.out.println("(6) Exit Application.");
        hold = input.nextInt();
        
        switch(hold) {
            case 1:
                CaptureSeries();
                break;
            case 2:
                SearchSeries();
                break;
            case 3:
                UpdateSeries();
                break;
            case 4:
                DeleteSeries();
                break;
            case 5:
                SeriesReport();
                break;
            case 6:
                ExitSeriesApplication();
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
                Launch();
        }
    }
    
    public void CaptureSeries() { 
        System.out.println("\nCAPTURE A NEW SERIES");   
        System.out.println("***********");
        
        seriesArray[seriesCount] = new SeriesModel();
        
        System.out.print("Enter the series id: ");
        seriesArray[seriesCount].SeriesId = input.next();
        
        System.out.print("Enter the series name: ");
        seriesArray[seriesCount].SeriesName = input.next();
        
        
        boolean validAge = false;
        String ageInput = "";
        while (!validAge) {
            System.out.print("Enter the series age restriction: ");
            ageInput = input.next();
            
            
            if (!ageInput.matches("\\d+")) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
                continue;
            }
            
            
            int age = Integer.parseInt(ageInput);
            if (age < 2 || age > 18) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
            } else {
                validAge = true;
            }
        }
        seriesArray[seriesCount].SeriesAge = ageInput;
        
        System.out.print("Enter the number of episodes for " + seriesArray[seriesCount].SeriesName + ": ");
        seriesArray[seriesCount].SeriesNumberOfEpisodes = input.next();
        
        seriesCount++;
        
        System.out.println("Series processed successfully!!!");
        
        
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String choice = input.next();
        if (choice.equals("1")) {
            Launch();
        } else {
            System.out.println("You have exited the application, thank you for your time");
        }
    }

    public void SearchSeries() {
        System.out.print("Enter the series id to search: ");
        String id = input.next();
        System.out.println("---------------------------------------");
        
        boolean found = false;
        
        for(int k = 0; k < seriesCount; k++) {
            if (seriesArray[k].SeriesId.equals(id)) {
                System.out.println("SERIES ID: " + seriesArray[k].SeriesId);
                System.out.println("SERIES NAME: " + seriesArray[k].SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + seriesArray[k].SeriesAge);
                System.out.println("SERIES NUMBER OF EPISODES: " + seriesArray[k].SeriesNumberOfEpisodes);
                found = true;
                break;
            }
        }
        
        if(!found) {
            System.out.println("Series with Series Id: " + id + " was not found!");
        }
        
        System.out.println("---------------------------------------");
        
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String choice = input.next();
        if (choice.equals("1")) {
            Launch();
        } else {
            System.out.println("You have exited the application, thank you for your time");
        }
    }

    public void UpdateSeries() {
        System.out.print("Enter the series id to update: ");
        String id = input.next();
        
        boolean found = false;
        int indexToUpdate = -1;
        
        for(int k = 0; k < seriesCount; k++) {
            if (seriesArray[k].SeriesId.equals(id)) {
                found = true;
                indexToUpdate = k;
                break;
            }
        }
        
        if(!found) {
            System.out.println("Series with Series Id: " + id + " was not found");
            System.out.println("Enter (1) to launch menu or any other key to exit");
            String choice = input.next();
            if (choice.equals("1")) {
                Launch();
            } else {
                System.out.println("You have exited the application, thank you for your time");
            }
            return;
        }
        
        
        System.out.print("Enter the series name: ");
        seriesArray[indexToUpdate].SeriesName = input.next();

        
        boolean validAge = false;
        String ageInput = "";
        while (!validAge) {
            System.out.print("Enter the age restriction: ");
            ageInput = input.next();
            
            
            if (!ageInput.matches("\\d+")) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
                continue;
            }
            
            
            int age = Integer.parseInt(ageInput);
            if (age < 2 || age > 18) {
                System.out.println("You have entered an incorrect series age!!!");
                System.out.print("Please re-enter the series age >> ");
            } else {
                validAge = true;
            }
        }
        seriesArray[indexToUpdate].SeriesAge = ageInput;

        System.out.print("Enter the number of episodes: ");
        seriesArray[indexToUpdate].SeriesNumberOfEpisodes = input.next();
        
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String choice = input.next();
        if (choice.equals("1")) {
            Launch();
        } else {
            System.out.println("You have exited the application, thank you for your time");
        }
    }

    public void DeleteSeries() {
        System.out.print("Enter the series id to delete: ");
        String id = input.next();       
        
        boolean found = false;
        int indexToDelete = -1;
        
        
        for(int k = 0; k < seriesCount; k++) {
            if (seriesArray[k].SeriesId.equals(id)) {
                found = true;
                indexToDelete = k;
                break;
            }
        }
        
        if (!found) {
            System.out.println("Series with Series Id: " + id + " was not found");
            System.out.println("Enter (1) to launch menu or any other key to exit");
            String choice = input.next();
            if (choice.equals("1")) {
                Launch();
            } else {
                System.out.println("You have exited the application, thank you for your time");
            }
            return;
        }
        
        System.out.print("Are you sure you want to delete series " + id + " from the system? Yes (y) to delete: ");
        String del = input.next();
        
        if (del.equals("y") || del.equals("Y")) {
         
            for(int i = indexToDelete; i < seriesCount - 1; i++) {
                seriesArray[i] = seriesArray[i + 1];
            }
            
           
            seriesCount--;
            seriesArray[seriesCount] = null;
            
            System.out.println("---------------------------------------");
            System.out.println("Series with Series Id: " + id + " WAS deleted!");
            System.out.println("---------------------------------------");
        } else {
            System.out.println("Deletion cancelled.");
        }
        
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String choice = input.next();
        if (choice.equals("1")) {
            Launch();
        } else {
            System.out.println("You have exited the application, thank you for your time");
        }
    }

    public void SeriesReport() {
        System.out.println("\nSERIES REPORT - 2025");
        System.out.println("====================");
        
        if (seriesCount == 0) {
            System.out.println("No series available to display.");
        } else {
            for (int i = 0; i < seriesCount; i++) {
                System.out.println("Series " + (i + 1));
                System.out.println("---------------------------------------------");
                System.out.println("SERIES ID: " + seriesArray[i].SeriesId);
                System.out.println("SERIES NAME: " + seriesArray[i].SeriesName);
                System.out.println("SERIES AGE RESTRICTION: " + seriesArray[i].SeriesAge);
                System.out.println("NUMBER OF EPISODES: " + seriesArray[i].SeriesNumberOfEpisodes);
                System.out.println("---------------------------------------------");
            }
        }
        
        System.out.println("Enter (1) to launch menu or any other key to exit");
        String choice = input.next();
        if (choice.equals("1")) {
            Launch();
        } else {
            System.out.println("You have exited the application, thank you for your time");
        }
    }

    public void ExitSeriesApplication() {
        System.out.println("Thank you for using the Series Management System!");
        System.out.println("Application is now closing...");
        System.exit(0);
    }
}