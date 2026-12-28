class MinimumLightstoIlluminateaRoad {
    public int minLights(int[] lights) {
        int n=lights.length;
        int[] a=new int[n+1];
        for(int i=0;i<n;i++){
            if(lights[i]>0){
                int l=Math.max(0,i-lights[i]);
                int r=Math.min(n,i+lights[i]+1);
                a[l]++;
                a[r]--;
            }
        }
        int sum=0;
        int cnt=0;
        int ans=0;
        for(int i=0;i<n;i++){
            sum+=a[i];
            if(sum==0){
                cnt++;
            }
            else{
                ans+=(cnt+2)/3;
                cnt=0;
            }
        }
        ans+=(cnt+2)/3;
        return ans;
    }
    public static void main(String args[]) {
        MinimumLightstoIlluminateaRoad obj = new MinimumLightstoIlluminateaRoad();
        int[] lights = {1, 0, 0, 1, 0, 0, 1};
        int result = obj.minLights(lights);
        System.out.println("Minimum lights needed: " + result);
    }
}