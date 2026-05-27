package com.question.practice;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamMethodsExamples {
	public static void main(String args[]) {
		List<Integer> x=Arrays.asList(1,2,3,23,2,1,5,8,10,12,90,76);
		List<Integer> y=x.stream().distinct().sorted().limit(9).skip(2).collect(Collectors.toList());
		y.stream().forEach(System.out::println);
		Integer reduce=y.stream().reduce((a,b)->a+b).get();
		System.out.println(reduce);
		boolean anyMatch=y.stream().anyMatch(i->i%2==0);
		boolean allMatch=y.stream().allMatch(i->i%2==0);
		boolean noneMatch=y.stream().noneMatch(i->i%3==0);
		System.out.println(anyMatch+" "+allMatch+" "+noneMatch);
		
	}

}
