package com.question.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BeginnerLevel {
	private static final Logger log = LoggerFactory.getLogger(BeginnerLevel.class);

	public static void main(String[] args) {

		List<Integer> x = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8);
		log.info("All Even Numbers:: ");
		x.stream().filter(i -> i % 2 == 0).forEach(i -> System.out.print(i + " "));
		System.out.println();
		log.info("All Odd Numbers::");
		x.stream().filter(i -> i % 2 != 0).forEach(i -> System.out.print(i + " "));
		System.out.println();
		log.info("Multiple of Each Number::");
		x.stream().map(i -> (int) Math.pow(i, 2)).forEach(i -> System.out.print(i + " "));
		System.out.println();
		log.info("Multiple of Each Number as List::");
		List<Integer> mx = x.stream().map(i -> (int) Math.pow(i, 2)).collect(Collectors.toList());
		System.out.println(mx);
		log.info("Complete List to Upper Case::");
		List<String> s = Arrays.asList("java", "spring", "python");
		List<String> s1 = s.stream().map(i -> i.toUpperCase()).collect(Collectors.toList());
		System.out.println(s1);
		log.info("Length of each String in the List");
		List<Integer> s2 = s.stream().map(i -> i.length()).collect(Collectors.toList());
		System.out.println(s2);
		log.info("Distinct Elements in the List");
		List<Integer> d = Arrays.asList(1, 1, 2, 2, 3, 4, 4);
		List<Integer> d1 = d.stream().distinct().collect(Collectors.toList());
		System.out.println(d1);
		log.info("Sorting the list");
		List<Integer> d2 = d.stream().sorted().collect(Collectors.toList());
		System.out.println(d2);
		log.info("Reverse order::");
		List<Integer> d3 = d.stream().sorted(Comparator.reverseOrder()).collect(Collectors.toList());
		System.out.println(d3);
		log.info("Count Even Numbers");
		long ec = x.stream().filter(i -> i % 2 == 0).count();
		System.out.println(ec);
		log.info("Sum Of numbers::");
		Integer sum = x.stream().reduce(0, (a, b) -> a + b);
		System.out.println(sum);
		log.info("Sum of numbers with sum aggregate function::");
		int sum1 = x.stream().mapToInt(Integer::intValue).sum();
		System.out.println(sum1);

	}

}
