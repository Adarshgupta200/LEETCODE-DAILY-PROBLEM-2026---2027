class SecondLargestDigitinaString {
    public int secondHighest(String s) {

        int max=-1;
        int second=-1;

        for(int i=0;i<s.length();i++){

            char ch=s.charAt(i);

            if(ch>='0' && ch<='9'){

                int num=ch-'0';

                if(num>max){
                    second=max;
                    max=num;
                }
                else if(num>second && num<max){
                    second=num;
                }
            }
        }

        return second;
    }
    public static void main(String[] args) {
        SecondLargestDigitinaString obj = new SecondLargestDigitinaString();
        System.out.println(obj.secondHighest("dfa12321afd")); // Output: 2
        System.out.println(obj.secondHighest("abc1111")); // Output: -1
    }
}