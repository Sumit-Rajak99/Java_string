// class Pratice{
//     public static void main(String args[]){
//     //     // int arr[]={1, 2, 3, 4, 5};
//     //     // int sum=0;

//     //     // for(int i=0;i<arr.length;i++){
//     //     //      sum=sum+arr[i];
//     //     // }
//     //     // System.out.println(sum);


//     //   int arr[]={1,2,4,5,5,6,54,4,53,434,4};
//     //   int max=0;
//     //   int min=arr[0];
//     //   for(int i=0;i<arr.length;i++){
//     //     if(arr[i]<max){
//     //         max=arr[i];
//     //     }

//     //     // else if(arr[i]>0){
//     //     //     min=arr[i];
//     //     // }

//     //   }
//     //   System.out.println(max);
//     // //   System.out.println(min);

//         //   int arr[] = {9, 5, 2, 11, 7};

//         // int max = arr[0];
//         // int min = arr[0];

//         // for(int i = 1; i < arr.length; i++){
//         //     if(arr[i] > max){
//         //         max = arr[i];
//         //     }
//         //     if(arr[i] < min){
//         //         min = arr[i];
//         //     }
//         // }

//         // System.out.println("Max = " + max);
//         // System.out.println("Min = " + min);
      


// //       int arr[]={2,3,4,5};
// //       int rv=0;
       
// //        while(arr>=0){
// //         rv=arr[i]%10;
// //         int num=arr[i]/10;

// //        }

// // System.out.println(rv);
//     }
// }



class Pratice {
    public static void main(String args[]) {

        int arr[] = {1, 2, 3, 4};

        int start = 0;
        int end = arr.length - 1;

        while(start < end){
            // swap
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;

            start++;
            end--;
        }

        // print reversed array
        for(int x : arr){
            System.out.print(x + " ");
        }
    }
}
