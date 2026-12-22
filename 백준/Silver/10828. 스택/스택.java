//  스택

import java.util.*;
import java.io.*;

class Main {

  public static void main(String[] args) throws Exception{
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int N = Integer.parseInt(br.readLine());
    ArrayDeque<Integer> stack = new ArrayDeque<>();
    for(int i = 0; i < N; i++) {
      StringTokenizer st = new StringTokenizer(br.readLine());
      String command = st.nextToken();
      switch (command) {
        case "push":
          stack.push(Integer.parseInt(st.nextToken()));
          break;
        case "pop":
          System.out.println(stack.isEmpty() ? -1 : stack.pop());
          break;
        case "size":
          System.out.println(stack.size());
          break;
        case "empty":
          System.out.println(stack.isEmpty() ? 1 : 0);
          break;
        default:
          System.out.println(stack.isEmpty() ? -1 : stack.peek());
          break;
      }
    }

  }
}