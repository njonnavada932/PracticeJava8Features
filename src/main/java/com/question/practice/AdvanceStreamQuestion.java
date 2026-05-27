package com.question.practice;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AdvanceStreamQuestion {
	private static final Logger log = LoggerFactory.getLogger(AdvanceStreamQuestion.class);
	public static void main(String[] args) {
		List<Integer> x=Arrays.asList(10,5,8,20,15);
		//Second highest number
		int high=x.stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElse(0);
		log.info("Highest Number=="+high);
		List<String> s=Arrays.asList("banana".split(""));
		Map<String, Long> p=s.stream().collect(Collectors.groupingBy(y->y,Collectors.counting()));
		log.info("frequency=="+p);
		List<Integer> y=Arrays.asList(1,2,3,2,4,1,5);
		List<Integer> l=y.stream().collect(Collectors.groupingBy(i->i,Collectors.counting()))
		.entrySet().stream().filter(e->e.getValue()>1).map(Map.Entry::getKey).collect(Collectors.toList());
		log.info("duplicate elements::"+l);
		List<Integer> l1=y.stream().collect(Collectors.groupingBy(i->i,Collectors.counting()))
				.entrySet().stream().filter(e->e.getValue()==1).map(Map.Entry::getKey).collect(Collectors.toList());
				log.info("unique elements::"+l1);
		List<String> q1=Arrays.asList("hello".split(""));
		List<String> s3=q1.stream().collect(Collectors.groupingBy(e->e,Collectors.counting())).
		entrySet().stream().filter(f->f.getValue()==1).map(Map.Entry::getKey).collect(Collectors.toList());
		log.info("Unique character=="+s3);
		List<Integer> pn=y.stream().filter(AdvanceStreamQuestion::isPrime).distinct().collect(Collectors.toList());
		log.info("prime numbers of list=="+pn);
		int g=17;
		boolean isPrime=g>1&&IntStream.rangeClosed(2,(int) Math.sqrt(g)).noneMatch(i->g%i==0);
		System.out.println(g+" is prime true or false::"+isPrime);
	}
	
	public static boolean isPrime(Integer value) {
		for(int i=2;i<=Math.sqrt(value);i++) {
			if(value%i==0) {
				return false;
			}
		}
		return true;
	}

}
