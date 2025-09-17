import java.util.Scanner;// Import the Scanner class
import java.util.*;
import java.io.*;
import java.awt.*;
import javax.swing.*;
import java.util.*;
/**
 * Initial Plan is to just run in main.
 *
 * @Ryan Keeler
 * @0.1
 */
public class Main
{
    // instance variables - replace the example below with your own
    private int x;

    /**
     * runs the program
     */
    public static void Main(String[] args)
    {
        Scanner myScanner = new Scanner(System.in);// Create a Scanner object
        int myChoice = 0;//load or new race
        String temp = "";//reads in times
        int myNowHours = 0;//time that it is in hours
        int myNowMinutes = 0;//time that it is in minutes
        int myStartHours = 0;//start time hour
        int myStartMinutes = 0;//start time minute
        int myFinishHours = 0;//finish time hour
        int myFinishMinutes = 0;//finish time minute
        int myTimeToDoItHours = 0;// time from start to finish in hours
        int myTimeToDoItMinutes = 0;//time from start to finish in minutes
        int myTimeToFinishItHours = 0;//time from now to finish in hours
        int myTimeToFinishItMinutes = 0;//time from now to finish in minutes
        double myDistanceIn = 0;//how far you are through the race
        double myTotalDistance = 0;//how far the race is total
        double myDistanceLeft = 0;//how much farther you have to go
        double myMinutesPerMileDouble = 0;//used to find pace needed
        int myMinutesPerMileInt = 0;//pace needed in minutes
        int mySecondsPerMile = 0;//pace needed in seconds
        FileWriter savedRace;//saves the race
        ArrayList <String> mySavedRace = new ArrayList<String>();//what holds saved data
        File file = null;//the file loading data from
        Scanner inFile = null;//reads from file
        //introduction
        System.out.println("Hello this is the Marathon Pace Tracker.");
        //ask for new or load
        while(myChoice != 1 && myChoice != 2)
        {
            System.out.println("You have two options you can either press 1 for creating a new race.");
            System.out.println("Or you can press 2 for loading a previously saved race.");
            System.out.println("Please Input 1 or 2 now.");
            //reads the input
            myChoice = myScanner.nextInt();
            //clears the input
            myScanner.nextLine();
        }
        //if new
        if(myChoice == 1)
        {
            //introduction
            System.out.println("Okay we are creating a new race.");
            System.out.println("We will need 5 numbers so we know everything you need for your pace.");
            
            //gets the current time
            System.out.println("First we need the current time. Please give it in format xx:xx");
            System.out.println("It needs to be in military time.");
            //reads input
            temp = myScanner.nextLine();
            //finds the hours
            myNowHours = Integer.parseInt(temp.substring(0, temp.indexOf(':')));
            //finds the minutes needs to read after :
            myNowMinutes = Integer.parseInt(temp.substring(temp.indexOf(':') + 1));
            System.out.println("Hours: " + myNowHours + ", Minutes: "+ myNowMinutes);
            
            //gets the start time
            System.out.println("Okay now I need the start time of the race.");
            System.out.println("Please use the same format of xx:xx in military time");
            //reads input
            temp = myScanner.nextLine();
            //finds the hours
            myStartHours = Integer.parseInt(temp.substring(0, temp.indexOf(':')));
            //finds the minutes needs to read after :
            myStartMinutes = Integer.parseInt(temp.substring(temp.indexOf(':') + 1));
            System.out.println("Hours: " + myStartHours + ", Minutes: "+ myStartMinutes);
            
            //gets the finish time
            System.out.println("Okay now the finish time same format.");
            //reads input
            temp = myScanner.nextLine();
            //finds the hours
            myFinishHours = Integer.parseInt(temp.substring(0, temp.indexOf(':')));
            //finds the minutes needs to read after :
            myFinishMinutes = Integer.parseInt(temp.substring(temp.indexOf(':') + 1));
            System.out.println("Hours: " + myFinishHours + ", Minutes: "+ myFinishMinutes);
            
            //gets how far you are in
            System.out.println("Okay now how far are you through the race?");
            //reads input
            myDistanceIn = myScanner.nextDouble();
            
            //gets how far the race is
            System.out.println("Okay now how far is the finish line?");
            //reads input
            myTotalDistance = myScanner.nextDouble();
            
            //calculates how long from start to finish
            myTimeToDoItMinutes = (myFinishHours - myStartHours) * 60 + (myFinishMinutes - myStartMinutes);
            myTimeToDoItHours = myTimeToDoItMinutes/60;
            myTimeToDoItMinutes %= 60;
            System.out.print("You have this long total for the race: ");
            System.out.println("Hours: " + myTimeToDoItHours + ", Minutes: "+ myTimeToDoItMinutes);
            
            //calculates how long from now to finish
            myTimeToFinishItMinutes = (myFinishHours - myNowHours) * 60 + (myFinishMinutes - myNowMinutes);
            myTimeToFinishItHours = myTimeToFinishItMinutes/60;
            myTimeToFinishItMinutes %= 60;
            System.out.print("You have this long left: ");
            System.out.println("Hours: " + myTimeToFinishItHours + ", Minutes: "+ myTimeToFinishItMinutes);
            
            //calcualtes distance left
            myDistanceLeft = myTotalDistance - myDistanceIn;
            //tells how much farther
            System.out.println("You have this much farther: " + myDistanceLeft + ", in units input");
            
            //gets how many minutes you have to go per mile
            myMinutesPerMileDouble = ((myTimeToFinishItHours * 60) + myTimeToFinishItMinutes) / myDistanceLeft;
            
            //converts it into minutes and seconds
            myMinutesPerMileInt = (int) myMinutesPerMileDouble;
            mySecondsPerMile = (int) ((myMinutesPerMileDouble - myMinutesPerMileInt) * 60);
            
            //output
            System.out.println("To finish on goal you need a pace of " + myMinutesPerMileInt + ":" + mySecondsPerMile);
            
            //asks to save
            System.out.println("\n\n\nWould you like to save this race info? 1 for yes 2 for no");
            //reads the input
            myChoice = myScanner.nextInt();
            //clears the input
            myScanner.nextLine();
            
            //if saving
            if(myChoice == 1)
            {
                //adds saving values to list
                mySavedRace.add(Integer.toString(myStartHours));
                mySavedRace.add(Integer.toString(myStartMinutes));
                mySavedRace.add(Integer.toString(myFinishHours));
                mySavedRace.add(Integer.toString(myFinishMinutes));
                mySavedRace.add(Double.toString(myTotalDistance));
                //try's to save
                try
                {
                    //sets location
                    savedRace = new FileWriter("saved_race.txt");
                    //writes values
                    for(int i = 0; i < 5; i++)
                    {
                        savedRace.write(mySavedRace.get(i) + System.lineSeparator());
                    }
                    //CLOSES FILE
                    savedRace.close();
                }catch(Exception e)
                {
                    System.out.println(e);
                }//ends catch
            }
            
        }
        if(myChoice == 2)
        {
            //try's to load
            try
            {
                //file location and file reader(scanner)
                file = new File("saved_race.txt");
                inFile = new Scanner(file);
                //if exists
                if(file != null)
                {
                    //loads saved values
                    myStartHours = Integer.valueOf(inFile.nextInt()).intValue();
                    myStartMinutes = Integer.valueOf(inFile.nextInt()).intValue();
                    myFinishHours = Integer.valueOf(inFile.nextInt()).intValue();
                    myFinishMinutes = Integer.valueOf(inFile.nextInt()).intValue();
                    myTotalDistance = Double.valueOf(inFile.nextDouble()).doubleValue();
                    
                    //outputs saved values
                    System.out.println("Here is what was read:");
                    System.out.println("Start time: " + myStartHours + ":" + myStartMinutes);
                    System.out.println("Finish Time: " + myFinishHours + ":" + myFinishMinutes);
                    System.out.println("Distance to finish line: " + myTotalDistance);
                    
                    //starts getting new values
                    //gets current time
                    System.out.println("\n\n\nOkay now we need what time it is now in the format xx:xx");
                    //reads input
                    temp = myScanner.nextLine();
                    //finds the hours
                    myNowHours = Integer.parseInt(temp.substring(0, temp.indexOf(':')));
                    //finds the minutes needs to read after :
                    myNowMinutes = Integer.parseInt(temp.substring(temp.indexOf(':') + 1));
                    System.out.println("Hours: " + myNowHours + ", Minutes: "+ myNowMinutes);
                    
                    //gets how far you are in
                    System.out.println("Okay now how far are you through the race?");
                    //reads input
                    myDistanceIn = myScanner.nextDouble();
                    
                    //calculates how long from now to finish
                    myTimeToFinishItMinutes = (myFinishHours - myNowHours) * 60 + (myFinishMinutes - myNowMinutes);
                    myTimeToFinishItHours = myTimeToFinishItMinutes/60;
                    myTimeToFinishItMinutes %= 60;
                    System.out.print("You have this long left: ");
                    System.out.println("Hours: " + myTimeToFinishItHours + ", Minutes: "+ myTimeToFinishItMinutes);
                    
                    //calcualtes distance left
                    myDistanceLeft = myTotalDistance - myDistanceIn;
                    //tells how much farther
                    System.out.println("You have this much farther: " + myDistanceLeft + ", in units input");
                    
                    //gets how many minutes you have to go per mile
                    myMinutesPerMileDouble = ((myTimeToFinishItHours * 60) + myTimeToFinishItMinutes) / myDistanceLeft;
                    
                    //converts it into minutes and seconds
                    myMinutesPerMileInt = (int) myMinutesPerMileDouble;
                    mySecondsPerMile = (int) ((myMinutesPerMileDouble - myMinutesPerMileInt) * 60);
                    
                    //output
                    System.out.println("To finish on goal you need a pace of " + myMinutesPerMileInt + ":" + mySecondsPerMile);
            
                }
            }catch(Exception e)
            {
                System.out.println(e);
            }
        }
    }

}
