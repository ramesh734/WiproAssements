package com.wipro.java8;

import java.util.Arrays;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;

public class StreamExJava8 {
	public static void main(String[] args) {
	List<String> strList = Arrays.asList("Rat","Lion","Tiger","Elephant","Bat","","null");
	System.out.println(strList);
	long count = strList.stream().filter((str)->str.length() == 3).count();
	System.out.println("ESCount "+ count);
	
	List<String> str3 = strList.stream().filter((str)->str.length()==3).collect(Collectors.toList());
	System.out.println("StringswithLength3"+str3);
	long escount = strList.stream().filter((str)->str.isEmpty()).count();
	System.out.println("ESCount "+ escount);
	List<Integer> intList = Arrays.asList(4,5,1,7,9,2,3);
	System.out.println(intList);

	IntSummaryStatistics stat = intList.stream().mapToInt((i)->i).summaryStatistics();
	System.out.println("MAX: " +stat.getMax());
	System.out.println("MIN: " +stat.getMin());
	System.out.println("SUM: " +stat.getSum());
	System.out.println("COUNT: " +stat.getCount());
	System.out.println("AVERAGE : " +stat.getAverage());
	long count1 = intList.stream().filter((num) -> num >5).count();
	System.out.println("greater than 5:" +count1);

	
	

	
		// TODO Auto-generated method stub

	}

}
