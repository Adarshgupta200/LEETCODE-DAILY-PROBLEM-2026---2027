import java.util.*;

class TrafficSignalColor {
    public String trafficSignal(int timer) {
        if(timer == 0){
            return "Green";
        }
        else if(timer == 30){
            return "Orange";
        }
        else if(timer > 30 && timer <= 90){
            return "Red";
        }
        else{
            return "Invalid";
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter timer: ");
        int timer = sc.nextInt();

        TrafficSignalColor obj = new TrafficSignalColor();

        String ans = obj.trafficSignal(timer);
        System.out.println("Traffic Signal: " + ans);
    }
}