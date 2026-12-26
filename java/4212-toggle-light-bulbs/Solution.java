class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ArrayList<Integer> arr=new ArrayList<>();
        for(int i:bulbs)
        {
            if(!arr.contains(i))arr.add(i);
            else arr.remove(Integer.valueOf(i));
        }
        Collections.sort(arr);
        return arr;
    }
}