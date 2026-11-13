public class Exercise4 {
    public static int sum(int[] a) {
        int n = a.length;

        int i = 0, ans = 0;
        while (i < n) {
            ans += a[i];
            i++;
        }

        return ans;
    }

    public static int[] cumsum(int[] a) {
        int n = a.length;
        if (n == 0) return new int[0];

        int []ans = new int[n];
        ans[0] = a[0];

        for (int i = 1; i < n; i++) ans[i] = ans[i-1] + a[i];
        return ans;
    }

    public static int[] positives(int[] a) {
        int n = a.length;

        int cnt = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] > 0) cnt++;
        }

        int []ans = new int[cnt];
        int ptr = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] > 0) ans[ptr++] = a[i];
        }

        return ans;
    }

    public static void printArr(int []a) {
        for (int i = 0; i < a.length; i++) {
            System.out.printf("%d ", a[i]);
        }
        System.out.println();
    }

    public static void main(String []args) {
        int []a = {4, 5, -1, 4, -2};
        printArr(a);
        System.out.println(sum(a));
        printArr(cumsum(a));
        printArr(positives(a));
    }
}