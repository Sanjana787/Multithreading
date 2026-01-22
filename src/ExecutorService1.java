import java.util.concurrent.*;

public class ExecutorService1{
    public static void main(String[] args) throws ExecutionException,InterruptedException{
        ExecutorService executor = Executors.newSingleThreadExecutor();
        Future<?> future =executor.submit(()->System.out.println("Hello"));
        future.get();
        executor.shutdown();
    }
}
