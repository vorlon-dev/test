package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import com.google.firestore.p005v1.Value;
import p000.ba0;
import p000.lu2;
import p000.n91;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class Variable extends Expression {
    private final String name;

    public Variable(String str) {
        str.getClass();
        this.name = str;
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public String canonicalId$com_google_firebase_firebase_firestore() {
        return ba0.m1379r(new StringBuilder("var("), this.name, ')');
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Variable) {
            return nz1.m7903b(this.name, ((Variable) obj).name);
        }
        return false;
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public n91 evaluateFunction$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext) {
        evaluationContext.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.Variable$evaluateFunction$1
            @Override // p000.n91
            public final Void invoke(MutableDocument mutableDocument) {
                mutableDocument.getClass();
                throw new lu2("Variable evaluation not implemented");
            }
        };
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public Value toProto$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        Value valueBuild = Value.newBuilder().setVariableReferenceValue(this.name).build();
        valueBuild.getClass();
        return valueBuild;
    }
}
