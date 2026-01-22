import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Executor {
     static int factorial(int i){
        if(i==0 || i==1){
            return 1;
        }
        return factorial(i-1)*(i);
    }
    public static void main(String[] args) {
         long time=System.currentTimeMillis();
//         Thread threads[] =new Thread[8];
       ExecutorService executor= Executors.newFixedThreadPool(9);
        for(int i=1;i<5;i++){
            int finalI = i;
            executor.submit(()->{
                long res = factorial(finalI);
                System.out.println(res);
            });
//            threads [i-1] = new Thread(()->{
//                long res = factorial(finalI);
//                System.out.println(res);
//            });
//            threads[i-1].start();

        }   executor.shutdown();
        try{
            executor.awaitTermination(100, TimeUnit.SECONDS);
        }catch(InterruptedException e){
            throw new RuntimeException(e);
        }
        System.out.println("Total time : "+(System.currentTimeMillis()-time));

//        for(Thread thread:threads){
//            try{
//                thread.join();
//            }catch(InterruptedException e){
//                Thread.currentThread().interrupt();
//            }
//        }
    }
}
