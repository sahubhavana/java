class Solution {
    public String reversePrefix(String word, char ch) {
        StringBuilder ans=new StringBuilder();
        boolean a=false;
        for(int i=0;i<word.length();i++){
            if(word.charAt(i)==ch){
                a=true;
                for(int j=i;j>=0;j--){
                    ans.append(word.charAt(j));
                }
            for(int k=i+1;k<word.length();k++){
                ans.append(word.charAt(k));
            }
            break;
            }
        }
        if(a==true){
            return ans.toString();
        }
        return word;
    }
}
