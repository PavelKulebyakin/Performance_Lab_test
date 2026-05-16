import java.util.ArrayList;
import java.util.List;

import static java.lang.Integer.parseInt;

public class task1 {
    public static List<List<Integer>> solution(int n1, int m1, int n2, int m2) {
        List<Integer> path1 = new ArrayList<>();
        List<Integer> path2 = new ArrayList<>();

        boolean done1 = false;
        boolean done2 = false;

        int i1 = 0, i2 = 0;

        while (!done1 || !done2) {
            if (!done1) {
                path1.add(i1 + 1);
                i1 = (i1 + m1 - 1) % n1;
                if (i1 == 0) done1 = true;
            }
            if (!done2) {
                path2.add(i2 + 1);
                i2 = (i2 + m2 - 1) % n2;
                if (i2 == 0) done2 = true;
            }
        }

        return List.of(path1, path2);
    }

    public static void main(String[] args) {
        int n1 = parseInt(args[0]);
        int m1 = parseInt(args[1]);
        int n2 = parseInt(args[2]);
        int m2 = parseInt(args[3]);

        List<List<Integer>> result = solution(n1, m1, n2, m2);

        for (List<Integer> path : result) {
            for (int next: path) {
                System.out.print(next);
            }
        }
    }
}
