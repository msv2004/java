class replace{
    public static void main(String [] args){
        int size,i;
        Scanner s=new Scanner(System.in);
        size=s.nextInt();
        int [] data1=new int[size];
        for(i=0;i<size;i++){
            data1[i]=s.nextInt();
        }
        int [] data2=new int[2*size];
        for(i=0;i<2*size;i+=2){
            if(i==0){
            data2[i]=data1[i];
            data2[i+1]=data2[i]*data2[i];
            }
            else{
                data2[i]=data1[i-1];
                data2[i+1]=data1[i-1]*data1[i-1];
            }
        }
        for(i=0;i<2*size;i++){
        System.out.print(data2[i]+" ");
        }
    }
}