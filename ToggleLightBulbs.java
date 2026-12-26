import java.util.*;

class ToggleLightBulbs {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] a=new boolean[101];

        for(int b:bulbs){
            a[b]=!a[b];
        }

        List<Integer> ans=new ArrayList<>();

        for(int i=1;i<=100;i++){
            if(a[i]){
                ans.add(i);
            }
        }

        return ans;
    }

    public static void main(String args[]){
        ToggleLightBulbs ad=new ToggleLightBulbs();

        List<Integer> bulbs=Arrays.asList(10,30,20,10);

        System.out.println(ad.toggleLightBulbs(bulbs));
    }
}