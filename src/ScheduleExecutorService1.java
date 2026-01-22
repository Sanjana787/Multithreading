import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.*;

public class ScheduleExecutorService1 {
    public static void main(String[] args) {
        ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
        scheduler.scheduleAtFixedRate(
                ()-> System.out.println("Task executed after every 5 seconds !"),5,5,TimeUnit.SECONDS);
        scheduler.scheduleWithFixedDelay(
                ()-> System.out.println("Task executed after every 5 seconds !"),5,5,TimeUnit.SECONDS);
        scheduler.schedule(()->{
            System.out.println("Initiating Shutdown....");
            scheduler.shutdown();
        },20,TimeUnit.SECONDS);
    }
}
