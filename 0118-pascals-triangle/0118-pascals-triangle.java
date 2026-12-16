class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> pascal=new ArrayList<>();
        for(int row=1;row<=numRows;row++){
            List<Integer> temp=new ArrayList<>();
            int ans=1;
            for(int col=1;col<=row;col++){
                if(col==1){
                    temp.add(1);
                }
                else if(col==row){
                    temp.add(1);
                }
                else{
                    ans=ans*(row-(col-1));
                    ans=ans/(col-1);
                    temp.add(ans);
                }
            }
            pascal.add(temp);
        }
        return pascal;
    }
}