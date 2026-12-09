
import java.util.*;

public class Pipeline {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int p = sc.nextInt();

        int[] arr = new int[r];

        for (int i = 0; i < r; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);

        for (int i = 0; i < r; i++) {
            if (arr[i] == p) {
                System.out.println(arr[i]); // Value venumna arr[i], Index venumna i
                sc.close();
                return; // Program ingaye mudinjidum
            } else if (arr[i] > p) {
                System.out.println(arr[i]); // Value venumna arr[i], Index venumna i
                sc.close();
                return; // Program ingaye mudinjidum
            }
        }

        // Loop full-ah mudinjithaan inga varum (athavathu match aagala)
        System.out.println("-1");
        sc.close();
    }
}