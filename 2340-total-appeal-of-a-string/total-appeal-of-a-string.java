class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] arr = new int[26];

        for(int i=0;i<26;i++){
            arr[i]=-1;
        }
          long result = 0;
        for(int i = 0;i<n;i++){
            char ch = s.charAt(i);
            int index = ch - 'a';

            long contri = (long)(i - arr[index]) * (n - i);

            result += contri;

            arr[index] = i;
        }
         return result;

    }
}