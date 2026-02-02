import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
    }

     static void sort(List<String> list, Comparator<String> comparator) {
        list.sort(comparator);
    }

}
