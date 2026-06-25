package co5_sorting;

import java.util.ArrayList;
import model.Medicine;

public class RadixSort {

    public void sort(ArrayList<Medicine> list) {

        int max = getMax(list);

        for (int exp = 1;
             max / exp > 0;
             exp *= 10) {

            countingSort(list, exp);
        }
    }

    private int getMax(ArrayList<Medicine> list) {

        int max = list.get(0).getMedicineId();

        for (Medicine medicine : list) {

            if (medicine.getMedicineId() > max) {

                max = medicine.getMedicineId();
            }
        }

        return max;
    }

    private void countingSort(ArrayList<Medicine> list,
                              int exp) {

        int n = list.size();

        Medicine[] output = new Medicine[n];

        int[] count = new int[10];

        for (Medicine medicine : list) {

            int index =
                    (medicine.getMedicineId() / exp) % 10;

            count[index]++;
        }

        for (int i = 1; i < 10; i++) {

            count[i] += count[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {

            Medicine medicine = list.get(i);

            int index =
                    (medicine.getMedicineId() / exp) % 10;

            output[count[index] - 1] = medicine;

            count[index]--;
        }

        list.clear();

        for (Medicine medicine : output) {

            list.add(medicine);
        }
    }

    public void display(ArrayList<Medicine> list) {

        System.out.println("\nRadix Sort Result\n");

        for (Medicine medicine : list) {

            medicine.displayMedicine();
        }
    }
}