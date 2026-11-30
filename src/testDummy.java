import java.util.ArrayList;
import java.util.List;

public class testDummy {
    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>(List.of(0,2,4,5));
        for (int k = numbers.size() - 1; k>=0;k--) {
            if (numbers.get(k) > k){
                System.out.print(k+"");
            }
        }
    }
}
