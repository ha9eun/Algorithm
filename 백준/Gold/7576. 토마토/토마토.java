import java.util.*;
import java.io.*;

class Main {
  static int[] dr = {-1, 1, 0, 0};
  static int[] dc = {0, 0, -1, 1};

  public static void main(String[] args) throws Exception {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    int M = Integer.parseInt(st.nextToken());
    int N = Integer.parseInt(st.nextToken());

    int[][] box = new int[N][M];
    ArrayDeque<int[]> queue = new ArrayDeque<>();
    int green = 0;

    for (int i = 0; i < N; i++) {
      st = new StringTokenizer(br.readLine());
      for (int j = 0; j < M; j++) {
        box[i][j] = Integer.parseInt(st.nextToken());
        if (box[i][j] == 1) queue.offer(new int[]{i, j}); // 익은 토마토 전부 먼저 큐에
        else if (box[i][j] == 0) green++;
      }
    }

    if (green == 0) {
      System.out.println(0);
      return;
    }

    int days = 0;
    while (!queue.isEmpty()) {
      int[] now = queue.poll();
      int r = now[0], c = now[1];
      for (int d = 0; d < 4; d++) {
        int nr = r + dr[d];
        int nc = c + dc[d];
        if (nr < 0 || nr >= N || nc < 0 || nc >= M) continue;
        if (box[nr][nc] != 0) continue;
        box[nr][nc] = box[r][c] + 1; // 익은 날짜 기록
        days = box[nr][nc] - 1;      // 시작이 1이므로 -1
        green--;
        queue.offer(new int[]{nr, nc});
      }
    }

    System.out.println(green > 0 ? -1 : days);
  }
}