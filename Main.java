import java.util.ArrayList;
import java.util.Scanner;

public class Main{
    private static Scanner sc;
    private static ArrayList <CalendarItem> calendarList=new ArrayList<>();
    public static void main(String[] args) {
        calendarList.add(new Event(
            "Christmas Party",
            "25/12/2025",
            "19:00",
            "21:30",
            "ECP chalet"));

        calendarList.add(new Todo(
            "Buy Christmas Gift",
            "20/12/2025"));
        
        displayMenu();
        
    }
    
    public static void displayMenu(){
        sc = new Scanner(System.in);
        int choice = 0;

        while (choice!=5){
            System.out.println("=== Menu ===");
            System.out.println("1. View All Calendar Items");
            System.out.println("2. Add Calendar Item");
            System.out.println("3. Edit Calendar Item");
            System.out.println("4. Delete Calendar Item");
            System.out.println("5. Set Recurrence for a Todo");
            System.out.println("6. Exit");
            System.out.println();
            System.out.println("Enter your choice:");

            choice=sc.nextInt();
            sc.nextLine();

            if (choice==1){
                System.out.println();
                displayCalendarItems();
            } else if (choice ==2){
                System.out.println();
                addCalendarItem();
                System.out.println();
            } else if (choice==3){
                System.out.println();
                editCalendarItem();
            } else if (choice==4){
                System.out.println();
                deleteCalendarItem();
                System.out.println("Item has been removed");
            } else if (choice==5){
                setRecurrence();
            } else if (choice==6){
                System.out.println();
                System.out.println("Goodbye!");
            } else {
                System.out.println();
                System.out.println("Invalid Input");
            }
        }
    }

    public static void displayCalendarItems(){
        System.out.println("===Display All Calendar Items===");
        for (int i=0;i<calendarList.size();++i){
            CalendarItem p = calendarList.get(i);
            int list_num=i+1;
            System.out.print(list_num+". ");
            System.out.println(p);
        }
        System.out.println();
    }

    public static void addCalendarItem(){
        System.out.println("===Add item to calendar===");

        System.out.println("For date (dd/mm/yyyy):");
        String calendarDate = sc.nextLine();
        System.out.println();

        System.out.println("Select type of item to add: ");
        System.out.println("1. Event");
        System.out.println("2. Todo"); 
        int selected=sc.nextInt();
        sc.nextLine();
        System.out.println();

        System.out.println("Add title:");
        String title=sc.nextLine();
        System.out.println();

        System.out.println("Add start time in 24h format (hh:mm):");
        String startTime = sc.nextLine();
        System.out.println();

        String endTime="";
        if (!startTime.isEmpty()){
            System.out.println("Add end time in 24h format (hh:mm)");
            endTime = sc.nextLine();
        }
        
        if (selected == 1){
            System.out.println("Add location:");
            String location = sc.nextLine();

            Event newItem;
            if (startTime.isEmpty()){
                newItem = new Event(title, calendarDate,location);
            } else {
                newItem= new Event(title, calendarDate, startTime, endTime, location);
            }
            calendarList.add(newItem);
        } else if (selected==2){
            Todo newItem;
            if (startTime.isEmpty()){
                newItem = new Todo(title, calendarDate);
            } else {
                newItem= new Todo(title, calendarDate, startTime, endTime, "To do");
            }
            calendarList.add(newItem);
        }
        
        System.out.println("Item added successfully!");
        System.out.println();
        displayCalendarItems();
        System.out.println();
    }

    public static void editCalendarItem(){
        displayCalendarItems();
        System.out.println("Enter index of item that you would like to modify:");
        int selected=sc.nextInt();
        sc.nextLine();
        CalendarItem editItem = calendarList.get(selected-1);
        editItem.edit(sc);

        System.out.println("Item has been modified");
        System.out.println();
        displayCalendarItems();
        System.out.println();
    }

    public static void deleteCalendarItem(){
        displayCalendarItems();
        System.out.println();
        System.out.println("Enter index of item that you would like to remove:");
        int selected=sc.nextInt();
        sc.nextLine();
        calendarList.remove(selected-1);
        System.out.println();
        System.out.println("Item removed from calendar.");
        displayCalendarItems();
        System.out.println();
    }

    public static void setRecurrence(){
        //display todos 
        System.out.println();
        System.out.println("===Select a To Do item ===");
        ArrayList<Todo>toDos = new ArrayList<>();
        for (CalendarItem p: calendarList){
            if (p instanceof Todo){
                toDos.add((Todo)p);
            }
        }

        for (int i=0;i<toDos.size();++i){
            int index=i+1;
            System.out.println(index + ". " + toDos.get(i));
        }
        
        System.out.println();
        System.out.println("Enter index of todos that you would like to set as recurring:");
        int selected=sc.nextInt();
        sc.nextLine();
        System.out.println();

        System.out.println("Enter recurrence interval (in days):");
        double interval = sc.nextDouble();
        sc.nextLine();
        System.out.println();

        System.out.println("Enter the number of repeats:");
        int repeatCount = sc.nextInt();
        sc.nextLine();
        System.out.println();

        Todo editItem=toDos.get(selected-1);
        editItem.setRecurrence(interval, repeatCount);

        System.out.println("Recurrence set for todo");
        displayCalendarItems();
        System.out.println();


        

    }
}   