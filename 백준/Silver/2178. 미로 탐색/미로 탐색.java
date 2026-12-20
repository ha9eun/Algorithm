//  미로 탐색

import java.util.*;
import java.lang.*;
import java.io.*;

class Main {


  public static void main(String[] args) throws Exception {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    int N = Integer.parseInt(st.nextToken());
    int M = Integer.parseInt(st.nextToken());

    ArrayDeque<int[]> queue = new ArrayDeque<>();
    boolean[][] visited = new boolean[N + 1][M + 1];
    int[][] road = new int[N + 1][M + 1];

    for(int i = 1; i <= N; i++) {
      String line = br.readLine();
      for(int j = 1; j <= M; j++) {
        road[i][j] = line.charAt(j - 1) - '0';
      }
    }
    visited[1][1] = true;
    queue.offer(new int[]{1, 1});

    int[] dr = {1, -1, 0, 0};
    int[] dc = {0, 0, 1, -1};

    while(!queue.isEmpty()) {
      int[] cur = queue.poll();
      int r = cur[0];
      int c = cur[1];


      for(int d = 0; d < 4; d++) {
        int nr = r + dr[d];
        int nc = c + dc[d];

        if(nr <= 0 || nr > N || nc <= 0 || nc > M) {
          continue;
        }

        if(road[nr][nc] == 0 || visited[nr][nc]) {
          continue;
        }

        visited[nr][nc] = true;
        road[nr][nc] = road[r][c] + 1;
        queue.offer(new int[]{nr, nc});

      }

    }

    System.out.println(road[N][M]);

  }
}