class UglyNumberIII {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long ab=lcm(a,b);
        long ac=lcm(a,c);
        long bc=lcm(b,c);
        long abc=lcm(ab,c);

        long low=1;
        long high=2000000000;

        while(low<high){
            long mid=low+(high-low)/2;
            long count=mid/a+mid/b+mid/c-mid/ab-mid/ac-mid/bc+mid/abc;
            if(count<n){
                low=mid+1;
            }else{
                high=mid;
            }
        }
        return (int)low;
    }
    public long gcd(long a,long b){
        while(b!=0){
            long temp=b;
            b=a%b;
            a=temp;
        }
        return a;
    }
    public long lcm(long a,long b){
        return (a/gcd(a,b))*b;
    }
    public static void main(String[] args) {
        UglyNumberIII uglyNumberIII = new UglyNumberIII();
        System.out.println(uglyNumberIII.nthUglyNumber(3, 2, 3, 5)); // Output: 4
        System.out.println(uglyNumberIII.nthUglyNumber(4, 2, 3, 4)); // Output: 6
        System.out.println(uglyNumberIII.nthUglyNumber(5, 2, 11, 13)); // Output: 10
    }
}