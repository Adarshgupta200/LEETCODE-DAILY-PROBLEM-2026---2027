import java.util.*;
class BulbSwitcherII {
    public int flipLights(int n,int presses) {
        Set<String> set=new HashSet<>();

        for(int i=0;i<16;i++) {
            int count=Integer.bitCount(i);

            if(count<=presses&&(presses-count)%2==0) {
                StringBuilder s=new StringBuilder();

                for(int j=1;j<=n;j++) {
                    int bulb=1;

                    if((i&1)!=0) bulb^=1;
                    if((i&2)!=0&&j%2==0) bulb^=1;
                    if((i&4)!=0&&j%2==1) bulb^=1;
                    if((i&8)!=0&&j%3==1) bulb^=1;

                    s.append(bulb);
                }

                set.add(s.toString());
            }
        }

        return set.size();
    }
    public static void main(String[] args) {
        BulbSwitcherII solution = new BulbSwitcherII();
        int n = 3;
        int presses = 1;
        System.out.println(solution.flipLights(n, presses));
    }
}