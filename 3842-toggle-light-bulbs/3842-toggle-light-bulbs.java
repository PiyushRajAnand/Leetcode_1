class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> list=new ArrayList<>();
        int arr[]=new int[101];
        for(int i=0;i<bulbs.size();i++){
            arr[bulbs.get(i)]++;
        }
        for(int i=0;i<101;i++){
            if(arr[i]%2==1){
                list.add(i);
            }
        }
        return list;
    }
}