// Last updated: 22/12/2026, 14:57:28
1class Solution {
2    public int romanToInt(String s) {
3        int tot=0;
4        for(int i=0;i<s.length();i++){
5            int curr=value(s.charAt(i));
6            if(i+1<s.length()&&curr<value(s.charAt(i+1))){
7                tot-=curr;
8            }else{
9                tot+=curr;
10            }
11        }
12        return tot;
13    }
14    private int value(char c) {
15        switch(c){
16            case 'I':return 1;
17            case 'V':return 5;
18            case 'X':return 10;
19            case 'L':return 50;
20            case 'C':return 100;
21            case 'D':return 500;
22            case 'M':return 1000;
23            default:return 0;
24        }        
25    }
26}
27 