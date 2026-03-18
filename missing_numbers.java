


    public int missingNumber(int[] nums) {
        int i = 0;
        while (i < nums.length) {
            int correct = nums[i];
            if (nums[i] < nums.length && nums[i] != nums[correct]) {
                int temp = nums[i];
                nums[i] = nums[correct];
                nums[correct] = temp;
            } else {
                i++;
            }
        }

        for (int a = 0; a < nums.length; a++) {
            if (nums[a] != a) {
                return a;
            }
        }

        return nums.length; }

    void main() {
    }

