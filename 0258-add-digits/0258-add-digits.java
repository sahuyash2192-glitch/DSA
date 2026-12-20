class Solution {
    public int addDigits(int num) {
        int sum=0;
        if(num<10)return num;
        while(true){
            sum=0;
            while(num!=0){
                sum+=num%10;
                num/=10;
            }
           if(sum>=10)num=sum;
           else break;
        }
        return sum;
    }
}