
class Solution{
    public int carFleet(int target,int[]position,int[]speed){
        int n=position.length;//length store kri
        int[][]cars=new int[n][2];//2d array create kiya jisme pos or speed k store hoga
        for(int i=0;i<n;i++){//sb traverse krenge
            cars[i][0]=position[i];//pos store hogi
            cars[i][1]=speed[i];//speed store hogi
        }
        Arrays.sort(cars,(a,b)->b[0]-a[0]);//dec order m sort kiya
        Stack<Double>stack=new Stack<>();//stack create kiya jisme arrival time store hoga
        for(int i=0;i<n;i++){//again traverse kiya
            double time=(double)(target-cars[i][0])/cars[i][1];//calc kiya time sbke liy
            if(stack.isEmpty() || time>stack.peek()){//time zyada aara catch nhi krpayega toh fleet bnegi or time ko push krenge
                stack.push(time);
            }
        }
        return stack.size();//otherwise time km h toh fleet nhi bnegi bo easily catch krlega
    }
}