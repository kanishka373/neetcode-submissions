

class Solution {
    public int carFleet(int target, int[] position, int[] speed) {

        // Total cars ki count
        int n = position.length;

        // 2D array banaya jisme har car ki position aur speed store hogi
        int[][] cars = new int[n][2];

        // Har car ki position aur speed ko pair mein store karo
        for (int i = 0; i < n; i++) {
            cars[i][0] = position[i];
            cars[i][1] = speed[i];
        }

        // Cars ko position ke descending order mein sort karo
        Arrays.sort(cars, (a, b) -> b[0] - a[0]);

        // Stack mein har fleet ka target tak pahunchne ka time store hoga
        Stack<Double> stack = new Stack<>();

        // Har car ko check karenge
        for (int i = 0; i < n; i++) {

            // Current car ko target tak pahunchne mein kitna time lagega
            double time = (double) (target - cars[i][0]) / cars[i][1];

            // Agar stack empty hai toh pehli fleet banao
            // Ya current car ka time aage wali fleet se zyada hai
            // Toh ye car us fleet ko catch nahi kar sakti
            if (stack.isEmpty() || time > stack.peek()) {

                // Nayi fleet ka time stack mein store karo
                stack.push(time);
            }

            // Agar time <= stack.peek() hai
            // Toh current car aage wali fleet ko catch kar legi
            // Isliye nayi fleet nahi banayenge
        }

        // Stack mein jitne fleet times hain
        // Utni hi total fleets hongi
        return stack.size();
    }
}
