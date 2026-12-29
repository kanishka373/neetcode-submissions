class Solution{
    public String predictPartyVictory(String senate){
        int n=senate.length();//length store krii
        Queue<Integer> radiant=new LinkedList<>();//radiant k liy queue bnaya
        Queue<Integer> dire=new LinkedList<>();//dire k liy bhi
        for(int i=0;i<n;i++){//sbko check krenge
            if(senate.charAt(i)=='R'){//agr radiant se match krgya toh phele bhi store hoga
                radiant.offer(i);
            }else{
                dire.offer(i);//otherwise dire
            }
        }
        while(!radiant.isEmpty() && !dire.isEmpty()){//jb tk dono present hai
        //dono parties k front senator se nikalo 
            int r=radiant.poll();
            int d=dire.poll();
            if(r<d){//agr r ki turn phele aati toh d ban ho jaayega
                radiant.offer(r+n);
            }else{//agr d ki phele the r ban ho jaayega
                dire.offer(d+n);
            }
        }
        if(radiant.isEmpty()){//jo party bcci h bhi winner hogi end me
            return "Dire";
        }else{
            return "Radiant";
        }
    }
}