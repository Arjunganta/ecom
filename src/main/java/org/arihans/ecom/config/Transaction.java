package org.arihans.ecom.config;

import lombok.*;
import org.apache.logging.log4j.util.PropertySource;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Comparator;

@Builder
@AllArgsConstructor
@Getter
@Setter
@ToString
public class Transaction implements Comparable<Transaction> {

        private final  String transactionId;
        private final  String fromAccount;
        private final  String toAccount;
        private final  BigDecimal amount;
        private final  String currency;
        private final Instant timestamp;
        private final  TransactionStatus status;
        private final  TransactionType type;


    @Override
    public int compareTo(Transaction o) {
        return this.amount.compareTo(o.amount);
    }
}
