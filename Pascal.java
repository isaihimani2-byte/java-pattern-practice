public class Pascal {
    public static void main(String args[]){
        int n=5;
        //Outer Loop//
        for(int i=1; i<=n;i++){
            //Spaces//
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            //number//
            for(int j=1; j<=i;j++){
                if(i+n==j){
                System.out.print(j+" ");
            }
            else{
                System.out.print("1");
            }
            System.out.println();
        }
    }
  }
}
