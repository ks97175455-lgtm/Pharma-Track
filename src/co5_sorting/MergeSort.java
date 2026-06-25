package co5_sorting;

import java.util.ArrayList;

import model.Medicine;

public class MergeSort {

    public void sort(ArrayList<Medicine> list) {

        if (list.size() <= 1)
            return;

        mergeSort(list, 0, list.size() - 1);
    }

    private void mergeSort(ArrayList<Medicine> list,
                           int left,
                           int right) {

        if (left < right) {

            int mid = (left + right) / 2;

            mergeSort(list, left, mid);

            mergeSort(list, mid + 1, right);

            merge(list, left, mid, right);
        }
    }

    private void merge(ArrayList<Medicine> list,
                       int left,
                       int mid,
                       int right) {

        ArrayList<Medicine> temp =
                new ArrayList<>();

        int i = left;
        int j = mid + 1;

        while (i <= mid && j <= right) {

            if (list.get(i).getMedicineId()
                    <= list.get(j).getMedicineId()) {

                temp.add(list.get(i));
                i++;
            }

            else {

                temp.add(list.get(j));
                j++;
            }
        }

        while (i <= mid) {

            temp.add(list.get(i));
            i++;
        }

        while (j <= right) {

            temp.add(list.get(j));
            j++;
        }

        for (int k = 0; k < temp.size(); k++) {

            list.set(left + k,
                    temp.get(k));
        }
    }

    public void display(ArrayList<Medicine> list) {

        System.out.println("\nMerge Sort Result");

        for (Medicine medicine : list) {

            medicine.displayMedicine();
        }
    }
}