import java.util.*;

public class Main {
    public static void main(String[] args) {
      String str = "rathinum";
      str = str.replace('a', 'y');
      str = str.toUpperCase();
      for(int i = 0; i < str.length() ;i++){
        System.out.println(str.charAt(i));
      }
      System.out.println(str.length());
         }
}
