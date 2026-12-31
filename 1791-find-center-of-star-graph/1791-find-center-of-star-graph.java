class Solution {
    public int findCenter(int[][] edges) {
        int n = edges.length;
        int a = edges[0][0] , b = edges[0][1] , c = edges[1][0] , d = edges[1][1];
        if( (a == c ) || (a == d) ) return a;
        else return b;

        
    }
}