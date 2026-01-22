import java.util.concurrent.*;
import java.util.*;
public class Callableuse {
    public static void main(String[] args) throws ExecutionException, InterruptedException{
        ExecutorService execute =  Executors.newFixedThreadPool(2);
        Callable <Integer> callable1 = () -> {
            System.out.println("Hello thread 1");
            return 1;
        };
        Callable<Integer> callable2 = () ->{
            System.out.println("Hello thread 2");
            return 2;
        };
        Callable<Integer> callable3=() ->{
            System.out.println("Hello thread 3");
            return 3;
        };

        List<Callable<Integer>> list = Arrays.asList(callable1,callable2,callable3);
        List<Future <Integer>> futures = execute.invokeAll(list);
        execute.shutdown();
    }
}
