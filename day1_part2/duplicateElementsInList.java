package day1_part2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class duplicateElementsInList {
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<Integer>(Arrays.asList(9,2,4,1,2,8,9));
		
		HashMap<Integer, Integer> map = new HashMap<Integer, Integer>();
		
		for(int num : list)
		{
			map.put(num, map.getOrDefault(num, 0) + 1);
		}
		
		for(int key: map.keySet())
		{
			if(map.get(key) >1)
			{
				System.out.println("Duplicate: "+ key);
			}
		}
		
		
	}
}
