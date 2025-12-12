public class reverseArray{
    
    public static void  reverse(int arr[]){
        int start = 0;
        int end = arr.length -1;
        while(start < end){
            arr[start] += arr[end];
            arr[end] = arr[start]-arr[end];
            arr[start] -= arr[end];
            start++;
            end--;
        }
    }

    public static void main(String[] args) {
        int numbers[] = {1, 2, 3, 4, 5};
        reverse(numbers);
        for(int i = 0; i < numbers.length; i ++){
            System.out.print(numbers[i] +" ");
        }
    }
}