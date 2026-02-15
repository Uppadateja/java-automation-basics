package tests;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Day2_Streams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Filtering
		Map<String, Integer> results = new HashMap();
		results.put("TC01", 1);
		results.put("TC02", 0);
		results.put("TC03", 1);
		results.put("TC04", 0);
		
		List<String> failedtests = results.entrySet()
		.stream()
		.filter(entry -> entry.getValue()==0)
		.map(entry -> entry.getKey())
		.collect(Collectors.toList());
		
		System.out.println(failedtests);
		
		//Sorting
		List<String> names = Arrays.asList("teja","sumanth", "venky","uppu","Apoorva");
		
		 List<String> SortingNames = names.stream().sorted().collect(Collectors.toList());
		 System.out.println(SortingNames);
		 
		 //mini challenge
		 List<Integer> numbers = Arrays.asList(10, 15, 20, 25, 30);
		 
		 numbers.stream()
		 .filter( c -> c>20)
		 .map(c -> c*2)
		 .forEach(System.out::println); //or c-> system.out.println(c)
		 
	}

}
