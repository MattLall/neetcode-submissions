class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        // int[][] cars = new int[position.length][2](); //[x][0]=position, [x][1]=speed
        int fleets=0;
        Stack<int[]> stack = new Stack<>();
        for(int i = 0; i<position.length;i++){
            Stack<int[]> temp = new Stack<>();
            int[] car = new int[3];
            car[0]=position[i];
            car[1]=speed[i];
            car[2]= (target-car[0])/car[1];
            if(stack.isEmpty()){
                stack.push(car);
            }else{
                while(!stack.isEmpty() && stack.peek()[0]<car[0]){
                    temp.push(stack.pop());
                }
                stack.push(car);
                while(!temp.isEmpty()){
                    stack.push(temp.pop());
                }
            }
        }

        while(!stack.isEmpty()){
            int[] car = stack.pop();
            // System.out.println(car[0] + " " + car[2]);
            if(stack.isEmpty()){
                fleets++;
            }else{
                int[] nextCar = stack.peek();
                if(nextCar[2]>=car[2]){
                    fleets++;
                    stack.pop();
                }else{
                    fleets++;
                }
            }
        }
        return fleets;
    }
}
