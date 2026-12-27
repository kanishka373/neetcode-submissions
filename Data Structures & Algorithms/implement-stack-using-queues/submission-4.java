class MyStack{
    Queue<Integer> q=new LinkedList<>();
    public void push(int x){
        q.offer(x);
        int size=q.size();
        for(int i=0;i<size-1;i++){
            int front=q.poll();
            q.offer(front);
        }
    }
    public  int pop(){
        return q.poll();
    }
    public int top(){
        return q.peek();
    }
    public boolean empty(){
        return q.isEmpty();
    }
}