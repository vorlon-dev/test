package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import com.google.firestore.p005v1.Value;
import p000.n91;
import p000.nz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class AliasedExpression extends Selectable {
    private final String alias;
    private final Expression expr;

    public AliasedExpression(String str, Expression expression) {
        str.getClass();
        expression.getClass();
        this.alias = str;
        this.expr = expression;
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public String canonicalId$com_google_firebase_firebase_firestore() {
        return getExpr$com_google_firebase_firebase_firestore().canonicalId$com_google_firebase_firebase_firestore();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AliasedExpression)) {
            return false;
        }
        AliasedExpression aliasedExpression = (AliasedExpression) obj;
        return nz1.m7903b(getAlias$com_google_firebase_firebase_firestore(), aliasedExpression.getAlias$com_google_firebase_firebase_firestore()) && nz1.m7903b(getExpr$com_google_firebase_firebase_firestore(), aliasedExpression.getExpr$com_google_firebase_firebase_firestore());
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public n91 evaluateFunction$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext) {
        evaluationContext.getClass();
        return getExpr$com_google_firebase_firebase_firestore().evaluateFunction$com_google_firebase_firebase_firestore(evaluationContext);
    }

    @Override // com.google.firebase.firestore.pipeline.Selectable
    public String getAlias$com_google_firebase_firebase_firestore() {
        return this.alias;
    }

    @Override // com.google.firebase.firestore.pipeline.Selectable
    public Expression getExpr$com_google_firebase_firebase_firestore() {
        return this.expr;
    }

    public int hashCode() {
        return getExpr$com_google_firebase_firebase_firestore().hashCode() + (getAlias$com_google_firebase_firebase_firestore().hashCode() * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public Value toProto$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return getExpr$com_google_firebase_firebase_firestore().toProto$com_google_firebase_firebase_firestore(userDataReader);
    }
}
