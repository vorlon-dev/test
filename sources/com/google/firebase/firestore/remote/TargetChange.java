package com.google.firebase.firestore.remote;

import com.google.firebase.firestore.model.DocumentKey;
import com.google.protobuf.ByteString;
import p000.bs1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class TargetChange {
    private final bs1 addedDocuments;
    private final boolean current;
    private final bs1 modifiedDocuments;
    private final bs1 removedDocuments;
    private final ByteString resumeToken;

    public TargetChange(ByteString byteString, boolean z, bs1 bs1Var, bs1 bs1Var2, bs1 bs1Var3) {
        this.resumeToken = byteString;
        this.current = z;
        this.addedDocuments = bs1Var;
        this.modifiedDocuments = bs1Var2;
        this.removedDocuments = bs1Var3;
    }

    public static TargetChange createSynthesizedTargetChangeForCurrentChange(boolean z, ByteString byteString) {
        return new TargetChange(byteString, z, DocumentKey.emptyKeySet(), DocumentKey.emptyKeySet(), DocumentKey.emptyKeySet());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || TargetChange.class != obj.getClass()) {
            return false;
        }
        TargetChange targetChange = (TargetChange) obj;
        if (this.current == targetChange.current && this.resumeToken.equals(targetChange.resumeToken) && this.addedDocuments.equals(targetChange.addedDocuments) && this.modifiedDocuments.equals(targetChange.modifiedDocuments)) {
            return this.removedDocuments.equals(targetChange.removedDocuments);
        }
        return false;
    }

    public bs1 getAddedDocuments() {
        return this.addedDocuments;
    }

    public bs1 getModifiedDocuments() {
        return this.modifiedDocuments;
    }

    public bs1 getRemovedDocuments() {
        return this.removedDocuments;
    }

    public ByteString getResumeToken() {
        return this.resumeToken;
    }

    public int hashCode() {
        return this.removedDocuments.f1709a.hashCode() + ((this.modifiedDocuments.f1709a.hashCode() + ((this.addedDocuments.f1709a.hashCode() + (((this.resumeToken.hashCode() * 31) + (this.current ? 1 : 0)) * 31)) * 31)) * 31);
    }

    public boolean isCurrent() {
        return this.current;
    }
}
