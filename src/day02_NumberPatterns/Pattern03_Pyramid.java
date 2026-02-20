package day02_NumberPatterns;

import java.util.Scanner;

public class Pattern03_Pyramid {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int n=sc.nextInt();

        int i,j,k,ans;

        //Merge left and right triangle
        //remove center column in either left or right triangle

        for(i=1;i<=n;i++)
        {
            ans=i;

            for(k=1;k<=n-i;k++)
            {
                System.out.print(" ");
            }
            for(j=1;j<i;j++)
            {
                System.out.print(ans);
                ans--;
            }
            for(j=1;j<=i;j++)
            {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
