package org.example.starPattern;

public class Diamond {
    public static void diamond() {
        int num=8;
        for(int i=1;i<num;i++){
            for (int j=0;j<=num-i;j++){
                System.out.print(" ");
            }

            for(int k=0;k<2*i-1;k++){
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i=num;i>0;i--){
            for (int j=0;j<=num-i;j++){
                System.out.print(" ");
            }

            for(int k=2*i-1;k>0;k--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    }

