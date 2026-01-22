//Count down latch - when we want to make more than one thread completion before the execution of main thread
//countdownlatch is non-reusable
import java.util.concurrent.*;
public class Main {
    public static void main(String[] args) throws ExecutionException, InterruptedException {

        int numberOfServices = 3;
        ExecutorService execute = Executors.newFixedThreadPool(2);
        CountDownLatch latch = new CountDownLatch(numberOfServices);
        execute.submit(new DependentService(latch));
        execute.submit(new DependentService(latch));
        execute.submit(new DependentService(latch));

        latch.await();
        System.out.println("Main thread");
        execute.shutdown();
//        Future<String> future1 = execute.submit(new DependentService());
//        Future<String> future2 = execute.submit(new DependentService());
//        Future<String> future3 = execute.submit(new DependentService());
//
//        future1.get();
//        future2.get();
//        future3.get();
//
//        System.out.println("All dependent services finished. Starting main service....");
//        execute.shutdown();
    }
}

class DependentService implements Callable<String>{
    private final CountDownLatch latch;
    public DependentService(CountDownLatch latch) {
        this.latch = latch;
    }
    @Override
    public String call() throws Exception {
       try{
           System.out.println(Thread.currentThread().getName() +" service started");
           Thread.sleep(2000);
       }finally {
           latch.countDown();
       }
        return "Hello World";
    }
}
