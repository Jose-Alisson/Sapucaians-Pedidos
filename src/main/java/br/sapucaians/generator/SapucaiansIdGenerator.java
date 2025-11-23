package br.sapucaians.generator;

import org.hibernate.engine.spi.SharedSessionContractImplementor;
import org.hibernate.id.IdentifierGenerator;

import java.security.SecureRandom;

public class SapucaiansIdGenerator implements IdentifierGenerator {

    private static final SecureRandom random = new SecureRandom();

    @Override
    public Object generate(SharedSessionContractImplementor sharedSessionContractImplementor, Object o) {
        long nanos = System.nanoTime();
        int extra = random.nextInt();
        return Long.toHexString(nanos) + Integer.toHexString(extra); // ex: "1a2b3c4d5e6f7"
    }
}
