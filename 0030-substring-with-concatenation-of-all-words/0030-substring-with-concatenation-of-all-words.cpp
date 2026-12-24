class Solution {
public:
    vector<int> findSubstring(string s, vector<string>& words) {
        vector<int> result;
        if (s.empty() || words.empty()) {
            return result;
        }

        int wordLen = words[0].size();
        int wordCount = words.size();
        int totalLen = wordLen * wordCount;

        if (s.size() < totalLen) {
            return result;
        }

        unordered_map<string, int> targetCounts;
        for (const string& word : words) {
            targetCounts[word]++;
        }

        for (int offset = 0; offset < wordLen; ++offset) {
            int left = offset;
            int matchedWords = 0;
            unordered_map<string, int> windowCounts;

            for (int right = offset; right + wordLen <= s.size(); right += wordLen) {
                string currentWord = s.substr(right, wordLen);

                if (targetCounts.count(currentWord)) {
                    windowCounts[currentWord]++;
                    matchedWords++;

                    while (windowCounts[currentWord] > targetCounts[currentWord]) {
                        string leftWord = s.substr(left, wordLen);
                        windowCounts[leftWord]--;
                        matchedWords--;
                        left += wordLen;
                    }

                    if (matchedWords == wordCount) {
                        result.push_back(left);
                    }
                } else {
                    windowCounts.clear();
                    matchedWords = 0;
                    left = right + wordLen;
                }
            }
        }

        return result;
    }
};