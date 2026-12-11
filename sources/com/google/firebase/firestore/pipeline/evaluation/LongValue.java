package com.google.firebase.firestore.pipeline.evaluation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class LongValue implements FirestoreNumber {
    private final long value;

    public LongValue(long j) {
        this.value = j;
    }

    public static /* synthetic */ LongValue copy$default(LongValue longValue, long j, int i, Object obj) {
        if ((i & 1) != 0) {
            j = longValue.value;
        }
        return longValue.copy(j);
    }

    public final long component1() {
        return this.value;
    }

    public final LongValue copy(long j) {
        return new LongValue(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LongValue) && this.value == ((LongValue) obj).value;
    }

    public final long getValue() {
        return this.value;
    }

    public int hashCode() {
        return Long.hashCode(this.value);
    }

    public String toString() {
        return "LongValue(value=" + this.value + ')';
    }
}
