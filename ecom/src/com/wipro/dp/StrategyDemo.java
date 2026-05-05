package com.wipro.dp;

import java.util.Arrays;

interface SortingStrategy{
void sort (int[] array); 
		
	}
	class Sorter {

		SortingStrategy st;

		public Sorter(SortingStrategy st) {
			this.st = st;

		}

		public void setSt(SortingStrategy st) {
			this.st = st;
		}

		public void sort(int[] array) {
			st.sort(array);
		}

	}
	class BubbleSortStrategy implements SortingStrategy {

		@Override
		public void sort(int[] array) {
			System.out.println("BUBBLE SORT");
			int n = array.length;
			for (int i = 0; i < n - 1; i++) {
				for (int j = 0; j < n - i -1; j++) {
					if (array[j] > array[j + 1]) {
						int temp = array[j];
						array[j] = array[j + 1];
						array[j + 1] = temp;

					}
				}
			}
		}

	}
	class InsertionSortStrategy implements SortingStrategy {

		@Override
		public void sort(int[] array1) {
			System.out.println("INSERTION SORT");
			
			for (int i = 1; i < array1.length; i++) {
				int value = array1[i];
				int j;
				for (j = i-1; j >= 0 && array1[j] > value; j--)
					array1[j+1] = array1[j];
				array1[j+1] = value;
			}
			//System.out.println(a);
		}

	}
public class StrategyDemo {
	

	public static void main(String[] args) {
		int[] array = { 5, 3, 8, 4, 2 };
		int[] array1 = { 15, 53, 8, 14, 2 };

		SortingStrategy st1 = new BubbleSortStrategy();
		SortingStrategy st2 = new InsertionSortStrategy();

		Sorter sorter1 = new Sorter(st1);
		sorter1.sort(array);
		System.out.println(Arrays.toString(array));

		Sorter sorter2 = new Sorter(st2);
		sorter2.sort(array1);
		System.out.println(Arrays.toString(array1));

	}

}
