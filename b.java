class solution {
    public int reverse(int x){
        int ans = 0;
        while(x != 0){
            int digit =x % 10;

            // check the overflow/underflow before multiplying by 10
            if (ans > Intiger.MAX_VALUE / 10 || ans< Intiger.MIN_VAUE/ 10){
                return 0;
            }
            ans = ans * 10 + digit;
            x/=10;
        }
        return ans;
    }
    }

