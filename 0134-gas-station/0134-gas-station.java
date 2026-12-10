class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int totalGas = 0;
        int totalCost = 0;
        int currentTank = 0;
        int startIndex = 0;

        for (int i = 0; i < gas.length; i++) {
            totalGas += gas[i];
            totalCost += cost[i];
            
            // Calculate net gas left after traveling from station i to i + 1
            currentTank += gas[i] - cost[i];

            // If tank drops below 0, we cannot reach station i + 1 from startIndex
            if (currentTank < 0) {
                // Reset the starting station to the next station
                startIndex = i + 1;
                // Empty the tank for the new starting point
                currentTank = 0;
            }
        }

        // If total gas is less than total cost, completing the circuit is impossible
        if (totalGas < totalCost) {
            return -1;
        }

        return startIndex;
    }
}