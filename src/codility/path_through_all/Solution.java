package codility.path_through_all;

public class Solution {
    public boolean solution (int N, int [] A, int []B) {
        // check edge case, if number of edge < N - 1 => return false;

        if (A.length < N - 1) return false;

        // For loop and check abs
        // Cause for loop from 0 -> A. length - 1 , so the complexity : O(M) time ,
        // and just have a variable (consecutive) to store counting => O(1) space
        int consecutive = 0;
        for (int k = 0; k <A.length - 1; k ++ ){
            if (Math.abs(A[k]- B[k]) == 1) consecutive ++;
        }
        return N == consecutive +1;
    }

    // Test
    static void main() {
        var s= new Solution();

        int N = 4;
        var A1 = new int [] {1, 2, 4, 4, 3};
        var B1 = new int [] {2, 3 , 1 , 3, 1};

        boolean r1= s.solution(N, A1, B1);

        System.out.println("have path ? : " + r1);

        var A2 = new int [] {1, 2, 1, 3};
        var B2 = new int [] {2, 4, 3, 4};

        boolean r2= s.solution(N, A2, B2);

        System.out.println("have path ? : " + r2);
    }

}


