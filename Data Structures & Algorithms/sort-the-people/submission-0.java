
class Solution {
    public String[] sortPeople(String[] names, int[] heights) {

        int n = names.length;
        Integer[] index = new Integer[n];

        for (int i = 0; i < n; i++) {
            index[i] = i;
        }

        // Indices ko height ke descending order mein sort karo
        Arrays.sort(index, (a, b) -> heights[b] - heights[a]);

        // Sorted order mein names store karne ke liye array
        String[] result = new String[n];

        for (int i = 0; i < n; i++) {

            // Sorted index se original name nikaalo
            result[i] = names[index[i]];
        }

        return result;
    }
}