class Banalce {
    public static void main(String args[]) {
        String str = "[({})]";
        

        
        if (str.length() == 6) {
            if (str.charAt(0) == '[' && str.charAt(5) == ']' &&
                str.charAt(1) == '(' && str.charAt(4) == ')' &&
                str.charAt(2) == '{' && str.charAt(3) == '}') {
                System.out.println("Balanced");
            } else {
                System.out.println("Unbalanced");
            }
        } else {
            System.out.println("Unbalanced");
        }
    }
}
