package org.example.factoryPattern;

public class Factory {

    public OS getFactory(String type){
        if (type.equalsIgnoreCase("ios")){
           return new IOS();
        }
        else if (type.equalsIgnoreCase("android")){
            return new Android();
        }
        else {
            return null;
        }
    }
}
