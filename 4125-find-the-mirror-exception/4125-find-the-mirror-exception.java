class Solution {
    public int findMirrorException(int[] nums) {

        HashSet <Integer> set = new HashSet<>() ;

        for(int x : nums){
            set.add(x);
        }

        for(int x : set){
            int rev = revs(x) ;

            if(!set.contains(rev)) return x ;
        }

        return -1 ;
    }

    public int revs(int x) {
        int rev = 0 ;

        while(x > 0){
            rev = rev * 10 + x%10 ;
            x/=10 ;
        }

        return  rev ;
    }
}