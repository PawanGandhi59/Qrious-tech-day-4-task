public class problem1 {
    public void evaluate(String s){
        int openbracket=0,closebracket=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){openbracket++;}
            else if (s.charAt(i)==')') {
                closebracket++;
            }
        }
        if(openbracket==closebracket){
            int[] arr=new int[openbracket];
            int arrindex=0,lastarrayindex=arr.length-1,b=0;
            for(int j=0;j<s.length();j++){
                if(s.charAt(j)=='('){
                    arr[arrindex++]=j;
                }
            }
            for(int k=0;k<s.length();k++){
                if(s.charAt(k)==')'){
                    b=arr[lastarrayindex--];
                    for(int start=b;start<k;start++){
                        if(s.charAt(start)!='+' && s.charAt(start)!='-' && s.charAt(start)!='*' && s.charAt(start)!='/'){
                            continue;
                        }
                        else{
                 //           while(){}
                        }
                    }
                }
            }
        }

        else{
            System.out.println("Invalid expression brackets mismatch.");
        }
    }
    public static void main(String[] args) {
        String s="((1 + 9 - 10) * 19)";
    }
}
