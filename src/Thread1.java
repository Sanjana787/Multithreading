//public class Thread1 {
////     static class MyThread1 extends Thread {
////        @Override
////        public void run() {
////            System.out.print("This is my thread 1 :"+ Thread.currentThread().getName());
////        }
////    }
//
//    static class MyThread1 implements Runnable{
//        @Override
//        public void run() {
//            System.out.print("This is "+ Thread.currentThread().getName());
//        }
//    }
//    public static void main(String[] args) {
//        Thread1 t = new Thread1();
//        System.out.println("this is main thread :"+Thread.currentThread().getName());
//        new Thread(new MyThread1()).start();
//
//    }
//}
