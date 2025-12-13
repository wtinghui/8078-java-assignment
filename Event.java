import java.util.Scanner;
public class Event extends CalendarItem{
    private String location;

    

    public Event(){
        super();
        this.location="N/A";
    }

    public Event(String title, String calendarDate, String location){
        super(title,calendarDate);
        this.location=location;
    }

    public Event(String title, String calendarDate,
        String startTime, String endTime, String location){
            super(title,calendarDate,startTime,endTime);
            this.location=location;
        }

    @Override
    public String toString(){
        return super.toString()
        + " at " + location;
    }

    @Override
    public void edit(Scanner sc){
        super.edit(sc);

        System.out.println("Enter new location:");
        String newLocation=sc.nextLine();
        if (!newLocation.isEmpty()){
            this.location=newLocation;
        }

    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

}