//  스택 수열

import java.util.*;
import java.io.*;

class Main {

  public static void main(String[] args) throws IOException{
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int N = Integer.parseInt(br.readLine());
    int[] arr = new int[N];
    for(int i = 0; i < N; i++) {
      arr[i] = Integer.parseInt(br.readLine());
    }
    ArrayDeque<Integer> stack = new ArrayDeque<>();
    StringBuilder sb = new StringBuilder();
    int point = 0;
    int num = 1;
    while(point < N) {
      if(stack.isEmpty() || stack.peek() < arr[point]) {
        stack.push(num++);
        sb.append('+').append('\n');
      }
      else if(stack.peek() == arr[point]){
        stack.pop();
        sb.append('-').append('\n');
        point++;

      }
      else {
        System.out.println("NO");
        return;
      }
    }
    System.out.println(sb);
  }
}