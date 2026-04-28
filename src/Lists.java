public class Lists {
    private int[] data;
    private int size;

    public Lists() {
        data = new int[10];
        size = 0;
    }


    public void add(int value) {
        if (size == data.length) {
            resize();
        }
        data[size++] = value;
    }


    public void add(int index, int value) {
        if (!isValidIndexForAdd(index)) {
            System.out.println("Ошибка: индекс должен быть в диапазоне 0.." + size);
            return;
        }

        if (size == data.length) {
            resize();
        }

        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }

        data[index] = value;
        size++;
    }


    public void remove(int index) {
        if (!isValidIndex(index)) {
            System.out.println("Ошибка: индекс должен быть в диапазоне 0.." + (size - 1));
            return;
        }

        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }

        size--;
    }


    public int get(int index) {
        if (!isValidIndex(index)) {
            System.out.println("Ошибка: неправильный индекс");
            return -1;
        }
        return data[index];
    }


    public int size() {
        return size;
    }


    public int capacity() {
        return data.length;
    }


    public void print() {
        if (size == 0) {
            System.out.println("Список пуст");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.print(data[i] + " ");
        }
        System.out.println();
    }


    private void resize() {
        int[] newData = new int[data.length * 2];

        for (int i = 0; i < data.length; i++) {
            newData[i] = data[i];
        }

        data = newData;
    }


    private boolean isValidIndex(int index) {
        return index >= 0 && index < size;
    }

    private boolean isValidIndexForAdd(int index) {
        return index >= 0 && index <= size;
    }
}