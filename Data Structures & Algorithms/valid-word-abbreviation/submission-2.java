class Solution {
    public boolean validWordAbbreviation(String word, String abbr) {
        int i = 0;
        int j = 0;

        while(i<word.length() && j<abbr.length()){
            char W = word.charAt(i);
            char A = abbr.charAt(j);
            if (Character.isDigit(A)){
                if (A=='0'){
                    return false;
                }
                int curr = 0;

                while (j< abbr.length() && Character.isDigit(abbr.charAt(j))){
                    curr= curr*10+(abbr.charAt(j)-'0');
                    j++;

                }

                i=i+curr;

            }else{
                if(W!=A){
                    return false;
                }
                i++;
                j++;
            }
        }
        return i == word.length() && j ==abbr.length();
    }
}