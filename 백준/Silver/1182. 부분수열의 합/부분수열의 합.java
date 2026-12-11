import java.io.*;
import java.util.*;

public class Main {
    static int N, S, count;
    static int[] nums;

    static void dfs(int idx, int sum) {
        if (idx == N) {
            if (sum == S) count++;
            return;
        }
        dfs(idx + 1, sum + nums[idx]); // 현재 원소를 포함
        dfs(idx + 1, sum);             // 현재 원소를 미포함
    }

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        N = Integer.parseInt(st.nextToken());
        S = Integer.parseInt(st.nextToken());

        nums = new int[N];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < N; i++) nums[i] = Integer.parseInt(st.nextToken());

        dfs(0, 0);

        if (S == 0) count--; // 아무것도 고르지 않은 공집합 제외
        System.out.println(count);
    }
}