class Sample{
    Sample(int a,int b){
        a=10;
        b=3;
    }
    void add(int a,int b){
        a=7;b=2;
        int c=a+b;
        System.out.println(c);
    }
    public static void main(String args[]){
        Sample s=new Sample(7,9);
        s.add(9,4);
        
    }

    
}