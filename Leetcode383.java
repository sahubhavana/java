class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        boolean ans=true;
        int[] fr=new int[26];
        for(int i=0;i<magazine.length();i++){
            int x=magazine.charAt(i)-'a';
            fr[x]++;
        }
        for(int i=0;i<ransomNote.length();i++){
            int x=ransomNote.charAt(i)-'a';
            if(fr[x]==0){
                return false;
            }
        
        fr[x]--;
        }
     return true;
    }
}
