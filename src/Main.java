import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        int[] data = {64, 34, 25, 12, 22, 11, 90};

        int[] a1 = data.clone();
        BubbleSort.sort(a1);
        System.out.println("Bubble Sort: " + Arrays.toString(a1));
        //Сравнивает соседние элементы массива и меняет их местами, если они стоят неправильно
        //После каждого прохода самый большой элемент “всплывает” в конец массива

        int[] a2 = data.clone();
        HeapSort.sort(a2);
        System.out.println("Heap Sort: " + Arrays.toString(a2));
        //Сначала превращает массив в структуру данных куча
        // Затем самый большой элемент ставится в конец и процесс повторяется до полной сортировки

        int[] a3 = data.clone();
        MergeSort.sort(a3, 0, a3.length - 1);
        System.out.println("Merge Sort: " + Arrays.toString(a3));
        //Делит массив на две части, сортирует каждую отдельно потом соединяет их обратно в правильном порядке
        //Работает стабильно и быстро на больших данных

        int[] a4 = data.clone();
        QuickSort.sort(a4, 0, a4.length - 1);
        System.out.println("Quick Sort: " + Arrays.toString(a4));
        //Выбирает опорный элемент затем делит массив на числа меньше и больше него
        // После этого сортирует части отдельно

        System.out.println("Linear Search 22: " +
                LinearSearch.search(data, 22));
        //Проверяет элементы массива по одному с начала до конца, пока не найдёт нужное значение.

        System.out.println("Binary Search 22: " +
                BinarySearch.search(a4, 22));
        //Работает только с отсортированным массивом.
        //Сравнивает число с серединой массива и отбрасывает половину элементов каждый шаг
        // поэтому работает очень быстро

        // =========================
        // 1. Last Stone Weight
        // =========================
        Solution sol = new Solution();
        int[] stones = {2, 7, 4, 1, 8, 1};
        System.out.println("Last Stone Weight: "+sol.lastStoneWeight(stones));

        // =========================
        // 2. Task Scheduler
        // =========================
        char[] tasks = {'A', 'A', 'A', 'B', 'B', 'B'};
        System.out.println("Task Scheduler: "+sol.leastInterval(tasks,2));

        // =========================
        // 3. KthLargest (Stream)
        // =========================
        int[] nums = {4, 5, 8, 2};
        KthLargest kth = new KthLargest(3, nums);

        System.out.println("Kth add(3): " + kth.add(3));
        System.out.println("Kth add(5): " + kth.add(5));
        System.out.println("Kth add(10): " + kth.add(10));
        System.out.println("Kth add(9): " + kth.add(9));
        System.out.println("Kth add(4): " + kth.add(4));
        // =========================
        // 4. Kth Largest in Array
        // =========================
        Solution5 s5 = new Solution5();
        System.out.println("Kth Largest Array: " +
                s5.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));

        // =========================
        // 5. K Closest Points
        // =========================
        Solution6 s6 = new Solution6();
        int[][] closest = s6.kClosest(new int[][]{{1, 3}, {-2, 2}}, 1);

        System.out.println("K Closest Points:");
        for (int[] p : closest) {
            System.out.println(Arrays.toString(p));
        }

        // =========================
        // 6. Median Finder
        // =========================
        MedianFinder mf = new MedianFinder();
        mf.addNum(1);
        mf.addNum(2);
        System.out.println("Median: " + mf.findMedian());

        mf.addNum(3);
        System.out.println("Median: " + mf.findMedian());

        // Палиндром((
        PalindromeSolution p = new PalindromeSolution();
        System.out.println(p.isPalindrome("A man, a plan, a canal: Panama")); // true
        System.out.println(p.isPalindrome("race a car")); // false

        // Сумм из двух индексов))
        TwoSumIISolution t2 = new TwoSumIISolution();
        System.out.println(Arrays.toString(t2.twoSum(new int[]{2, 7, 11, 15}, 9))); // [1, 2]

        // Сумм из трех)
        ThreeSumSolution t3 = new ThreeSumSolution();
        System.out.println(t3.threeSum(new int[]{-1, 0, 1, 2, -1, -4})); // [[-1, -1, 2], [-1, 0, 1]]

        // Контейнер про обьем воды)
        ContainerSolution t4 = new ContainerSolution();
        System.out.println(t4.maxArea(new int[]{1,8,6,2,5,4,8,3,7})); // 49

        // Вода)
        TrappingRainWaterSolution t5 = new TrappingRainWaterSolution();
        System.out.println(t5.trap(new int[]{0,1,0,2,1,0,1,3,2,1,2,1})); // 6
    }
}




