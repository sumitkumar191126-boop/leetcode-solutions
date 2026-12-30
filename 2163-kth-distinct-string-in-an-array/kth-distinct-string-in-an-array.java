class Solution {
    public String kthDistinct(String[] arr, int k) {
        int n = arr.length;
        ArrayList<String> check = new ArrayList<>();
        for(int i= 0;i<n;i++){
            int count = 0;
            for(int j = 0;j<n;j++){
                if(arr[i].equals(arr[j])){
                  count++;
                }
            }
            if(count==1){
                check.add(arr[i]);
            }
        }
        if(check.size()>=k){
            return check.get(k-1);
        }
        else return "";
    }
}