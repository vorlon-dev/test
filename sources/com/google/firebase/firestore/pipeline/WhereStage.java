package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.pipeline.evaluation.EvaluateResult;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import com.google.firestore.p005v1.Value;
import java.util.ArrayList;
import java.util.List;
import p000.AbstractC2606oe;
import p000.n91;
import p000.nz1;
import p000.qw3;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class WhereStage extends Stage<WhereStage> {
    private final Expression condition;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WhereStage(Expression expression, InternalOptions internalOptions) {
        super("where", internalOptions, null);
        expression.getClass();
        internalOptions.getClass();
        this.condition = expression;
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public qw3 args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        return AbstractC2606oe.m8078d(new Value[]{this.condition.toProto$com_google_firebase_firebase_firestore(userDataReader)});
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        return getName$com_google_firebase_firebase_firestore() + '(' + this.condition.canonicalId$com_google_firebase_firebase_firestore() + ')';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WhereStage)) {
            return false;
        }
        WhereStage whereStage = (WhereStage) obj;
        return nz1.m7903b(this.condition, whereStage.condition) && nz1.m7903b(getOptions$com_google_firebase_firebase_firestore(), whereStage.getOptions$com_google_firebase_firebase_firestore());
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public List<MutableDocument> evaluate$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext, List<MutableDocument> list) {
        evaluationContext.getClass();
        list.getClass();
        n91 n91VarEvaluateFunction$com_google_firebase_firebase_firestore = this.condition.evaluateFunction$com_google_firebase_firebase_firestore(evaluationContext);
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Value value = ((EvaluateResult) n91VarEvaluateFunction$com_google_firebase_firebase_firestore.invoke((MutableDocument) obj)).getValue();
            if (value != null ? value.getBooleanValue() : false) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final Expression getCondition$com_google_firebase_firebase_firestore() {
        return this.condition;
    }

    public int hashCode() {
        return getOptions$com_google_firebase_firebase_firestore().hashCode() + (this.condition.hashCode() * 31);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public WhereStage self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        internalOptions.getClass();
        return new WhereStage(this.condition, internalOptions);
    }

    public /* synthetic */ WhereStage(Expression expression, InternalOptions internalOptions, int i, si0 si0Var) {
        this(expression, (i & 2) != 0 ? InternalOptions.EMPTY : internalOptions);
    }
}
