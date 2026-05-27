package com.question.practice;

import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class IntermediateLevel {
	private static final Logger log = LoggerFactory.getLogger(IntermediateLevel.class);
	public static void main(String args[]) {
		List<Integer> x=Arrays.asList(1,2,3,4,5,6,7,8);
		log.info("Maximum element from the list::");
		int max=x.stream().mapToInt(Integer::intValue).max().getAsInt();
		System.out.println(max);
		log.info("Minimum element from the list::");
		int min=x.stream().mapToInt(Integer::intValue).min().getAsInt();
		System.out.println(min);
		log.info("Check Any Even number exists or not in the List");
		boolean ee=x.stream().anyMatch(i->i%2==0);
		System.out.println(ee);
		log.info("Check all positive number exists ::");
		boolean pe=x.stream().allMatch(i->i>0);
		System.out.println(pe);
		log.info("Check no negetive number exists ::");
		boolean ne=x.stream().noneMatch(i->i<0);
		System.out.println(ne);
		log.info("Find First Element::");
		Integer ff=x.stream().findFirst().get();
		System.out.println(ff);
		log.info("Skip First 3 Elements::");
		List<Integer> sl=x.stream().skip(3).collect(Collectors.toList());
		System.out.println(sl);
		log.info("First 5 Elements::");
		List<Integer> f5e=x.stream().limit(5).collect(Collectors.toList());
		System.out.println(f5e);
		log.info("Comma String String::");
		List<String> j=Arrays.asList("Java","Spring","Microservices","Java");
		String cs=j.stream().collect(Collectors.joining(","));
		System.out.println(cs);
		log.info("Convert List to Map::");
		Map<String,Integer> mp=j.stream().collect(Collectors.toMap(i->i,i->i.length(),(a,b)->a));
		System.out.println(mp);
		log.info("Convert List to Map::");
		Map<String,Integer> mp1=j.stream().collect(Collectors.toMap(i->i,i->i.length(),(a,b)->a,LinkedHashMap::new));
		System.out.println(mp1);
		
		
		
		
	}

}
