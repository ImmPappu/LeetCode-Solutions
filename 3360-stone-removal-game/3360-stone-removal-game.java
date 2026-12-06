class Solution {
    public boolean canAliceWin(int n) {
        int stones = 10;
        boolean aliceturn = true;

        while(n >= stones){
            n = n-stones;
            stones--;
            aliceturn = !aliceturn;
        }
        return !aliceturn;
    }
}