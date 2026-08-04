class Solution {
    public String compressedString(String word) {
          StringBuilder comp = new StringBuilder("");
        for(int i=0; i<word.length(); i++){
            int count = 0;
            char ch = word.charAt(i);
            count++;
            while(i<word.length()-1 && word.charAt(i+1) == ch && count < 9){
                count++;
                i++;
            }
            if(count>0){
               comp.append(count);
            }
            comp.append(ch);

        }
        return comp.toString();
        
    }
}