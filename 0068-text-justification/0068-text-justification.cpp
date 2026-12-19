class Solution {
public:
    vector<string> fullJustify(vector<string>& words, int maxWidth) {
        vector<string> ans;
        int i = 0, n = words.size();

        while (i < n) {
            int j = i + 1;
            int lineLen = words[i].size();

            // Greedily pack as many words as possible (at least 1 space between words)
            while (j < n && lineLen + 1 + (int)words[j].size() <= maxWidth) {
                lineLen += 1 + words[j].size();
                j++;
            }

            int numWords = j - i;
            int totalChars = 0;
            for (int k = i; k < j; k++) {
                totalChars += words[k].size();
            }

            string line;
            // Last line or single-word line: left-justified
            if (j == n || numWords == 1) {
                for (int k = i; k < j; k++) {
                    if (k > i) line += ' ';
                    line += words[k];
                }
                line.append(maxWidth - line.size(), ' ');
            } else {
                // Distribute spaces evenly; extra spaces go to the leftmost gaps
                int totalSpaces = maxWidth - totalChars;
                int gaps = numWords - 1;
                int baseSpaces = totalSpaces / gaps;
                int extraSpaces = totalSpaces % gaps;

                for (int k = i; k < j - 1; k++) {
                    line += words[k];
                    int spaces = baseSpaces + (k - i < extraSpaces ? 1 : 0);
                    line.append(spaces, ' ');
                }
                line += words[j - 1];
            }

            ans.push_back(line);
            i = j;
        }

        return ans;
    }
};