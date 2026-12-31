package com.claim.common.core.money;

import java.util.Objects;

public final class MoneyFen {

    private final long fen;

    public MoneyFen(long fen) {
        if (fen < 0) {
            throw new IllegalArgumentException("fen must be >= 0");
        }
        this.fen = fen;
    }

    public static MoneyFen of(long fen) {
        return new MoneyFen(fen);
    }

    public long fen() {
        return fen;
    }

    public MoneyFen plus(MoneyFen other) {
        return new MoneyFen(Math.addExact(this.fen, other.fen));
    }

    public MoneyFen minus(MoneyFen other) {
        return new MoneyFen(Math.subtractExact(this.fen, other.fen));
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MoneyFen moneyFen)) {
            return false;
        }
        return fen == moneyFen.fen;
    }

    @Override
    public int hashCode() {
        return Objects.hash(fen);
    }

    @Override
    public String toString() {
        return fen + "fen";
    }
}
