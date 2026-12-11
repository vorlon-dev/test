package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import com.google.firestore.p005v1.Value;
import p000.n91;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class BooleanConstant extends BooleanExpression {
    private final Expression.Constant constant;

    public BooleanConstant(Expression.Constant constant) {
        constant.getClass();
        this.constant = constant;
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public String canonicalId$com_google_firebase_firebase_firestore() {
        return this.constant.canonicalId$com_google_firebase_firebase_firestore();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BooleanConstant) {
            return nz1.m7903b(this.constant, ((BooleanConstant) obj).constant);
        }
        if (obj instanceof Expression.Constant) {
            return nz1.m7903b(this.constant, obj);
        }
        return false;
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public n91 evaluateFunction$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext) {
        evaluationContext.getClass();
        return this.constant.evaluateFunction$com_google_firebase_firebase_firestore(evaluationContext);
    }

    public final Expression.Constant getConstant() {
        return this.constant;
    }

    public int hashCode() {
        return this.constant.hashCode();
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public Value toProto$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return this.constant.getValue();
    }

    public String toString() {
        return this.constant.toString();
    }
}
