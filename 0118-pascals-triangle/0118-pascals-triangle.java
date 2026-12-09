class Solution {
    public List<List<Integer>> generate(int numRows) {
       List<List<Integer>> temp = new ArrayList<>();
       for(int i = 1;i<=numRows;i++){
        temp.add(generateRow(i));
       }
       
       return temp;
    }
    public List<Integer> generateRow(int n){
        List<Integer> result = new ArrayList<>();
        int ans = 1;
        result.add(ans);
        for(int col = 1;col<n;col++){
            ans = ans*(n-col);
            ans = ans/col;
            result.add(ans);
        }
        return result;
    }
}