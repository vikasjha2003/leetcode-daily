class Solution {
    public boolean canAliceWin(int n) {
        boolean flag = false;
        int rem = 10;

        while(rem <= n) {
            n -= rem;
            rem--;
            flag = !flag;
        }

        return flag;
    }
}