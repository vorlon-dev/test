package com.google.firebase.firestore.remote;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ExistenceFilter {
    private final int count;
    private com.google.firestore.p005v1.BloomFilter unchangedNames;

    public ExistenceFilter(int i, com.google.firestore.p005v1.BloomFilter bloomFilter) {
        this.count = i;
        this.unchangedNames = bloomFilter;
    }

    public int getCount() {
        return this.count;
    }

    public com.google.firestore.p005v1.BloomFilter getUnchangedNames() {
        return this.unchangedNames;
    }

    public String toString() {
        return "ExistenceFilter{count=" + this.count + ", unchangedNames=" + this.unchangedNames + '}';
    }

    public ExistenceFilter(int i) {
        this.count = i;
    }
}
