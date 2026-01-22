//introduced in java 8 to handle asynchronous programming or non-blocking execution


import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableFuture1 {
    public static void main(String[] args) {
        CompletableFuture<String> completableFuture = CompletableFuture.supplyAsync(()->{
            try{
                Thread.sleep(2000);
                System.out.println(Thread.currentThread().getName());
            }catch(Exception e){

            }
            return "ok";
        });

     String s = null;
     try{
         s= completableFuture.get();
     }catch(InterruptedException e){
         throw new RuntimeException(e);
     }catch(ExecutionException e){
         throw new RuntimeException(e);
     }
     System.out.println(s);
        System.out.println("Main");

    }
}
