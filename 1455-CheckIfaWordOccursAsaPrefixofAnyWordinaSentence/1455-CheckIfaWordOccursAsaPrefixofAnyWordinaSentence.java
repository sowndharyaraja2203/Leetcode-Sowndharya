// Last updated: 22/12/2026, 23:04:00
1class Solution {
2    public int isPrefixOfWord(String sentence, String searchWord) {
3        String[] words=sentence.split(" ");
4        for(int i=0;i<words.length;i++){
5            if(words[i].startsWith(searchWord)){
6                return i+1;
7            }
8        }
9        return -1;
10    }
11}