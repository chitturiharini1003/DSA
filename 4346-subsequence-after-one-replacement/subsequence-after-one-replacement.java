class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();

        int[] pref = new int[m + 1];
        int p = 0;
        for (int i = 0; i < m; i++) {
            while (p < n && t.charAt(p) != s.charAt(i)) {
                p++;
            }
            if (p < n) {
                p++;
                pref[i + 1] = p;
            } else {
                for (int k = i + 1; k <= m; k++) {
                    pref[k] = n + 1;
                }
                break;
            }
        }

        if (pref[m] <= n) {
            return true;
        }

        int[] suf = new int[m + 1];
        suf[m] = n;
        int q = n - 1;
        for (int i = m - 1; i >= 0; i--) {
            while (q >= 0 && t.charAt(q) != s.charAt(i)) {
                q--;
            }
            if (q >= 0) {
                suf[i] = q;
                q--;
            } else {
                for (int k = i; k >= 0; k--) {
                    suf[k] = -1;
                }
                break;
            }
        }

        for (int i = 0; i < m; i++) {
            if (pref[i] < suf[i + 1]) {
                return true;
            }
        }

        return false;
    }
}