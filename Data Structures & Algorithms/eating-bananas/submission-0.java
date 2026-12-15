class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int pileCount = piles.length;
        int hoursPerPile = h/pileCount;
        
        Arrays.sort(piles);
        int maxBan = piles[pileCount-1];
        int maxPerPile = maxBan/hoursPerPile;
        System.out.println(maxPerPile);
        
        
        return maxPerPile;
    }
}
