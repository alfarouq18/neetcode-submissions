class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();

        for(int i = 0; i < temperatures.length; i++){
            if(map.containsKey(temperatures[i])){
                map.get(temperatures[i]).add(i);
            }else{
                map.put(temperatures[i], new ArrayList<>());
                map.get(temperatures[i]).add(i);
            }
        }

        int[] res = new int[temperatures.length];

        for(int i = 0; i < temperatures.length; i++){
            res[i] = 0;
        }

        Deque<Integer> deque = new LinkedList<>();

        for(int i = 0; i < temperatures.length; i++){

            while(!deque.isEmpty()){
                if(deque.peekLast() < temperatures[i]){
                    int index = map.get(deque.peekLast()).remove(0);
                    res[index] = i - index;
                    deque.pollLast();
                }else{
                    break;
                }
            }
            deque.addLast(temperatures[i]);

        }
        
        return res;

    }
}
