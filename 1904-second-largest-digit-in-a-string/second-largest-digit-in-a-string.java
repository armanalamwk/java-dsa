class Solution {
    public int secondHighest(String s) {
        int first=-1;
        int second =-1;

        for(int i=0; i<s.length(); i++){
            char ch=s.charAt(i);
            
            if(Character.isDigit(ch)){
                int curr=ch-'0';
                if(curr>first){
                    second=first;
                    first=curr;

                    
                }else if(curr>second && curr<first){
                    second = curr;
                }


            }
        }
        return second;
    }
}