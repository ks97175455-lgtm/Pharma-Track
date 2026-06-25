package co5_sorting;

import java.util.ArrayList;
import model.Medicine;

public class QuickSort {

    public void sort(ArrayList<Medicine> list) {

        quickSort(list, 0, list.size() - 1);
    }

    private void quickSort(ArrayList<Medicine> list,
                           int low,
                           int high) {

        if (low < high) {

            int pivot = partition(list, low, high);

            quickSort(list, low, pivot - 1);

            quickSort(list, pivot + 1, high);
        }
    }

    private int partition(ArrayList<Medicine> list,
                          int low,
                          int high) {

        int pivot =
                list.get(high).getMedicineId();

        int i = low - 1;

        for (int j = low; j < high; j++) {

            if (list.get(j).getMedicineId() <= pivot) {

                i++;

                Medicine temp = list.get(i);
                list.set(i, list.get(j));
                list.set(j, temp);
            }
        }

        Medicine temp = list.get(i + 1);
        list.set(i + 1, list.get(high));
        list.set(high, temp);

        return i + 1;
    }

    public void display(ArrayList<Medicine> list) {

        System.out.println("\nQuick Sort Result\n");

        for (Medicine medicine : list) {

            medicine.displayMedicine();
        }
    }
}