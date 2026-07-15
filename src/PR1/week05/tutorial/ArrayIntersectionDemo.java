package PR1.week05.tutorial;

import java.util.HashSet;
import java.util.Iterator;

public class ArrayIntersectionDemo {
	public static void main(String[] args) {
		// Create a HashSet
		HashSet<Integer> hs = new HashSet<>();

		// Create a HashSet
		HashSet<Integer> hs2 = new HashSet<>();

		// Add elements to the HashSet
		hs.add(20);
		hs.add(18);
		hs.add(10);
		hs.add(9);
		hs.add(30);

		// Add elements to the HashSet
		hs2.add(10);
		hs2.add(20);
		hs2.add(30);

		HashSet<Integer> intersect = findIntersect(hs, hs2);
		System.out.println(intersect.toString());
	}

	public static HashSet<Integer> findIntersect(HashSet<Integer> leftSet, HashSet<Integer> rightSet){
		HashSet<Integer> intersectSet = new HashSet<>();
		if (leftSet.size() > rightSet.size()) {
			HashSet<Integer> temp = leftSet;
			leftSet = rightSet;
			rightSet = temp;
		}
//		for (int mem : leftSet) {
//			if (rightSet.contains(mem)) {
//				intersectSet.add(mem);
//			}
//		}
		Iterator<Integer> itor = leftSet.iterator();
		while (itor.hasNext()) {
			int currentElement = itor.next();
			if (rightSet.contains(currentElement)){
				intersectSet.add(currentElement);
			}
		}
		return intersectSet;
	}
}
