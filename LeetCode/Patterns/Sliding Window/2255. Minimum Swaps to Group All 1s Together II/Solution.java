class Solution {
    public int minSwaps(int[] nums) {
        ArrayList<Integer>lst=new ArrayList<>();
        int one=0;
        for(int i=0;i<nums.length;i++)
        {
            lst.add(nums[i]);
            if(nums[i]==1)
            {
                one++;
            }
        }
        for(int i=0;i<nums.length;i++)
        {
            lst.add(nums[i]);
        }

        int l=0;
        int min=Integer.MAX_VALUE;
        int sum=0;
        for(int r=0;r<lst.size();r++)
        {
            if(lst.get(r)==1)
            {
                sum++;
            }

            if((r-l+1)==one)
            {
                if((one-sum)>=0)
                {
                min=Math.min(min,(one-sum));
                }
                sum-=lst.get(l);
                l++;
            }
        }
        if(min==Integer.MAX_VALUE)
        {
            min=0;
        }
        return min;

    }
}