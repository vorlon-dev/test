package com.google.firebase.firestore.pipeline;

import com.google.firebase.firestore.Pipeline;
import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import com.google.firestore.p005v1.Value;
import p000.lu2;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class PipelineValueExpression extends Expression {
    private final Pipeline pipeline;

    public PipelineValueExpression(Pipeline pipeline) {
        pipeline.getClass();
        this.pipeline = pipeline;
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public String canonicalId$com_google_firebase_firebase_firestore() {
        return "pipeline(${pipeline.hashCode()})";
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public n91 evaluateFunction$com_google_firebase_firebase_firestore(EvaluationContext evaluationContext) {
        evaluationContext.getClass();
        return new n91() { // from class: com.google.firebase.firestore.pipeline.PipelineValueExpression$evaluateFunction$1
            @Override // p000.n91
            public final Void invoke(MutableDocument mutableDocument) {
                mutableDocument.getClass();
                throw new lu2("Pipeline evaluation not implemented");
            }
        };
    }

    public final Pipeline getPipeline() {
        return this.pipeline;
    }

    @Override // com.google.firebase.firestore.pipeline.Expression
    public Value toProto$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        Value valueBuild = Value.newBuilder().setPipelineValue(this.pipeline.toPipelineProto$com_google_firebase_firebase_firestore(userDataReader)).build();
        valueBuild.getClass();
        return valueBuild;
    }

    public String toString() {
        return "Pipeline(...)";
    }
}
