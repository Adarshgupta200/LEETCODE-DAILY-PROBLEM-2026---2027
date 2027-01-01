public class FirstBadVersion {

    static int badVersion=4;

    static boolean isBadVersion(int version) {
        return version>=badVersion;
    }

    public static int firstBadVersion(int n) {
        int low=1;
        int high=n;

        while(low<high) {
            int mid=low+(high-low)/2;

            if(isBadVersion(mid)) {
                high=mid;
            }
            else {
                low=mid+1;
            }
        }

        return low;
    }

    public static void main(String[] args) {
        int n=5;

        System.out.println(firstBadVersion(n));
    }
}