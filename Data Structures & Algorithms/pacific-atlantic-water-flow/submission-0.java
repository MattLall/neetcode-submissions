class Solution {
        Map<int[],boolean[]> map = new HashMap<>();
        Set<List<Integer>> set = new HashSet<>();
    public List<List<Integer>> pacificAtlantic(int[][] heights) {

    }

    public boolean[] flow(int[][] heights,int x, int y){
        int[] key = new int[]{x,y};
        if(map.containsKey(key)){
            return map.get(key);
        }
        int h = heights[x][y];
        boolean[] oceans = new boolean[]{false,false};//pac = 0, atl = 1

        if(x==0 || y ==0){
            oceans[0]=true;
        }
        if(x==heights.length-1 || y = heights[0].length-1){
            oceans[1]=true;
        }

        int nextH;
        //left
        if(!oceans[0]){
            nextH=heights[x-1][y];
            if(nextH<=h){
                boolean[] nextOceans = flow(heights,x-1,y);
                if(nextOceans[0]){
                    oceans[0]=true;
                }
                if(nextOceans[1]){
                    oceans[1]=true;
                }
            }
        }
        


    }

    public boolean pac(int[][] heights, int x, int y){
        if(map.containsKey(new int[]{x,y})){

        }
        int h = heights[x][y];

    }

    public boolean atl(int[][] heights, int x, int y){

    }


}
