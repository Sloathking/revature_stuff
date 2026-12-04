package com.cts;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class TestArrayAI {
	public static void main(String[] args) {
        List<Float> scores = new ArrayList<>();
        scores.add(85.5f);
        scores.add(92.0f);
        scores.add(78.25f);

        // 1. Enhanced for-loop
        for (float score : scores) {
            System.out.println(score);
        }

        // 2. Traditional for-loop
        for (int i = 0; i < scores.size(); i++) {
            System.out.println(scores.get(i));
        }

        // 3. Iterator
        Iterator<Float> iterator = scores.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
        }

        // 4. ListIterator (supports forward and backward traversal)
        var listIterator = scores.listIterator();
        while (listIterator.hasNext()) {
            System.out.println(listIterator.next());
        }
        while (listIterator.hasPrevious()) {
            System.out.println(listIterator.previous());
        }

        // 5. forEach method
        scores.forEach(score -> System.out.println(score));

        // 6. Stream API
        scores.stream().forEach(score -> System.out.println(score));

        // 7. Parallel stream
        scores.parallelStream().forEach(score -> System.out.println(score));

        // 8. Indexed stream
        for (int i = 0; i < scores.size(); i++) {
            System.out.println("Index " + i + ": " + scores.get(i));
        }
    }
}
