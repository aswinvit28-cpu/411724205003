public class main{
    publiv static void main(string[]args){
        int[]arr=new int[]{10,20,30,40,50,60,70};
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                if(arr[i]==arr[j]){
                    System.out.println("duplication found:" +arr[i]);
                }
            }
        }
    }
}