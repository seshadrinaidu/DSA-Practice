package com.twopointers.oppositediretionpointers;
import java.util.Arrays;
public class BoatToSavePeople {
    public static int maxBoatsToSavePeople(int[] people,int limit){
        int n=people.length;
        int left=0;
        int right=n-1;
        int minimumBoats=0;
        Arrays.sort(people);
        while (left==right || left<right){
            int combinedWeight=people[left]+people[right];
            if (combinedWeight<=limit){
                left++;
            }
            right--;
            minimumBoats++;
        }
        return minimumBoats;
    }
    static void main(String[] args) {
        int[] people={3,2,2,1};
        int limit=3;
        int result=maxBoatsToSavePeople(people,limit);
        System.out.println("Minimum Boats to Save People: "+result);
    }
}
