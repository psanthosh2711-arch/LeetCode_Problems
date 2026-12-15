class Solution {
    public int findContentChildren(int[] g, int[] s) {
        Arrays.sort(g);
        Arrays.sort(s);
        int first=0;
        int second=0;
        while(second<s.length && first<g.length){
            if(s[second]>=g[first]){
                second=second+1;
                first=first+1;
            }
            else{
                second=second+1;
            }
        }
        return first;
    }
}