package com.google.firebase.firestore.core;

import com.google.firebase.firestore.RealtimePipeline;
import com.google.firebase.firestore.model.Document;
import java.util.Comparator;
import p000.C0522cg;
import p000.nz1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class QueryOrPipeline {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class PipelineWrapper extends QueryOrPipeline {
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

        public final RealtimePipeline component1$com_google_firebase_firebase_firestore() {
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

        public final RealtimePipeline getPipeline$com_google_firebase_firebase_firestore() {
            return this.pipeline;
        }

        public int hashCode() {
            return this.pipeline.hashCode();
        }

        @Override // com.google.firebase.firestore.core.QueryOrPipeline
        public String toString() {
            return "PipelineWrapper(pipeline=" + this.pipeline + ')';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class QueryWrapper extends QueryOrPipeline {
        private final Query query;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QueryWrapper(Query query) {
            super(null);
            query.getClass();
            this.query = query;
        }

        public static /* synthetic */ QueryWrapper copy$default(QueryWrapper queryWrapper, Query query, int i, Object obj) {
            if ((i & 1) != 0) {
                query = queryWrapper.query;
            }
            return queryWrapper.copy(query);
        }

        public final Query component1$com_google_firebase_firebase_firestore() {
            return this.query;
        }

        public final QueryWrapper copy(Query query) {
            query.getClass();
            return new QueryWrapper(query);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof QueryWrapper) && nz1.m7903b(this.query, ((QueryWrapper) obj).query);
        }

        public final Query getQuery$com_google_firebase_firebase_firestore() {
            return this.query;
        }

        public int hashCode() {
            return this.query.hashCode();
        }

        @Override // com.google.firebase.firestore.core.QueryOrPipeline
        public String toString() {
            return "QueryWrapper(query=" + this.query + ')';
        }
    }

    public /* synthetic */ QueryOrPipeline(si0 si0Var) {
        this();
    }

    public final String canonicalId() {
        if (this instanceof PipelineWrapper) {
            return ((PipelineWrapper) this).getPipeline$com_google_firebase_firebase_firestore().canonicalId$com_google_firebase_firebase_firestore();
        }
        if (!(this instanceof QueryWrapper)) {
            C0522cg.m1945e();
            return null;
        }
        String canonicalId = ((QueryWrapper) this).getQuery$com_google_firebase_firebase_firestore().getCanonicalId();
        canonicalId.getClass();
        return canonicalId;
    }

    public final Comparator<Document> comparator() {
        if (this instanceof PipelineWrapper) {
            return ((PipelineWrapper) this).getPipeline$com_google_firebase_firebase_firestore().comparator$com_google_firebase_firebase_firestore();
        }
        if (!(this instanceof QueryWrapper)) {
            C0522cg.m1945e();
            return null;
        }
        Comparator<Document> comparator = ((QueryWrapper) this).getQuery$com_google_firebase_firebase_firestore().comparator();
        comparator.getClass();
        return comparator;
    }

    public final boolean hasLimit() {
        if (this instanceof PipelineWrapper) {
            return ((PipelineWrapper) this).getPipeline$com_google_firebase_firebase_firestore().hasLimit$com_google_firebase_firebase_firestore();
        }
        if (this instanceof QueryWrapper) {
            return ((QueryWrapper) this).getQuery$com_google_firebase_firebase_firestore().hasLimit();
        }
        C0522cg.m1945e();
        return false;
    }

    public final boolean isPipeline() {
        return this instanceof PipelineWrapper;
    }

    public final boolean isQuery() {
        return this instanceof QueryWrapper;
    }

    public final boolean matches(Document document) {
        document.getClass();
        if (this instanceof PipelineWrapper) {
            return ((PipelineWrapper) this).getPipeline$com_google_firebase_firebase_firestore().matches$com_google_firebase_firebase_firestore(document);
        }
        if (this instanceof QueryWrapper) {
            return ((QueryWrapper) this).getQuery$com_google_firebase_firebase_firestore().matches(document);
        }
        C0522cg.m1945e();
        return false;
    }

    public final boolean matchesAllDocuments() {
        if (this instanceof PipelineWrapper) {
            return ((PipelineWrapper) this).getPipeline$com_google_firebase_firebase_firestore().matchesAllDocuments$com_google_firebase_firebase_firestore();
        }
        if (this instanceof QueryWrapper) {
            return ((QueryWrapper) this).getQuery$com_google_firebase_firebase_firestore().matchesAllDocuments();
        }
        C0522cg.m1945e();
        return false;
    }

    public final RealtimePipeline pipeline$com_google_firebase_firebase_firestore() {
        return ((PipelineWrapper) this).getPipeline$com_google_firebase_firebase_firestore();
    }

    public final Query query() {
        return ((QueryWrapper) this).getQuery$com_google_firebase_firebase_firestore();
    }

    public String toString() {
        if (this instanceof PipelineWrapper) {
            return ((PipelineWrapper) this).getPipeline$com_google_firebase_firebase_firestore().canonicalId$com_google_firebase_firebase_firestore();
        }
        if (!(this instanceof QueryWrapper)) {
            C0522cg.m1945e();
            return null;
        }
        String string = ((QueryWrapper) this).getQuery$com_google_firebase_firebase_firestore().toString();
        string.getClass();
        return string;
    }

    public final TargetOrPipeline toTargetOrPipeline() {
        if (this instanceof PipelineWrapper) {
            return new TargetOrPipeline.PipelineWrapper(((PipelineWrapper) this).getPipeline$com_google_firebase_firebase_firestore());
        }
        if (!(this instanceof QueryWrapper)) {
            C0522cg.m1945e();
            return null;
        }
        Target target = ((QueryWrapper) this).getQuery$com_google_firebase_firebase_firestore().toTarget();
        target.getClass();
        return new TargetOrPipeline.TargetWrapper(target);
    }

    private QueryOrPipeline() {
    }
}
