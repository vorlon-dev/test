package com.google.firebase.firestore.pipeline.evaluation;

import com.google.firebase.firestore.RealtimePipeline;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class EvaluationContext {
    private final RealtimePipeline pipeline;

    public EvaluationContext(RealtimePipeline realtimePipeline) {
        realtimePipeline.getClass();
        this.pipeline = realtimePipeline;
    }

    public final RealtimePipeline getPipeline() {
        return this.pipeline;
    }
}
