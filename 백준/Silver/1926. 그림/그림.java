//  그림

import java.util.*;
import java.io.*;

class Main {
  static int n, m, count, max;
  static int[][] drawing;
  static ArrayDeque<int[]> queue;
  static boolean[][] visited;

  public static int bfs(int sr, int sc) {
    int size = 0;
    queue.offer(new int[]{sr, sc});
    visited[sr][sc] = true;

    int[] dr = {-1, 1, 0, 0};
    int[] dc = {0, 0, -1, 1};

    while(!queue.isEmpty()) {
      int[] cur = queue.poll();
      size++;
      int r = cur[0];
      int c = cur[1];

      for(int d = 0; d < 4; d++) {
        int nr = r + dr[d];
        int nc = c + dc[d];

        if(nr <= 0 || nr > n || nc <= 0 || nc > m) {
          continue;
        }

        if(visited[nr][nc]) {
          continue;
        }

        if(drawing[nr][nc] == 0) {
          continue;
        }

        visited[nr][nc] = true;     // 넣는 순간 방문 처리
        queue.offer(new int[]{nr, nc});
      }

    }

    return size;

  }

  public static void main(String[] args) throws Exception {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    n = Integer.parseInt(st.nextToken());
    m = Integer.parseInt(st.nextToken());
    drawing = new int[n + 1][m + 1];
    count = 0;
    max = 0;

    for(int i = 1; i <= n; i++) {
      st = new StringTokenizer(br.readLine());
      for(int j = 1; j <= m; j++) {
        drawing[i][j] = Integer.parseInt(st.nextToken());
      }
    }

    queue = new ArrayDeque<>();
    visited = new boolean[n + 1][m + 1];

    for(int i = 1; i <= n; i++) {
      for(int j = 1; j <= m; j++) {
        if(drawing[i][j] == 1 && !visited[i][j]) {
          count++;
          max = Math.max(max, bfs(i, j));
        }
      }
    }

    System.out.println(count);
    System.out.println(max);





  }
}