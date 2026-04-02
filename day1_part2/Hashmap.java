package day1_part2;

import java.util.HashMap;
import java.util.Map;

public class Hashmap {
	public static void main(String[] args) {
		HashMap<String, Double> list = new HashMap<String, Double>();
		
		list.put("Deepak", 98.99);
		list.put("Kiran", 89.87);
		list.put("Rahul", 87.98);
		list.put("Khushal", 74.32);
		
		System.out.println(list.entrySet());
		
//		System.out.println(list.keySet());
//		System.out.println(list.get("Deepak"));

		double max_score = -1;
		String topStudent = "";
//		
//		for(Double score : list.values())
//		{
//			if(score>max_score)
//				max_score = score;
//		}
//		
//		System.out.println(max_score);
		
//		for(Map.Entry<String , Double> entry:list.entrySet())
//		{
//			if(entry.getValue() > max_score)
//			{
//				max_score = entry.getValue();
//				topStudent = entry.getKey();
//			}
//		}
//		
//		System.out.println(topStudent);
	}
}
