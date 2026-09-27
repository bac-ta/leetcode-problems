package algorithm_patterns.grapth;

public class LC567PermutationInString {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length(), m = s2.length();
        if (n > m) return false;

        var diff = new int[26];
        // The first loop builds the difference between s1 and the first window of s2
        // Each slide updates only two entries: the new character decrements diff and the removed character increment it
        for (int i = 0; i< n; i++){
            diff[s1.charAt(i) - 'a']++;
            diff[s2.charAt(i) - 'a']--;
        }

        // Before each update, if that letter was balanced(0), it's about to become unbalanced, so mismatched++.
        // After the update. if it became 0, it's balanced again, so mismatched--
        int mismatched = 0;
        for (int d: diff) if (d!= 0) mismatched++;
        if (mismatched ==0) return true;

        for (int r=n ; r < m; r ++){
            int in = s2.charAt(r) - 'a', out = s2.charAt(r-n)-'a';
            if (in == out) continue;

            // character entering the window
            if (diff[in] == 0) mismatched ++;
            if (--diff[in] == 0) mismatched --;

            // character leaving the window
            if (diff[out] == 0) mismatched ++;
            if (++diff[out] == 0) mismatched --;

            // If the entering and leaving characters are the same, the window's counts don't change, so the loop skips that step
            if (mismatched == 0) return true;
        }
        return false;
    }
}
