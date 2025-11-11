package com.example;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        NumberSummarizerInterface summarizer = new NumberSummarizer();

        System.out.println("Enter numbers separated by space:");
        String input = scanner.nextLine();
        String commaSeparatedInput = input.trim().replaceAll("\\s+", ",");

        Collection<Integer> collected = summarizer.collect(commaSeparatedInput);
        String summarized = summarizer.summarizeCollection(collected);

        System.out.println("Summarized Ranges: " + summarized);
    }
}
