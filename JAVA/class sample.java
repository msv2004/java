class Sample{
    void add(int a, float b){
        a=10;
        b=5;
        float c=a+b;
        System.out.println(c);
    }
    void add(float a,int b){
        a=3;
        b=10;
        float c=a+b;
        System.out.println(c);
    }
    public static void main(String []args){
        Sample s=new Sample();
        s.add(11,12.50f);
        s.add(10.5f,11);
    }
}