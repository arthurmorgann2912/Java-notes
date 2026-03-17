package pattern;

import java.util.Scanner;

public class revrtr {
        public static void main(String[] args) {
        Scanner ray=new Scanner(System.in);
        int x=ray.nextInt();
        for(int i=1;i<=x;i++){
            for(int j=1;j<=x-i+1;j++){
                System.out.print("* " );
            }
            System.out.println();
        }
    }
}
