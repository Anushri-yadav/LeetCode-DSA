class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> list=new ArrayList<>();
        List<Integer> a=new ArrayList<>();
        boolean[] check=new boolean[nums.length];
        per(nums,list,a,check);
      return list;  
    }
    void per(int[] arr,List<List<Integer>> list,List<Integer> a,boolean[] check){
        if(a.size()==arr.length){
            list.add(new ArrayList<>(a));
            return;
        }
        for(int i=0;i<arr.length;i++){
            if(!check[i]){
                a.add(arr[i]);
                check[i]=true;
                per(arr,list,a,check);
                a.remove(a.size()-1);
                check[i]=false;
            }
        }
    }
}