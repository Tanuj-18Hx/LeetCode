class Solution {
    public int minimumTotal(List<List<Integer>> triangle) {
        

        int n = triangle.size() ;

        int [] d = new int [n] ;

        for(int i = 0  ; i < n ; i++){
            d[i] = triangle.get(n-1).get(i) ;
        }

        for(int r = n - 2 ; r >= 0 ; r--){

            for(int c = 0 ; c <= r ; c++){

                d[c] = triangle.get(r).get(c) + Math.min(d[c] , d[c + 1]);
            }
        }

        return d[0] ;
    }
}