class MyHashSet {

    int[] arr;

    public MyHashSet() {
        arr = new int[1000001];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = -1;
        }
    }

    public void add(int key) {
        arr[key] = 1;
    }

    public void remove(int key) {
        arr[key] = -1;
    }

    public boolean contains(int key) {
        return arr[key] == 1;
    }
}