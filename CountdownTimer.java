import com.sun.tools.javac.Main;

public class CountdownTimer {
  public static void main(String[] args) throws InterruptedException {

    // COUNTDOWN TIMER

    int start = 1;
    int end = 10;

    while(start <= end){
      System.out.println("The bomb will explode in " + end);
      end = end - 1;
      Thread.sleep(1000);
    }
    System.out.println("BOOM!");














  }
}
