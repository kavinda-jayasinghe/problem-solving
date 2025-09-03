package org.example.stream;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Stack;

class Main {
    public static Boolean isValid(String strs) {
        Stack<Character> stack = new Stack<>();
        for (char str : strs.toCharArray()) {
            if(str=='['| str=='(' | str=='{' | str=='[' | str=='('){
                stack.push(str);
            }
            else {
                stack.pop();
            }

        }
        if(stack.isEmpty()){
            return true;
        }
        else return false;
    }

    public static void main(String[] args) {
        String strs= "(()[]{}";
        System.out.println(isValid(strs));
//        isValid(strs);
    }

}
