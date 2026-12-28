class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        Deque<Integer> deque = new LinkedList<>();
        int[] res = new int[temperatures.length];

        for(int i = 0; i < temperatures.length; i++){
            while(!deque.isEmpty()){
                if(temperatures[i] > temperatures[deque.peekLast()]){
                    res[deque.peekLast()] = i - deque.peekLast();
                    deque.pollLast();
                }else{
                    break;
                }
            }
            deque.addLast(i);
        }

        return res;
    }
}
