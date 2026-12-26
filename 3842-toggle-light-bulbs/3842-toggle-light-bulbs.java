class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] switchTracker = new int[101];

        Arrays.fill(switchTracker, 0);

        for(Integer bulb : bulbs){
            switchTracker[bulb] = switchTracker[bulb] == 0 ? 1 : 0;
        }

        ArrayList<Integer> newBulbs = new ArrayList<>();

        for(int currBulb = 0; currBulb <= 100; currBulb++){
            int currSwitch = switchTracker[currBulb];
            if(currSwitch == 1){
                newBulbs.add(currBulb);
            }
        }

        return newBulbs;
    }
}