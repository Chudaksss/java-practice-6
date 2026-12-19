import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "notes.txt";

    public static void main(String[] args) {
        demonstrateLists();
        Scanner scanner = new Scanner(System.in);
        System.out.println("\nРабота с файлом " + FILE_NAME);
        System.out.println("1 — записать текст, 2 — прочитать, 3 — заменить текст, 4 — добавить в конец");
        System.out.print("Выберите действие: ");
        String choice = scanner.nextLine();

        if (choice.equals("2")) {
            readFile();
            return;
        }
        if (!choice.equals("1") && !choice.equals("3") && !choice.equals("4")) {
            System.out.println("Нужно выбрать число от 1 до 4.");
            return;
        }

        System.out.print("Введите текст: ");
        String text = scanner.nextLine();
        boolean append = choice.equals("4");
        writeFile(text, append);
    }

    private static void demonstrateLists() {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("яблоко");
        arrayList.add("груша");
        arrayList.add("слива");
        arrayList.remove("груша");
        System.out.println("ArrayList: " + arrayList + ", элементов: " + arrayList.size());

        LinkedList<String> linkedList = new LinkedList<>();
        linkedList.addFirst("первый");
        linkedList.addLast("последний");
        System.out.println("LinkedList: " + linkedList + ", первый: " + linkedList.getFirst());

        SimpleArrayList<String> ownList = new SimpleArrayList<>();
        ownList.add("один");
        ownList.add("два");
        ownList.add("три");
        ownList.remove(1);
        System.out.println("Свой список: " + ownList + ", элемент 0: " + ownList.get(0));
    }

    private static void writeFile(String text, boolean append) {
        try (FileWriter writer = new FileWriter(FILE_NAME, append)) {
            writer.write(text);
            writer.write(System.lineSeparator());
            System.out.println(append ? "Текст добавлен в конец файла." : "Текст записан в файл.");
        } catch (IOException exception) {
            System.out.println("Не получилось записать файл: " + exception.getMessage());
        }
    }

    private static void readFile() {
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) System.out.println(line);
        } catch (IOException exception) {
            System.out.println("Не получилось прочитать файл: " + exception.getMessage());
        }
    }
}

class SimpleArrayList<E> {
    private Object[] items = new Object[4];
    private int size;

    void add(E value) {
        if (size == items.length) grow();
        items[size] = value;
        size++;
    }

    @SuppressWarnings("unchecked")
    E get(int index) {
        checkIndex(index);
        return (E) items[index];
    }

    @SuppressWarnings("unchecked")
    E remove(int index) {
        checkIndex(index);
        E removed = (E) items[index];
        for (int i = index; i < size - 1; i++) items[i] = items[i + 1];
        items[size - 1] = null;
        size--;
        return removed;
    }

    int size() { return size; }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException("Индекс: " + index);
    }

    private void grow() {
        Object[] bigger = new Object[items.length * 2];
        for (int i = 0; i < items.length; i++) bigger[i] = items[i];
        items = bigger;
    }

    public String toString() {
        StringBuilder result = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) result.append(", ");
            result.append(items[i]);
        }
        return result.append("]").toString();
    }
}
