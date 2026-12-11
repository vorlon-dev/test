package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import com.google.firestore.p005v1.Value;
import p000.n91;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class BooleanField extends BooleanExpression {
    private final Field field;

    public BooleanField(Field field) {
        field.getClass();
        this.field = field;
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public String canonicalId$com_google_firebase_firebase_firestore() {
        return this.field.canonicalId$com_google_firebase_firebase_firestore();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BooleanField) {
            return nz1.m7903b(this.field, ((BooleanField) obj).field);
        }
        if (obj instanceof Field) {
            return nz1.m7903b(this.field, obj);
        }
        return false;
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public n91 evaluateFunction$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext) {
        evaluationContext.getClass();
        return this.field.evaluateFunction$com_google_firebase_firebase_firestore(evaluationContext);
    }

    public final Field getField() {
        return this.field;
    }

    public int hashCode() {
        return this.field.hashCode();
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public Value toProto$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return this.field.toProto$com_google_firebase_firebase_firestore(userDataReader);
    }

    public String toString() {
        return this.field.toString();
    }
}
