package org.example.starPattern;

public class Triangle {

    void triangle(){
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
    }
}
