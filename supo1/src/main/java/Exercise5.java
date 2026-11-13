/*
The original code does not work because Java passes only by value.
So the values of a and b in vectorAdd are copies, and the original value is not modified.
*/

public class Exercise5 {
    public static void vectorAdd(int []xy, int []dxy) {
        xy[0] += dxy[0];
        xy[1] += dxy[1];
    }

    public static void main(String args[]) {
        int []ab = {0, 2};
        int []dab = {1, 1};
        vectorAdd(ab, dab);
        System.out.println(ab[0] + " " + ab[1]);
    }
}
