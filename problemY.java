import java.util.Scanner;
public class problemY {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        long A = sc.nextInt();
        long B = sc.nextInt();
        long C = sc.nextInt();
        long D = sc.nextInt();
        long ans = (A%100)*(B%100)*(C%100)*(D%100);
        ans=ans%100;
        System.out.printf("%02d",ans);
   }
 
}
