
package org.example.centralserver.service;

import org.example.centralserver.dto.TransactionRequest;
import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.*;

@Service
public class TransactionService {

    // Thread pool for concurrent processing
    private final ExecutorService executor =
            Executors.newFixedThreadPool(20);

    // To prevent duplicate trx processing
    private final Set<String> processedTransactions =
            ConcurrentHashMap.newKeySet();

    public void process(TransactionRequest request) {

        // Idempotency check
        if (!processedTransactions.add(request.getTrxId())) {
            System.out.println("Duplicate transaction ignored: "
                    + request.getTrxId());
            return;
        }

        executor.submit(() -> {
            try {
                // Simulate processing delay
                Thread.sleep(50);

                System.out.println("Processing transaction:");
                System.out.println("TRX ID: " + request.getTrxId());
                System.out.println("BANK: " + request.getBankId());
                System.out.println("Customer: " + request.getCustomerId());
                System.out.println("Amount: " + request.getAmount());

            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
    }
}

