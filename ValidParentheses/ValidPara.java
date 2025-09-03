package org.example.ValidParentheses;

import java.util.Arrays;
import java.util.Stack;

public class ValidPara {

    public static void method(char[] array) {

        Stack<Character> stack = new Stack<>();

        for (char c : array) {
          if(c=='(' || c=='{' || c=='[') {
              stack.push(c);
          }else if(c==')' || c=='}' || c==']') {
              stack.pop();
          }
        }
        if(stack.isEmpty()) {
            System.out.println("valid palindrome");
        }
        else {
            System.out.println("not ]valid palindrome");
        }
    }
}
