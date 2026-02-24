
public class MaxConsecutiveOnes {
    public static int maxConsecutiveOnes(int[] arr){
        int count = 0;
        int maxCount = 0;
        for(int el:arr){
            if(el == 0){
                count = 0;
            }
            else{
                count++;
                maxCount = Math.max(maxCount,count);
            }
        }
        return maxCount;
    }
    public static void main(String[] args) {
        int[] arr = {1,0,1,1,0,1};
        System.out.println(maxConsecutiveOnes(arr));
    }
}
