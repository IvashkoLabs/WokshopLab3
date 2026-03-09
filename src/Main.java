import java.util.ArrayList;
import java.util.List;//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
import java.util.*;
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.time.LocalDate;
import java.util.Random;
public class Main
{
    static Scanner scanner = new Scanner(System.in);
    static Bus[] buses = new Bus[5];
    public static void main(String[] args)
    {
        //List<Bus> allBuses = new ArrayList<>();
        Random rand = new Random();
        //Bus[] buses = new Bus[5];
        for(int i = 0; i < buses.length; i++)
        {
            Surname surname = Surname.values()[rand.nextInt(Surname.values().length)];
            Names name = Names.values()[rand.nextInt(Names.values().length)];
            Marks mark = Marks.values()[rand.nextInt(Marks.values().length)];
            int busNumber = rand.nextInt(900) + 100;
            int rootNumber = rand.nextInt(10) + 1;
            int startYear = rand.nextInt(20) + 2005;
            int kmDriven = rand.nextInt(200000);
            buses[i] = new Bus(surname, name, busNumber, rootNumber, mark, startYear, kmDriven);
        }
        showAll();
        //System.out.println("\nRoute = 5");
        //for(Bus b : buses)
       // {if(b.routeNumber == 5)
        //        b.print();}
        while(true)
        {
             System.out.println("1-show all\n 2-show all above x KM\n3- show all busses > x years\n4- add new bus\n5-exit");
            String input = scanner.next();
            switch(input)
            {
                case "1":{
                 showAll();
                break;}
                case "2":{displaybyDistance(); break;}
                case "3":{displaybyYears(); break;}
                case "4":{
                    //Add();
                    break;}
                case "5":return;
                default: {System.out.println("input error");break;}

            }
        }

    }
    static void showAll()
    {
        System.out.println("Name    Surname     Bus#   Route  Mark       Year   KM");
        for (Bus b : buses)
            b.print();

    }
    static void displaybyDistance()
    {
        System.out.println("min distance(KM):");
        int minKM=scanner.nextInt();
        boolean was=false;
        for (Bus b : buses)
        {
            if(b.kmDriven >=minKM)
            {b.print();was=true;}
        }
        if(!was)System.out.println("no busses with distance driven above "+minKM);
    }
    static void displaybyYears()
    {
        System.out.println("min years:");
        int minYears=scanner.nextInt();
        System.out.println("\n> "+minYears+" years");
        boolean was=false;
        for(Bus b : buses)
        {
            if(LocalDate.now().getYear()-b.startYear >= 10)
            {b.print();was=true;}
            if(!was)System.out.println("no busses with explotation years > minYears");
        }
    }
    /*static void Add()
    {
        int i =0;
        foreach(enum e in Surnames)
        {
            System.out.println(i+"-"+e);
        }
        while(true)
        {
            int input=scanner.nextInt();
            Surname surname = Surname.input;
        }
        foreach(enum e in Surnames)
        {
            System.out.println(i+"-"+e);
        }

        while(true)
        {
            int input=scanner.nextInt();
            Name name = Surname.input;
        }
        while(true)
        {
            System.out.println("bus number:");
            int busNumber = scanner.nextInt();
        }
        while(true)
        {
            System.out.println("root number:");
            int rootNumber =scanner.nextInt();
        }
        foreach(enum e in Marks)
        {
            System.out.println(i+"-"+e);
        }

        while(true)
        {
            int input=scanner.nextInt();
            Marks mark = Marks.input;
        }

        while(true)
        {
            System.out.println("Year since bus is working:");
            int rootNumber = scanner.nextInt();
        }
        while(true)
        {
            System.out.println("Km driven:");
            int rootNumber =scanner.nextInt();
        }
        buses[i] = new Bus(surname, name, busNumber, rootNumber, mark, startYear, kmDriven);
    }*/
}

class Bus
{
    Surname surname;
    Names name;
    int busNumber;
    int routeNumber;
    Marks mark;
    int startYear;
    int kmDriven;

    Bus(Surname surname, Names name, int busNumber, int routeNumber, Marks mark, int startYear, int kmDriven)
    {
        this.surname = surname;
        this.name = name;
        this.busNumber = busNumber;
        this.routeNumber = routeNumber;
        this.mark = mark;
        this.startYear = startYear;
        this.kmDriven = kmDriven;
    }

    public void print()
    {
        System.out.printf("%-10s %-8s %-6d %-6d %-10s %-6d %-8d\n",
                name, surname, busNumber, routeNumber, mark, startYear, kmDriven);
    }
}


enum Surname
        {
            Johnson,
                    Tomson,
            Alison,
            Jackson,
            Allen,
            Baetman,
            Holland,
            Barns,
            Roggers,
            Petterson,
            Wilson
        };
    enum Names
    {
        John,
                Tom,
        Elizabeth,
        Jerry,
        William,
        Jack,
        Jimmy,
        Donald,
        Marie,
        Sophie,
        Hope
    };
enum Marks
    {
        Reno,
                Porche,
        Mersecedes,
        Volvo
    };
