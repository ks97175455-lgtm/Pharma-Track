package co5_sorting;

import java.util.ArrayList;
import model.Medicine;

public class CountingSort {

    public void sort(ArrayList<Medicine> list) {

        if (list.isEmpty())
            return;

        int max = list.get(0).getMedicineId();

        for (Medicine medicine : list) {

            if (medicine.getMedicineId() > max) {

                max = medicine.getMedicineId();
            }
        }

        int[] count = new int[max + 1];

        for (Medicine medicine : list) {

            count[medicine.getMedicineId()]++;
        }

        for (int i = 1; i < count.length; i++) {

            count[i] += count[i - 1];
        }

        Medicine[] output = new Medicine[list.size()];

        for (int i = list.size() - 1; i >= 0; i--) {

            Medicine medicine = list.get(i);

            output[count[medicine.getMedicineId()] - 1] = medicine;

            count[medicine.getMedicineId()]--;
        }

        list.clear();

        for (Medicine medicine : output) {

            list.add(medicine);
        }
    }

    public void display(ArrayList<Medicine> list) {

        System.out.println("\nCounting Sort Result\n");

        for (Medicine medicine : list) {

            medicine.displayMedicine();
        }
    }
}