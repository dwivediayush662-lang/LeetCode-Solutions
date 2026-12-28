class Solution {
public:
    int minLights(vector<int>& lights) {
        int n = lights.size();
        vector<int> diff(n + 1, 0);
        
        for (int i = 0; i < n; i++) {
            if (lights[i] > 0) {
                int left = max(0, i - lights[i]);
                int right = min(n - 1, i + lights[i]);
                diff[left] += 1;
                diff[right + 1] -= 1;
            }
        }
        
        vector<bool> lit(n, false);
        int currentCoverage = 0;
        for (int i = 0; i < n; i++) {
            currentCoverage += diff[i];
            if (currentCoverage > 0) {
                lit[i] = true;
            }
        }
        
        int extraBulbs = 0;
        int i = 0;
        while (i < n) {
            if (!lit[i]) {
                extraBulbs++;
                i += 3; 
            } else {
                i++;
            }
        }
        
        return extraBulbs;
    }
};