package pattern;

import java.util.Scanner;

public class numrtr {
    public static void main(String[] args) {
        Scanner ray=new Scanner(System.in);
        int x=ray.nextInt();
        for(int i=1;i<=x;i++){
            for(int j=1;j<=i;j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
