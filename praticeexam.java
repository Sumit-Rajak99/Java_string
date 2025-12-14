class praiceexam{
    public static void main(String args[]){
        int arr[]={23,5,5,6,6,5};
        int start=0;
        int end=arr.length-1;

        for(int i=0;i<end;i++){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;

            start++;
            end--;

        }
    }
}