package com.jpsiders.arrays;

public class sortDecendingbasedOnFrequency2 {
    public static void main(String[] args) {
        int a[] = {10,30,20,40,20,10,20};
        
        int freq[] = new int[a.length];
        boolean b[] = new boolean[a.length];
        
        for (int i = 0; i <= a.length - 1; i++) {
            if (b[i] == false) {
                int count = 1;
                for (int j = i + 1; j <= a.length - 1; j++) {
                    if (a[i] == a[j]) {
                        count++;
                        b[j] = true;
                    }
                }
                b[i] = true;      // <-- mark current as processed
                freq[i] = count;
            }
        }
        
        for (int i = 0; i <= freq.length - 1; i++) {
            for (int j = i + 1; j <= freq.length - 1; j++) {
                if (freq[i] < freq[j]) {
                    int t1 = freq[i];
                    freq[i] = freq[j];
                    freq[j] = t1;
                    
                    int t2 = a[i];
                    a[i] = a[j];
                    a[j] = t2;
                }
            }
        }
        
        // print each element as many times as its frequency
        for (int i = 0; i <= a.length - 1; i++) {
            if (freq[i] > 0) {
                for (int k = 0; k < freq[i]; k++) {
                    System.out.print(a[i] + " ");
                }
            }
        }
        System.out.println();
    }
}


//find the second highest number amoung three numbers
//perfrom addition and subsraction of two numbers with out arithmetic operations 
//given an array will give an index number so we have to left side elements of the index and reverse the right of the elements of the index but index element will be remains same.