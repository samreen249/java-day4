public class ra {
    public static void main(String[] args) {
        int i,j;
        int n=5;
        for (i=0;i<n;i++){
            for(j=0;j<n;j++){
                if(j==0||i==j||i==n-1){
                    System.out.print("*");
                }
                else
                    System.out.print(" ");
                }
                System.out.println();
            }
        }
    }

