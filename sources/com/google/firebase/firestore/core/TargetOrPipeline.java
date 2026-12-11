package com.google.firebase.firestore.core;

import com.google.firebase.firestore.RealtimePipeline;
import com.google.firebase.firestore.model.ResourcePath;
import p000.C0522cg;
import p000.nz1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class TargetOrPipeline {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class PipelineWrapper extends TargetOrPipeline {
        private final RealtimePipeline pipeline;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PipelineWrapper(RealtimePipeline realtimePipeline) {
            super(null);
            realtimePipeline.getClass();
            this.pipeline = realtimePipeline;
        }

        public static /* synthetic */ PipelineWrapper copy$default(PipelineWrapper pipelineWrapper, RealtimePipeline realtimePipeline, int i, Object obj) {
            if ((i & 1) != 0) {
                realtimePipeline = pipelineWrapper.pipeline;
            }
            return pipelineWrapper.copy(realtimePipeline);
        }

        public final RealtimePipeline component1() {
            return this.pipeline;
        }

        public final PipelineWrapper copy(RealtimePipeline realtimePipeline) {
            realtimePipeline.getClass();
            return new PipelineWrapper(realtimePipeline);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof PipelineWrapper) && nz1.m7903b(this.pipeline, ((PipelineWrapper) obj).pipeline);
        }

        public final RealtimePipeline getPipeline() {
            return this.pipeline;
        }

        public int hashCode() {
            return this.pipeline.hashCode();
        }

        @Override // com.google.firebase.firestore.core.TargetOrPipeline
        public String toString() {
            return "PipelineWrapper(pipeline=" + this.pipeline + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class TargetWrapper extends TargetOrPipeline {
        private final Target target;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public TargetWrapper(Target target) {
            super(null);
            target.getClass();
            this.target = target;
        }

        public static /* synthetic */ TargetWrapper copy$default(TargetWrapper targetWrapper, Target target, int i, Object obj) {
            if ((i & 1) != 0) {
                target = targetWrapper.target;
            }
            return targetWrapper.copy(target);
        }

        public final Target component1() {
            return this.target;
        }

        public final TargetWrapper copy(Target target) {
            target.getClass();
            return new TargetWrapper(target);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof TargetWrapper) && nz1.m7903b(this.target, ((TargetWrapper) obj).target);
        }

        public final Target getTarget() {
            return this.target;
        }

        public int hashCode() {
            return this.target.hashCode();
        }

        @Override // com.google.firebase.firestore.core.TargetOrPipeline
        public String toString() {
            return "TargetWrapper(target=" + this.target + ')';
        }
    }

    public /* synthetic */ TargetOrPipeline(si0 si0Var) {
        this();
    }

    public final String canonicalId() {
        if (this instanceof PipelineWrapper) {
            return ((PipelineWrapper) this).getPipeline().canonicalId$com_google_firebase_firebase_firestore();
        }
        if (!(this instanceof TargetWrapper)) {
            C0522cg.m1945e();
            return null;
        }
        String canonicalId = ((TargetWrapper) this).getTarget().getCanonicalId();
        canonicalId.getClass();
        return canonicalId;
    }

    public final ResourcePath getSingleDocPath() {
        String[] pipelineDocuments;
        if (this instanceof PipelineWrapper) {
            PipelineWrapper pipelineWrapper = (PipelineWrapper) this;
            if (PipelineUtilKt.getPipelineSourceType(pipelineWrapper.getPipeline()) == PipelineSourceType.DOCUMENTS && (pipelineDocuments = PipelineUtilKt.getPipelineDocuments(pipelineWrapper.getPipeline())) != null && pipelineDocuments.length == 1) {
                return ResourcePath.fromString(pipelineDocuments[0]);
            }
            return null;
        }
        if (!(this instanceof TargetWrapper)) {
            C0522cg.m1945e();
            return null;
        }
        TargetWrapper targetWrapper = (TargetWrapper) this;
        if (targetWrapper.getTarget().isDocumentQuery()) {
            return targetWrapper.getTarget().getPath();
        }
        return null;
    }

    public final boolean isPipeline() {
        return this instanceof PipelineWrapper;
    }

    public final boolean isTarget() {
        return this instanceof TargetWrapper;
    }

    public final RealtimePipeline pipeline$com_google_firebase_firebase_firestore() {
        return ((PipelineWrapper) this).getPipeline();
    }

    public final Target target() {
        return ((TargetWrapper) this).getTarget();
    }

    public String toString() {
        if (this instanceof PipelineWrapper) {
            return ((PipelineWrapper) this).getPipeline().canonicalId$com_google_firebase_firebase_firestore();
        }
        if (!(this instanceof TargetWrapper)) {
            C0522cg.m1945e();
            return null;
        }
        String string = ((TargetWrapper) this).getTarget().toString();
        string.getClass();
        return string;
    }

    private TargetOrPipeline() {
    }
}
