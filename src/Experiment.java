public class Experiment {
    Sorter so = new Sorter();
    Searcher se = new Searcher();
    public void runAllExperiments() {
        int[] sz = {8, 512, 1024};
        for (int s : sz) {
            int[] r = so.generateRandomArray(s);
            int[] c = r.clone();

            long t1 = System.nanoTime(); so.basicSort(r); long d1 = System.nanoTime() - t1;
            long t2 = System.nanoTime(); so.advancedSort(c); long d2 = System.nanoTime() - t2;
            long t3 = System.nanoTime(); se.search(c, -1); long d3 = System.nanoTime() - t3;

            System.out.println("Size " + s + " | Basic: " + d1 + "ns | Adv: " + d2 + "ns | Search: " + d3 + "ns");
        }
    }
}