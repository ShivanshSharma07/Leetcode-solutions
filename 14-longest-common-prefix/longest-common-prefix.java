class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        String a1 = strs[0];
        String a2 = strs[strs.length - 1];
        int n = 0;

        while(n < a1.length() && n < a2.length()){
            if(a1.charAt(n)== a2.charAt(n)){
                n++;
            }else{
                break;
            }
        }
        return a1.substring(0,n);
    }
}