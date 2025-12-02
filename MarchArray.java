public class MarchArray {

    public static void print2darray(int[][] my) {
        String v = "[";
        for(int[] a:my) {
            for(int x=0; x<a.length; x++) {
                if(x!=a.length-1) v = v + a[x] + " ";
                if(x==a.length-1) v = v + a[x] + "]";
            }
        v = v.replaceAll("0", "\s");
        System.out.println(v);
        v = "[";
        }
    }
    public static int[][] marchRight(int[][] army) {
        int[][]temp = new int[army.length][army[0].length]; 
        for(int i=0; i<army.length; i++) {
            for(int j=1; j<army[0].length; j++) {
                temp[i][j] = army[i][j-1];
            }
        }
        return temp;
    }
    public static int[][] marchUp(int[][] army) {
        int[][]temp = new int[army.length][army[0].length];
        for(int i=0; i<army.length-1; i++) {
            for(int j=0; j<army[0].length; j++) {
                temp[i][j] = army[i+1][j];
            }
        }
        return temp;
    }
    public static void main (String[] args) {
        int[][] j = {
        {0, 0, 0, 0, 0}, 
        {0, 0, 0, 0, 0}, 
        {0, 1, 1, 1, 0},
        {0, 0, 0, 0, 0},
        {0, 0, 0, 0, 0} };
        print2darray(marchRight(j));
        System.out.println("\n");
        print2darray(marchUp(marchRight(j)));
    }
}