import java.util.Scanner;
public class Todo extends CalendarItem{
    private String status;
    private boolean isRecurring;
    private double interval;
    private int repeatCount;
    
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public boolean isRecurring() {
        return isRecurring;
    }

    public void setRecurring(boolean isRecurring) {
        this.isRecurring = isRecurring;
    }

    public double getInterval() {
        return interval;
    }

    public void setInterval(double interval) {
        this.interval = interval;
    }

    public int getRepeatCount() {
        return repeatCount;
    }

    public void setRepeatCount(int repeatCount) {
        this.repeatCount = repeatCount;
    }

    public Todo(){
        super();
        this.status="To do";
        this.isRecurring=false;
        this.interval=0;
        this.repeatCount=0;
    }

    public Todo(String title, String calendarDate){
        super(title, calendarDate);
        this.status="To do";
        this.isRecurring=false;
        this.interval=0;
        this.repeatCount=0;
    }

    public Todo(String title, String calendarDate, String startTime, String endTime, String status){
        super(title, calendarDate, startTime, endTime);
        this.status=status;
        this.isRecurring=false;
        this.interval=0;
        this.repeatCount=0;
    }

   @Override 
   public String toString(){ 
        if (isRecurring){ 
            String recurringRemark = "| Recurs every " + interval + " days for " + repeatCount + " times";
            return "[" + status + "] " + super.toString() + recurringRemark; 
        } else {
            return "[" + status + "] " + super.toString();
        }
    }

    @Override
    public void edit(Scanner sc){
        super.edit(sc);

        System.out.println("Enter new status:");
        String newStatus=sc.nextLine();
        if (!newStatus.isEmpty()){
            this.status=newStatus;
        }
    }

    public void setRecurrence (double interval, int repeatCount){
        this.isRecurring=true;
        this.interval=interval;
        this.repeatCount=repeatCount;

    }
}