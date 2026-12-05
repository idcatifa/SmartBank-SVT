package com.smartbank.util;


import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.junit.jupiter.api.Assertions.*;

public class AccountNumberGeneratorConcurrencyTest {

    @Test
    void shouldGenerateUniqueAccountNumbersForMultipleThreads()
            throws Exception {

        int numberOfRequests = 100;

        ExecutorService executor =
                Executors.newFixedThreadPool(10);

        try {
            List<Future<String>> results = new ArrayList<>();

            for (int i = 0; i < numberOfRequests; i++) {
                Future<String> result =
                        executor.submit(
                                AccountNumberGenerator::generateAccountNumber
                        );

                results.add(result);
            }

            Set<String> accountNumbers = new HashSet<>();

            for (Future<String> result : results) {
                accountNumbers.add(result.get());
            }

            assertEquals(numberOfRequests, accountNumbers.size());

        } finally {
            executor.shutdown();
        }
    }
}
