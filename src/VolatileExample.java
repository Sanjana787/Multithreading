class SharedObject {
    private volatile boolean flag = false;
   public void setFlagTrue(){
       flag = true;
   }
   public void printIfFlagTrue(){
    while(!flag){}
       System.out.println("flag is true....");
   }
}

public class VolatileExample {
    public static void main(String[] args) {
      SharedObject sharedObject = new SharedObject();
      Thread writer = new Thread(()->{
          try {
              Thread.sleep(2000);
          } catch (InterruptedException e) {
              Thread.currentThread().interrupt();
          }
          sharedObject.setFlagTrue();
      });
      Thread reader = new Thread(()->sharedObject.printIfFlagTrue());
      writer.start();
      reader.start();
    }
}
