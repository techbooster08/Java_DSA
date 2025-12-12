public class pairsInArray {
    
    public static void printPairs(int arr[]){
        int tp = 0;
        for(int i = 0; i < arr.length; i++ ){
            for(int j = i+1; j < arr.length; j++ ){
                System.out.print(arr[i] + " " + arr[j] + "  ");
                tp++;
            }
            System.out.println();
        }
        System.out.print("Total numbers of pairs are " + tp);
    } 
    
    public static void main(String[] args) {
        int numbers[] = {2,4,6,8,9};
        printPairs(numbers);
    }
}