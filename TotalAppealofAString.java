class TotalAppealofAString {
public long appealSum(String s){
int[]last=new int[26];
for(int i=0;i<26;i++){last[i]=-1;}
long ans=0,curr=0;
for(int i=0;i<s.length();i++){
int c=s.charAt(i)-'a';
curr+=i-last[c];
ans+=curr;
last[c]=i;
}
return ans;
}
public static void main(String[] args) {
TotalAppealofAString solution = new TotalAppealofAString();
String s = "abbca";
System.out.println(solution.appealSum(s));
}
}
