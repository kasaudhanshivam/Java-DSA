class Implementation{
    
    static int[] ST;

    static void init(int n){
        ST = new int[4*n];
    }

    static int buildST(int[] arr, int i, int start, int end){
        if(start==end) return ST[i] = arr[start];

        int mid = (start+end)/2;
        int left = buildST(arr, 2*i+1, start, mid);
        int right = buildST(arr, 2*i+2, mid+1, end);
        ST[i] = left + right;
        return ST[i];
    }

    public static  int getSumUtil(int i, int si, int sj, int qi, int qj){
        if (qj<=si || qi>=sj) { // non overlapping 
            return 0;
        }else if (qi<=si && qj>=sj) { // completely overlapping
            return ST[i];
        }else{ // partial overlapping
            int mid = (si+sj)/2;
            int left = getSumUtil(2*i+1, si, mid, qi, qj);
            int right = getSumUtil(2*i+2, mid+1, sj, qi, qj);
            return left + right;
        }
    }

    public static  int getSum(int[] arr, int qi, int qj){
        int n = arr.length;
        return getSumUtil(0, 0, n-1, qi, qj);
    }

    public static void updateUtil(int i, int si, int sj, int idx, int diff){
        if(idx<si || idx>sj){
            return;
        }
        ST[i] += diff;
        if(si!=sj){ // non leaf
            int mid = (si+sj)/2;
            updateUtil(2*i+1, si, mid, idx, diff); // left
            updateUtil(2*i+2, mid+1, sj, idx, diff); // right
        }
    }

    public static void update(int[] arr, int idx, int newVal){
        int n = arr.length;
        int diff = newVal - arr[idx];
        arr[idx] = newVal;
        updateUtil(0, 0, n-1, idx, diff);
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8};
        init(arr.length);
        buildST(arr, 0, 0, arr.length-1);
        for(int e : ST){
            System.out.print(e + " ");
        }
        System.out.println();

        System.out.println(getSum(arr, 2, 5));
        update(arr, 2, 2);
        System.out.println(getSum(arr, 2, 5));
    }
}