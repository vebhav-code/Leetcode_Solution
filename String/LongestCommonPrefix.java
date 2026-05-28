class Solution {
    public String longestCommonPrefix(String[] strs) {

        if(strs.length==0){
            return "";
        }

        int len = strs[0].length();

        StringBuilder sb = new StringBuilder();

        for(int i=1;i<strs.length;i++){
            if(len>strs[i].length()){
                len = strs[i].length();
            }

        }

        for(int i=0;i<len;i++){

            char ch = strs[0].charAt(i);

            for(int j=0;j<strs.length;j++){

                if(strs[j].charAt(i)!= ch){
                    return sb.toString();
                }
            }
            sb.append(ch);

        }
        return sb.toString();

    }
}
