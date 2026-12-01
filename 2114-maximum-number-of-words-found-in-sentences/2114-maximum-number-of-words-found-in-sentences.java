class Solution {
    public int mostWordsFound(String[] sentences) {
        int maxWords = 0;
        for(int i=0;i<sentences.length;i++){
            int count = 0;
            for(int j=0;j<sentences[i].length();j++){
                if(sentences[i].charAt(j)==' '){
                    count++;
                }
                int words = count+1;
                if(words>maxWords){
                    maxWords = words;
                }
            }
        }
        return maxWords;
    }
}