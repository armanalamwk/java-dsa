class Solution {
    public int minLights(int[] lights) {
        int n=lights.length;
        int pfx[]=new int[n+1];

        for(int i=0; i<n; i++){
            if(lights[i]>0){
                int st=Math.max(0, i-lights[i]);
                int end=Math.min(n-1,i+lights[i]);

                pfx[st]++;
                pfx[end+1]--;
            }
        }

        for(int i=1; i<n; i++){
        pfx[i]+=pfx[i-1];
        }

        int add=0;
        int i=0;
        while(i<n){
            if(pfx[i]>0) {
                i++;
            }else{
                add++;
                i+=3;
            }
        }
        return add;

        
    }
}