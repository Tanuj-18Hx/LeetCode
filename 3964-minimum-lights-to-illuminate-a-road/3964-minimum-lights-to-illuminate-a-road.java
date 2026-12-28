class Solution {
    public int minLights(int[] lights) {
        int n = lights.length ;
        int [] dif = new int[n] ;

        for(int i = 0 ; i < n ; i++){
            int f  = lights[i] ;
            if(f>0){
                int l = Math.max(0,i-f);
                int r = Math.min(n-1,i+f) ;

                dif[l]++;
                if(r + 1 < n){
                    dif[r + 1]-- ;
                }
            }
        }

        int lit = 0 ;
        int dark = 0 ;
        int ans = 0 ;



        for(int i = 0 ; i < n ; i++){
            lit+=dif[i] ;
            if(lit == 0){
                dark++ ;
            }else{
                ans +=  (dark+2)/3 ;
                dark = 0 ;

            }
        }

        ans+= (dark+2)/3 ;
        return ans ;
        
    }
}