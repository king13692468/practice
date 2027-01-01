import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();

        // Build each row one by one
        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();

            // First and last element of every row is always 1
            row.add(1);

            // Fill the middle numbers using the previous row
            for (int j = 1; j < i; j++) {
                int sum = triangle.get(i - 1).get(j - 1) + triangle.get(i - 1).get(j);
                row.add(sum);
            }

            // Add the last 1 for rows after the first one
            if (i > 0) {
                row.add(1);
            }

            triangle.add(row);
        }

        return triangle;
    }
}
