import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public abstract class CalendarItem{
    protected String title;
    protected LocalDate calendarDate;
    protected LocalTime startTime;
    protected LocalTime endTime;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public LocalDate getCalendarDate() {
        return calendarDate;
    }

    public void setCalendarDate(LocalDate calendarDate) {
        this.calendarDate = calendarDate;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    //default constructor
    public CalendarItem(){
        this.title="N/A";
        this.calendarDate=LocalDate.now();
        this.startTime=null;
        this.endTime=null;
    }

    DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    DateTimeFormatter timeFormat= DateTimeFormatter.ofPattern("HH:mm");

    public CalendarItem(String title, String calendarDate){
        this.title=title;
        this.calendarDate=LocalDate.parse(calendarDate,dateFormat);
        this.startTime=null;
        this.endTime=null;
    }

    public CalendarItem(String title, String calendarDate, String startTime, String endTime){
        this.title=title;
        this.calendarDate=LocalDate.parse(calendarDate,dateFormat);
        this.startTime=LocalTime.parse(startTime,timeFormat);
        this.endTime=LocalTime.parse(endTime,timeFormat);
    }

    public String toString(){
        if (startTime==null){
            return title + " on " + calendarDate.toString();
        } else {
            return title + " on "
            + calendarDate.toString() + " from "
            + startTime.format(timeFormat) + " to " 
            + endTime.format(timeFormat);
        }
    }

    public void edit (Scanner sc){
        System.out.println("Enter new title:");
        String newTitle = sc.nextLine();
        if (!newTitle.isEmpty()){
            this.title=newTitle;
        }

        System.out.println("Enter new date:");
        String newDate = sc.nextLine();
        if (!newDate.isEmpty()){
            this.calendarDate=LocalDate.parse(newDate,dateFormat);
        }

        System.out.println("Enter new start time:");
        String newStartTime = sc.nextLine();
        if (!newStartTime.isEmpty()){
            this.startTime=LocalTime.parse(newStartTime,timeFormat);
        }

        System.out.println("Enter new end time:");
        String newEndTime=sc.nextLine();
        if (!newEndTime.isEmpty()){
            this.endTime=LocalTime.parse(newEndTime,timeFormat);
        }
    }
    
}