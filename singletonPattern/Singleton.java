package org.example.singletonPattern;

public class Singleton {

    private Singleton() {} //for restrict the create obg for outside

    static Singleton obj = new Singleton();  //create static obj because it belongs to whole class

    //create static meth.because without creating obj that method can  access
   public static Singleton getInstance(){
       return obj;
   }
}
