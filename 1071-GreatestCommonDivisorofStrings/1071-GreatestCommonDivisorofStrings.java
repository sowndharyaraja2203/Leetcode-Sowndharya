// Last updated: 22/12/2026, 16:27:15
1class Solution {
2    public String gcdOfStrings(String str1, String str2) {
3        if(!(str1+str2).equals(str2+str1)){
4            return "";
5        }
6        int gcd=gcd(str1.length(),str2.length());
7        return str1.substring(0,gcd);
8    }
9    public int gcd(int a,int b){
10        if(b==0){
11            return a;
12        }
13        return gcd(b,a%b);
14    }
15}
16        