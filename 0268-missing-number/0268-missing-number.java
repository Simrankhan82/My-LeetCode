class Solution {
    public int missingNumber(int[] nums) {

        int n = nums.length ;

        int MissingNumber = 0 ; 
        int expectedSum = n*(n+1)/2;

        int ActualSum = 0 ;

        for(int i =  0 ; i< nums.length ; i++){

            ActualSum += nums[i];


            MissingNumber = expectedSum - ActualSum ; 
            
        }
        return MissingNumber;
    }
}

        