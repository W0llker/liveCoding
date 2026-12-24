package LeetCode.medium;

/*
319. Bulb Switcher

There are n bulbs that are initially off. You first turn on all the bulbs, then you turn off every second bulb.

On the third round, you toggle every third bulb (turning on if it's off or turning off if it's on). For the ith round, you toggle every i bulb. For the nth round, you only toggle the last bulb.

Return the number of bulbs that are on after n rounds.
 */
public class BulbSwitcher {
    static void main(String[] args) {
        System.out.println(new BulbSwitcher().bulbSwitch(99999));
    }

    public int bulbSwitch(int n) {
        int count = 0;

        while ((count + 1) * (count + 1) <= n) {
            count++;
        }

        return count;
    }
}
