package co6_dp_greedy;

import java.util.Arrays;
import java.util.Comparator;

public class ActivitySelection {

    class Activity {

        int start;
        int finish;

        Activity(int start,
                 int finish) {

            this.start = start;
            this.finish = finish;
        }
    }

    public void solve() {

        Activity[] activities = {

                new Activity(1,4),
                new Activity(3,5),
                new Activity(0,6),
                new Activity(5,7),
                new Activity(8,9),
                new Activity(5,9)
        };

        Arrays.sort(activities,
                Comparator.comparingInt(a -> a.finish));

        System.out.println("\nSelected Activities:");

        int lastFinish = -1;

        for(Activity activity : activities){

            if(activity.start >= lastFinish){

                System.out.println(
                        "(" +
                        activity.start +
                        ", " +
                        activity.finish +
                        ")");

                lastFinish = activity.finish;
            }
        }
    }
}