import java.util.Random;
public class Sorter {
    public void basicSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            int m = i;
            for (int j = i + 1; j < a.length; j++) if (a[j] < a[m]) m = j;
            int t = a[m]; a[m] = a[i]; a[i] = t;
        }
    }
    public void advancedSort(int[] a) { qs(a, 0, a.length - 1); }
    private void qs(int[] a, int l, int h) {
        if (l < h) {
            int p = pa(a, l, h);
            qs(a, l, p - 1); qs(a, p + 1, h);
        }
    }
    private int pa(int[] a, int l, int h) {
        int v = a[h], i = l - 1;
        for (int j = l; j < h; j++) if (a[j] < v) { i++; int t = a[i]; a[i] = a[j]; a[j] = t; }
        int t = a[i+1]; a[i+1] = a[h]; a[h] = t;
        return i + 1;
    }
    public int[] generateRandomArray(int s) {
        int[] a = new int[s]; Random r = new Random();
        for (int i = 0; i < s; i++) a[i] = r.nextInt(10000);
        return a;
    }
}