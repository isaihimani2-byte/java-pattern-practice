public class flip {
    public static void main (String args[]){
        int n = 5;
        //Outer loop//
        for(int i=1; i<=n; i++){
            //Inner Loop//
            for(int j=1; j<=i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        //180 Flip//
        int m=4;
        for(int i=m; i>=1; i--){
            for(int j=i; j>=1; j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}