package com.google.firebase.firestore.model.mutation;

import p000.C0522cg;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class AutoValue_Overlay extends Overlay {
    private final int largestBatchId;
    private final Mutation mutation;

    public AutoValue_Overlay(int i, Mutation mutation) {
        this.largestBatchId = i;
        if (mutation != null) {
            this.mutation = mutation;
        } else {
            C0522cg.m1954n("Null mutation");
            throw null;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof Overlay) {
            Overlay overlay = (Overlay) obj;
            if (this.largestBatchId == overlay.getLargestBatchId() && this.mutation.equals(overlay.getMutation())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.firebase.firestore.model.mutation.Overlay
    public int getLargestBatchId() {
        return this.largestBatchId;
    }

    @Override // com.google.firebase.firestore.model.mutation.Overlay
    public Mutation getMutation() {
        return this.mutation;
    }

    public int hashCode() {
        return this.mutation.hashCode() ^ ((this.largestBatchId ^ 1000003) * 1000003);
    }

    public String toString() {
        return "Overlay{largestBatchId=" + this.largestBatchId + ", mutation=" + this.mutation + "}";
    }
}
