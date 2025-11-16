class Vowel{
    public static void main(String args[]){
        // String str="sumit";
        // int vowel=0;
        // int constant=0;

        // for(int i=0;i< str.length();i++){
        //     char ch= str.charAt(i);
        //     if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
        //         vowel++;
        //     }
        //     else{
        //         constant++;
        //     }
        // }
        // System.out.println("vowel = "+vowel+" "+"constant = " + constant);



        String str = "sumit";

for (int i = str.length() - 1; i >= 0; i--) {
    char ch = str.charAt(i);
    System.out.println(ch);
}

    }
}