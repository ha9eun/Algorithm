//  N과 M (1)

import java.util.*;
import java.lang.*;
import java.io.*;

class Main {
  static int N, M;
  static int[] nums;
  static boolean[] used;
  static StringBuilder sb = new StringBuilder();

  static void bfs(int len) {
    if(len == M) {
      for(int i = 0; i < M; i++) {
        sb.append(nums[i] + " ");
      }
      sb.append("\n");
      return;
    }

    for(int j = 0; j < N; j++) {
      if(used[j]) continue;
      used[j] = true;
      nums[len] = j + 1;
      bfs(len + 1);
      used[j] = false;
    }
  }



  public static void main(String[] args) throws Exception{
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    N = Integer.parseInt(st.nextToken());
    M = Integer.parseInt(st.nextToken());
    nums = new int[N];
    used = new boolean[N];
    bfs(0);
    System.out.print(sb);

  }
}