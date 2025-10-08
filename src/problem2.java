import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class problem2 {
    public void sort(int[] arr){
        int temp;
        for(int i=0;i< arr.length-1;i++){
            for(int j=0;j< arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.print("["+arr[0]);
        for(int k=1;k< arr.length;k++){
            System.out.print(","+arr[k]);
        }
        System.out.print("]");
        System.out.println();
    }

    public void reverse(int[] arr){
        int[] reversearr=new int[arr.length];
        int index=0,r;
        for( r= arr.length-1;r>=0;r--){
            reversearr[index++]=arr[r];
        }
        arr=reversearr;
        System.out.print("["+arr[0]);
        for(r=1;r<arr.length;r++){
            System.out.print(","+arr[r]);
        }
        System.out.print("]");
        System.out.println();
    }

    public void filter(int[] arr, Scanner sc){
        System.out.println("Enter value for filtering:");
        int filter= sc.nextInt();
        int filterindex=0;

        for(int y=0;y< arr.length;y++){
            if(arr[y]%filter==0){
                arr[filterindex++]=arr[y];

            }
        }
        int[] temporary=new int[filterindex];
        for(int t=0;t<temporary.length;t++){
            temporary[t]=arr[t];
        }
        arr=temporary;
        System.out.print("["+arr[0]);
        for(int x=1;x< arr.length;x++){
            System.out.print(","+arr[x]);
        }
        System.out.print("]");
        System.out.println();
    }

    public void addelem(int[] arr,Scanner sc){
        System.out.println("Enter your new element:");
        int element= sc.nextInt();
        int[] tempadd=new int[arr.length+1];
        for(int a=0;a< arr.length;a++){
            tempadd[a]=arr[a];
        }tempadd[arr.length]=element;
        arr=tempadd;
        System.out.print("["+arr[0]);
        for(int q=1;q< arr.length;q++){
            System.out.print(","+arr[q]);
        }
        System.out.print("]");
        System.out.println();
    }

    public void removeelem(int[] arr,Scanner sc){
        System.out.println("Enter element you want to remove:");
        int remove= sc.nextInt();boolean found=false;int indextoremove=0;
        for(int w=0;w< arr.length;w++){
            if(arr[w]==remove){
                found=true;
                indextoremove=w;
                break;
            }
        }
        if(found==true){
            int[] removedarr=new int[arr.length-1];
            int rindex=0;
            for(int p=0;p< arr.length;p++){
                if(p==indextoremove){continue;}
                else{
                    removedarr[rindex++]=arr[p];
                }
            }
            arr=removedarr;
            System.out.print("["+arr[0]);
            for(int l=1;l< arr.length;l++){
                System.out.print(","+arr[l]);
            }
            System.out.print("]");
            System.out.println();
        }
        else {
            System.out.println("No such element found in array.");
        }
    }

    public void removeduplicate(int[] arr){
        int duplicatecount=0;
        for(int e=0;e< arr.length;e++){
            for(int f=e+1;f< arr.length;f++){
                if(arr[e]==arr[f] && arr[e]!=-0 ){
                    arr[f]=-0;
                    duplicatecount++;
                }
            }
        }
        int[] removeduplicates=new int[arr.length-duplicatecount];
        int rdindex=0;
        for(int h=0;h<arr.length;h++){
            if(arr[h]!=-0){
                removeduplicates[rdindex++]=arr[h];
            }
        }
        arr=removeduplicates;
        System.out.print("["+arr[0]);
        for(int g=1;g< arr.length;g++){
            System.out.print(","+arr[g]);
        }
        System.out.print("]");
        System.out.println();
    }
    public void operations(int[] arr){
        Scanner sc=new Scanner(System.in);
        String input;
        do {
            System.out.println("Sort");
            System.out.println("Reverse");
            System.out.println("filter");
            System.out.println("Add_elment");
            System.out.println("Remove_element ");
            System.out.println("Remove_duplicates");
            System.out.println("Enter your choice");
             input = sc.next();

            switch (input.toLowerCase()) {
                case "sort":
                    sort(arr);
                    break;
                case "reverse":
                   reverse(arr);
                    break;
                case "filter":
                    filter(arr,sc);
                    break;
                case "add_element":
                    addelem(arr,sc);
                    break;
                case "remove_element":
                    removeelem(arr,sc);
                    break;
                case "remove_duplicate":
                   removeduplicate(arr);
                    break;
                default:
                    System.out.println("No such case.");
                    break;
            }
        }while(true);
    }
    public static void main(String[] args) {
       int[] arr={5,3,9,1,3,10,15};
       problem2 p=new problem2();
       p.operations(arr);

    }
}