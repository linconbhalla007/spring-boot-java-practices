package com.example.test_api_project.RekhaTution;

public class RokuTestHacker {
    static final int MOD = 1000000007;
//    static long sumOfBinaryNumbers(long n)
//    {
//        long ans = 0;
//        long one = 1;
//        while (true) {
//            if (n <= 1) {
//                ans = (ans + n) % MOD;
//                break;
//            }
//
//            long x = (long)(Math.log(n) / Math.log(2));
//
//            long cur = 0;
//            long add = (long)(Math.pow(2, (x - 1)));
//
//            for (int i = 1; i <= x; i++) {
//                cur = (cur + add) % MOD;
//                add = (add * 10 % MOD);
//            }
//
//            ans = (ans + cur) % MOD;
//            long rem = n - (long)(Math.pow(2, x)) + 1;
//            long p = (long)Math.pow(10, x);
//            p = (p * (rem % MOD)) % MOD;
//            ans = (ans + p) % MOD;
//            n = rem - 1;
//        }
//       return ans;
//    }

    static long power(long x, long y) {
        long res = 1;
        x = x % MOD;

        while (y > 0) {
            if (y % 2 == 1)
                res = (res * x) % MOD;

            y = y >> 1;
            x = (x * x) % MOD;
        }

        return res;
    }

    static long sumOfBinaryNumbers(long n) {
        long ans = 0;
        long one = 1;

        while (n > 0) {
            long x = log2(n);
            long cur = 0;
            long add = power(2, x - 1);

            for (int i = 1; i <= x; i++) {
                cur = (cur + add) % MOD;
                add = (add * 10) % MOD;
            }

            ans = (ans + cur) % MOD;
            long rem = n - power(2, x) + 1;
            long p = power(10, x);
            p = (p * (rem % MOD)) % MOD;
            ans = (ans + p) % MOD;
            n = rem - 1;
        }
        return ans;
    }

    static long log2(long n) {
        long res = 0;
        while (n > 1) {
            n = n >> 1;
            res++;
        }
        return res;
    }
    public static void main(String[] args)
    {
        long N = 98786984785768574l;

        System.out.println(sumOfBinaryNumbers(N));
    }
}
