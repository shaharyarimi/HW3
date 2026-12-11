package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		for(int i =0; i<mapsList.size();i++)
		{
	    	Set<Character> Ch = mapsList.get(i).keySet();
			for (Character ch :Ch){
					if(!counts.containsKey(ch)){
						counts.put(ch, new HashMap<>());
					}
					Map<String, Integer> innermap = counts.get(ch);
					for(String s : mapsList.get(i).get(ch)){
						int currentCount = innermap.getOrDefault(s,0);
						innermap.put(s,currentCount+1); 
					}
				}
		}
		Map<Character,Integer> results = new HashMap<>();
		for(Character ch : counts.keySet()){
			int max =0 ;
			for(int count : counts.get(ch).values()){
				if (count > max)
					max = count;
			}
			results.put(ch,max);
		}
		return results;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		ArrayList<Integer> sorted = new ArrayList<>(lst);
		Collections.sort(sorted, new WeirdComparator(p));
		return sorted;
	}
	private static class WeirdComparator implements Comparator<Integer> {
        private int p;

        public WeirdComparator(int p) {
            this.p = p;
        }

        @Override
        public int compare(Integer a, Integer b) {
            return Double.compare(Math.cos(a % p), Math.cos(b % p));
        }
    }
}
