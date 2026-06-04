public class tr {
    public static void main(String args[]){
/*180 Flip*/
int n=5;
         for(int i=n; i>=1;i--){
            //Spaces
            int spaces= n-i;
            for(int j=1; j<=spaces; j++){
                System.out.print(" ");
            }
            //1st half
            for( int j=i; j>=1; j--){
                System.out.print("*");
            }
            //2nd half
            for(int j=2; j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}

