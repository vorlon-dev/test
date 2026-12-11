package com.google.firebase.firestore.pipeline;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class AliasedAggregate {
    private final String alias;
    private final AggregateFunction expr;

    public AliasedAggregate(String str, AggregateFunction aggregateFunction) {
        str.getClass();
        aggregateFunction.getClass();
        this.alias = str;
        this.expr = aggregateFunction;
    }

    public final String getAlias$com_google_firebase_firebase_firestore() {
        return this.alias;
    }

    public final AggregateFunction getExpr$com_google_firebase_firebase_firestore() {
        return this.expr;
    }
}
