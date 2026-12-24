// Last updated: 24/12/2026, 14:14:22
1class Solution {
2    public String convert(String s, int numRows) {
3        if (numRows == 1 || s.length() <= numRows) return s;
4        StringBuilder[] rows = new StringBuilder[numRows];
5        for (int i = 0; i < numRows; i++) {
6            rows[i] = new StringBuilder();
7        }
8        int currRow = 0;
9        boolean goingDown = false;
10        for (char c : s.toCharArray()) {
11            rows[currRow].append(c);
12            if (currRow == 0 || currRow == numRows - 1) {
13                goingDown = !goingDown;
14            }
15            currRow += goingDown ? 1 : -1;
16        }
17        StringBuilder result = new StringBuilder();
18        for (StringBuilder row : rows) {
19            result.append(row);
20        }
21        return result.toString();
22    }
23}