class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int max_2 =  -1;
        for(int i =0;i<s.length();i++){
            if(Character.isDigit(s.charAt(i))){
                int x = s.charAt(i) - '0';
                if(x>max){
                    max_2 = max;
                    max = x;
                }else if(x <max && x>max_2){
                    max_2 = x;
                }
            }
        }
        return max_2;
    }
}