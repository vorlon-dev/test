package com.google.firebase.firestore;

import com.google.firebase.firestore.core.AsyncEventListener;
import com.google.firebase.firestore.core.EventManager;
import com.google.firebase.firestore.core.FirestoreClient;
import com.google.firebase.firestore.core.QueryListener;
import com.google.firebase.firestore.core.QueryOrPipeline;
import com.google.firebase.firestore.core.ViewSnapshot;
import com.google.firebase.firestore.model.Document;
import com.google.firebase.firestore.model.DocumentSet;
import com.google.firebase.firestore.model.MutableDocument;
import com.google.firebase.firestore.pipeline.BooleanExpression;
import com.google.firebase.firestore.pipeline.BooleanFunctionExpression;
import com.google.firebase.firestore.pipeline.Expression;
import com.google.firebase.firestore.pipeline.Field;
import com.google.firebase.firestore.pipeline.FunctionExpression;
import com.google.firebase.firestore.pipeline.InternalOptions;
import com.google.firebase.firestore.pipeline.LimitStage;
import com.google.firebase.firestore.pipeline.OffsetStage;
import com.google.firebase.firestore.pipeline.Ordering;
import com.google.firebase.firestore.pipeline.SortStage;
import com.google.firebase.firestore.pipeline.Stage;
import com.google.firebase.firestore.pipeline.WhereStage;
import com.google.firebase.firestore.pipeline.evaluation.EvaluationContext;
import com.google.firebase.firestore.remote.RemoteSerializer;
import com.google.firebase.firestore.util.Assert;
import com.google.firebase.firestore.util.Executors;
import com.google.firestore.p005v1.StructuredPipeline;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.Executor;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.AbstractC2580nw;
import p000.AbstractC2606oe;
import p000.C0522cg;
import p000.C1455fv;
import p000.C2465le;
import p000.EnumC2805ss;
import p000.a82;
import p000.ba1;
import p000.bb4;
import p000.f11;
import p000.gr3;
import p000.gs0;
import p000.h10;
import p000.im4;
import p000.j10;
import p000.jd1;
import p000.jr0;
import p000.kh0;
import p000.n32;
import p000.nh2;
import p000.nz1;
import p000.oj3;
import p000.pa4;
import p000.pg3;
import p000.rd2;
import p000.si0;
import p000.tq3;
import p000.vz1;
import p000.w52;
import p000.x21;
import p000.yn0;
import p000.zn0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class RealtimePipeline {
    private final FirebaseFirestore firestore;
    private final EventManager.ListenOptions internalOptions;
    private final w52 rewrittenStages$delegate;
    private final RemoteSerializer serializer;
    private final List<Stage<?>> stages;
    private final UserDataReader userDataReader;

    /* JADX INFO: renamed from: com.google.firebase.firestore.RealtimePipeline$snapshots$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "com.google.firebase.firestore.RealtimePipeline$snapshots$1", m6770f = "RealtimePipeline.kt", m6771l = {428}, m6772m = "invokeSuspend")
    public static final class C06361 extends pa4 implements ba1 {
        final /* synthetic */ ListenOptions $options;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C06361(ListenOptions listenOptions, Continuation<? super C06361> continuation) {
            super(2, continuation);
            this.$options = listenOptions;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        public static final void invokeSuspend$lambda$0(pg3 pg3Var, Snapshot snapshot, FirebaseFirestoreException firebaseFirestoreException) {
            if (snapshot != null) {
                ((AbstractC2580nw) pg3Var).f11421d.mo12216trySendJP2dKIU(snapshot);
            } else {
                ((AbstractC2580nw) pg3Var).f11421d.m11067f(firebaseFirestoreException, false);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invokeSuspend$lambda$1(ListenerRegistration listenerRegistration) {
            listenerRegistration.remove();
            return Unit.INSTANCE;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C06361 c06361 = RealtimePipeline.this.new C06361(this.$options, continuation);
            c06361.L$0 = obj;
            return c06361;
        }

        @Override // p000.ba1
        public final Object invoke(pg3 pg3Var, Continuation<? super Unit> continuation) {
            return ((C06361) create(pg3Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                pg3 pg3Var = (pg3) this.L$0;
                C0642c c0642c = new C0642c(RealtimePipeline.this.addSnapshotListener(this.$options, new C0641b(pg3Var, 2)), 2);
                this.label = 1;
                if (im4.m4987f(pg3Var, c0642c, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RealtimePipeline(FirebaseFirestore firebaseFirestore, RemoteSerializer remoteSerializer, UserDataReader userDataReader, List<? extends Stage<?>> list, EventManager.ListenOptions listenOptions) {
        remoteSerializer.getClass();
        userDataReader.getClass();
        list.getClass();
        this.firestore = firebaseFirestore;
        this.serializer = remoteSerializer;
        this.userDataReader = userDataReader;
        this.stages = list;
        this.internalOptions = listenOptions;
        this.rewrittenStages$delegate = new bb4(new C2465le(this, 18));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSnapshotListener$lambda$1(EventListener eventListener, RealtimePipeline realtimePipeline, ListenOptions listenOptions, ViewSnapshot viewSnapshot, FirebaseFirestoreException firebaseFirestoreException) {
        Snapshot snapshot;
        if (viewSnapshot != null) {
            FirebaseFirestore firebaseFirestore = realtimePipeline.firestore;
            firebaseFirestore.getClass();
            snapshot = new Snapshot(viewSnapshot, firebaseFirestore, listenOptions);
        } else {
            snapshot = null;
        }
        eventListener.onEvent(snapshot, firebaseFirestoreException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ListenerRegistration addSnapshotListener$lambda$3(RealtimePipeline realtimePipeline, ListenOptions listenOptions, AsyncEventListener asyncEventListener, FirestoreClient firestoreClient) {
        firestoreClient.getClass();
        QueryListener queryListenerListen = firestoreClient.listen(new QueryOrPipeline.PipelineWrapper(realtimePipeline), listenOptions.toListenOptions$com_google_firebase_firebase_firestore(), asyncEventListener);
        queryListenerListen.getClass();
        return new zn0(asyncEventListener, firestoreClient, queryListenerListen, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addSnapshotListener$lambda$3$lambda$2(AsyncEventListener asyncEventListener, FirestoreClient firestoreClient, QueryListener queryListener) {
        asyncEventListener.mute();
        firestoreClient.getClass();
        firestoreClient.stopListening(queryListener);
    }

    private final RealtimePipeline append(Stage<?> stage) {
        return with(h10.m4373O0(this.stages, stage));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence canonicalId$lambda$6(Stage stage) {
        stage.getClass();
        return stage.canonicalId$com_google_firebase_firebase_firestore();
    }

    private final EvaluationContext evaluateContext() {
        return new EvaluationContext(this);
    }

    private final SortStage getLastEffectiveSortStage() {
        Stage stage;
        List<Stage<?>> rewrittenStages$com_google_firebase_firebase_firestore = getRewrittenStages$com_google_firebase_firebase_firestore();
        rewrittenStages$com_google_firebase_firebase_firestore.getClass();
        Iterator it = new nh2(rewrittenStages$com_google_firebase_firebase_firestore).iterator();
        do {
            ListIterator listIterator = ((tq3) it).f16335a;
            if (!listIterator.hasPrevious()) {
                throw Assert.fail("RealtimePipeline must contain at least one Sort stage (ensured by RewriteStages).", new Object[0]);
            }
            stage = (Stage) listIterator.previous();
        } while (!(stage instanceof SortStage));
        return (SortStage) stage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List rewrittenStages_delegate$lambda$5(RealtimePipeline realtimePipeline) {
        a82 a82VarM6405E = jd1.m6405E();
        boolean z = false;
        for (Stage<?> stage : realtimePipeline.stages) {
            if ((stage instanceof LimitStage) || (stage instanceof OffsetStage)) {
                if (!z) {
                    a82VarM6405E.add(SortStage.Companion.getBY_DOCUMENT_ID$com_google_firebase_firebase_firestore());
                    z = true;
                }
                a82VarM6405E.add(stage);
            } else if (stage instanceof SortStage) {
                a82VarM6405E.add(((SortStage) stage).withStableOrdering$com_google_firebase_firebase_firestore());
                z = true;
            } else {
                a82VarM6405E.add(stage);
            }
        }
        if (!z) {
            a82VarM6405E.add(SortStage.Companion.getBY_DOCUMENT_ID$com_google_firebase_firebase_firestore());
        }
        return jd1.m6422c(a82VarM6405E);
    }

    private final RealtimePipeline with(List<? extends Stage<?>> list) {
        return new RealtimePipeline(this.firestore, this.serializer, this.userDataReader, list, null, 16, null);
    }

    public final ListenerRegistration addSnapshotListener(Executor executor, ListenOptions listenOptions, EventListener<Snapshot> eventListener) {
        executor.getClass();
        listenOptions.getClass();
        eventListener.getClass();
        AsyncEventListener asyncEventListener = new AsyncEventListener(executor, new yn0(eventListener, this, listenOptions, 2));
        FirebaseFirestore firebaseFirestore = this.firestore;
        firebaseFirestore.getClass();
        Object objCallClient = firebaseFirestore.callClient(new f11(this, listenOptions, asyncEventListener, 1));
        objCallClient.getClass();
        return (ListenerRegistration) objCallClient;
    }

    public final String canonicalId$com_google_firebase_firebase_firestore() {
        return h10.m4367I0(getRewrittenStages$com_google_firebase_firebase_firestore(), "|", null, null, new rd2(11), 30);
    }

    public final Comparator<Document> comparator$com_google_firebase_firebase_firestore() {
        return getLastEffectiveSortStage().comparator$com_google_firebase_firebase_firestore(evaluateContext());
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RealtimePipeline)) {
            return false;
        }
        RealtimePipeline realtimePipeline = (RealtimePipeline) obj;
        if (nz1.m7903b(this.serializer.databaseId(), realtimePipeline.serializer.databaseId())) {
            return nz1.m7903b(getRewrittenStages$com_google_firebase_firebase_firestore(), realtimePipeline.getRewrittenStages$com_google_firebase_firebase_firestore());
        }
        return false;
    }

    public final List<MutableDocument> evaluate$com_google_firebase_firebase_firestore(List<MutableDocument> list) {
        list.getClass();
        EvaluationContext evaluationContext = new EvaluationContext(this);
        Iterator<T> it = getRewrittenStages$com_google_firebase_firebase_firestore().iterator();
        while (it.hasNext()) {
            list = ((Stage) it.next()).evaluate$com_google_firebase_firebase_firestore(evaluationContext, list);
        }
        return list;
    }

    public final FirebaseFirestore getFirestore$com_google_firebase_firebase_firestore() {
        return this.firestore;
    }

    public final EventManager.ListenOptions getInternalOptions$com_google_firebase_firebase_firestore() {
        return this.internalOptions;
    }

    public final List<Stage<?>> getRewrittenStages$com_google_firebase_firebase_firestore() {
        return (List) this.rewrittenStages$delegate.getValue();
    }

    public final RemoteSerializer getSerializer$com_google_firebase_firebase_firestore() {
        return this.serializer;
    }

    public final List<Stage<?>> getStages$com_google_firebase_firebase_firestore() {
        return this.stages;
    }

    public final UserDataReader getUserDataReader$com_google_firebase_firebase_firestore() {
        return this.userDataReader;
    }

    public final boolean hasLimit$com_google_firebase_firebase_firestore() {
        Iterator<Stage<?>> it = getRewrittenStages$com_google_firebase_firebase_firestore().iterator();
        while (it.hasNext()) {
            if (nz1.m7903b(it.next().getName$com_google_firebase_firebase_firestore(), "limit")) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.stages.hashCode() + (this.serializer.databaseId().hashCode() * 31);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final RealtimePipeline limit(int i) {
        return append(new LimitStage(i, null, 2, 0 == true ? 1 : 0));
    }

    public final boolean matches$com_google_firebase_firebase_firestore(Document document) {
        document.getClass();
        return !evaluate$com_google_firebase_firebase_firestore(jd1.m6413S((MutableDocument) document)).isEmpty();
    }

    public final boolean matchesAllDocuments$com_google_firebase_firebase_firestore() {
        com.google.firebase.firestore.model.FieldPath fieldPath$com_google_firebase_firebase_firestore;
        for (Stage<?> stage : getRewrittenStages$com_google_firebase_firebase_firestore()) {
            if (nz1.m7903b(stage.getName$com_google_firebase_firebase_firestore(), "limit")) {
                return false;
            }
            if (stage instanceof WhereStage) {
                Expression condition$com_google_firebase_firebase_firestore = ((WhereStage) stage).getCondition$com_google_firebase_firebase_firestore();
                BooleanFunctionExpression booleanFunctionExpression = condition$com_google_firebase_firebase_firestore instanceof BooleanFunctionExpression ? (BooleanFunctionExpression) condition$com_google_firebase_firebase_firestore : null;
                Expression expr = booleanFunctionExpression != null ? booleanFunctionExpression.getExpr() : null;
                FunctionExpression functionExpression = expr instanceof FunctionExpression ? (FunctionExpression) expr : null;
                if (nz1.m7903b(functionExpression != null ? functionExpression.getName$com_google_firebase_firebase_firestore() : null, "exists") && functionExpression.getParams$com_google_firebase_firebase_firestore().length == 1) {
                    Expression expression = functionExpression.getParams$com_google_firebase_firebase_firestore()[0];
                    Field field = expression instanceof Field ? (Field) expression : null;
                    if (field == null || (fieldPath$com_google_firebase_firebase_firestore = field.getFieldPath$com_google_firebase_firebase_firestore()) == null || !fieldPath$com_google_firebase_firebase_firestore.isKeyField()) {
                    }
                }
                return false;
            }
        }
        return true;
    }

    public final x21 snapshots(ListenOptions listenOptions) {
        listenOptions.getClass();
        return new C1455fv(new C06361(listenOptions, null), jr0.f8629a, -2, EnumC2805ss.f15665a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final RealtimePipeline sort(Ordering ordering, Ordering... orderingArr) {
        ordering.getClass();
        orderingArr.getClass();
        gr3 gr3Var = new gr3(2);
        gr3Var.m4287m(ordering);
        gr3Var.m4288p(orderingArr);
        ArrayList arrayList = (ArrayList) gr3Var.f6099b;
        return append(new SortStage((Ordering[]) arrayList.toArray(new Ordering[arrayList.size()]), null, 2, 0 == true ? 1 : 0));
    }

    public String toString() {
        return canonicalId$com_google_firebase_firebase_firestore();
    }

    public final StructuredPipeline toStructurePipelineProto$com_google_firebase_firebase_firestore() {
        StructuredPipeline.Builder builderNewBuilder = StructuredPipeline.newBuilder();
        com.google.firestore.v1.Pipeline.Builder builderNewBuilder2 = com.google.firestore.p005v1.Pipeline.newBuilder();
        List<Stage<?>> rewrittenStages$com_google_firebase_firebase_firestore = getRewrittenStages$com_google_firebase_firebase_firestore();
        ArrayList arrayList = new ArrayList(j10.m6215t0(rewrittenStages$com_google_firebase_firebase_firestore, 10));
        Iterator<T> it = rewrittenStages$com_google_firebase_firebase_firestore.iterator();
        while (it.hasNext()) {
            arrayList.add(((Stage) it.next()).toProtoStage$com_google_firebase_firebase_firestore(this.userDataReader));
        }
        builderNewBuilder.setPipeline(builderNewBuilder2.addAllStages(arrayList).build());
        StructuredPipeline structuredPipelineBuild = builderNewBuilder.build();
        structuredPipelineBuild.getClass();
        return structuredPipelineBuild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final RealtimePipeline where(BooleanExpression booleanExpression) {
        booleanExpression.getClass();
        return append(new WhereStage(booleanExpression, null, 2, 0 == true ? 1 : 0));
    }

    public final RealtimePipeline withListenOptions$com_google_firebase_firebase_firestore(EventManager.ListenOptions listenOptions) {
        listenOptions.getClass();
        return new RealtimePipeline(this.firestore, this.serializer, this.userDataReader, this.stages, listenOptions);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Snapshot {
        private final FirebaseFirestore firestore;
        private final ListenOptions options;
        private final ViewSnapshot viewSnapshot;

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class SnapshotMetadata {
            private final boolean hasPendingWrites;
            private final boolean isConsistentBetweenListeners;

            public SnapshotMetadata(boolean z, boolean z2) {
                this.hasPendingWrites = z;
                this.isConsistentBetweenListeners = z2;
            }

            public static /* synthetic */ SnapshotMetadata copy$default(SnapshotMetadata snapshotMetadata, boolean z, boolean z2, int i, Object obj) {
                if ((i & 1) != 0) {
                    z = snapshotMetadata.hasPendingWrites;
                }
                if ((i & 2) != 0) {
                    z2 = snapshotMetadata.isConsistentBetweenListeners;
                }
                return snapshotMetadata.copy(z, z2);
            }

            public final boolean component1() {
                return this.hasPendingWrites;
            }

            public final boolean component2() {
                return this.isConsistentBetweenListeners;
            }

            public final SnapshotMetadata copy(boolean z, boolean z2) {
                return new SnapshotMetadata(z, z2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof SnapshotMetadata)) {
                    return false;
                }
                SnapshotMetadata snapshotMetadata = (SnapshotMetadata) obj;
                return this.hasPendingWrites == snapshotMetadata.hasPendingWrites && this.isConsistentBetweenListeners == snapshotMetadata.isConsistentBetweenListeners;
            }

            public final boolean getHasPendingWrites() {
                return this.hasPendingWrites;
            }

            public int hashCode() {
                return Boolean.hashCode(this.isConsistentBetweenListeners) + (Boolean.hashCode(this.hasPendingWrites) * 31);
            }

            public final boolean isConsistentBetweenListeners() {
                return this.isConsistentBetweenListeners;
            }

            public String toString() {
                StringBuilder sb = new StringBuilder("SnapshotMetadata(hasPendingWrites=");
                sb.append(this.hasPendingWrites);
                sb.append(", isConsistentBetweenListeners=");
                return n32.m7637m(sb, this.isConsistentBetweenListeners, ')');
            }
        }

        public Snapshot(ViewSnapshot viewSnapshot, FirebaseFirestore firebaseFirestore, ListenOptions listenOptions) {
            viewSnapshot.getClass();
            firebaseFirestore.getClass();
            listenOptions.getClass();
            this.viewSnapshot = viewSnapshot;
            this.firestore = firebaseFirestore;
            this.options = listenOptions;
        }

        public static /* synthetic */ List getChanges$default(Snapshot snapshot, MetadataChanges metadataChanges, int i, Object obj) {
            if ((i & 1) != 0) {
                metadataChanges = null;
            }
            return snapshot.getChanges(metadataChanges);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final ResultChange getChanges$lambda$1(Snapshot snapshot, Document document, DocumentChange.Type type, int i, int i2) {
            document.getClass();
            type.getClass();
            return new ResultChange(snapshot.firestore, document, snapshot.options.m2304xb651e9d8(), type, i, i2);
        }

        public final List<ResultChange> getChanges(MetadataChanges metadataChanges) {
            if (metadataChanges == null) {
                metadataChanges = MetadataChanges.EXCLUDE;
            }
            return RealtimePipelineKt.changesFromSnapshot(metadataChanges, this.viewSnapshot, new oj3(this, 1));
        }

        public final SnapshotMetadata getMetadata() {
            return new SnapshotMetadata(this.viewSnapshot.hasPendingWrites(), !this.viewSnapshot.isFromCache());
        }

        public final List<PipelineResult> getResults() {
            DocumentSet documents = this.viewSnapshot.getDocuments();
            documents.getClass();
            ArrayList arrayList = new ArrayList(j10.m6215t0(documents, 10));
            for (Document document : documents) {
                document.getClass();
                arrayList.add(new PipelineResult(document, this.options.m2304xb651e9d8(), this.firestore));
            }
            return arrayList;
        }

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class ResultChange {
            public static final Companion Companion = new Companion(null);
            private final Integer newIndex;
            private final Integer oldIndex;
            private final PipelineResult result;
            private final ChangeType type;

            /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
            public enum ChangeType {
                ADDED,
                MODIFIED,
                REMOVED;

                private static final /* synthetic */ gs0 $ENTRIES = AbstractC2606oe.m8104t(values());

                public static gs0 getEntries() {
                    return $ENTRIES;
                }
            }

            /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
            public ResultChange(FirebaseFirestore firebaseFirestore, Document document, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior, DocumentChange.Type type, int i, int i2) {
                this(new PipelineResult(document, serverTimestampBehavior, firebaseFirestore), Companion.getChangeType(type), Integer.valueOf(i), Integer.valueOf(i2));
                firebaseFirestore.getClass();
                document.getClass();
                serverTimestampBehavior.getClass();
                type.getClass();
            }

            public static /* synthetic */ ResultChange copy$default(ResultChange resultChange, PipelineResult pipelineResult, ChangeType changeType, Integer num, Integer num2, int i, Object obj) {
                if ((i & 1) != 0) {
                    pipelineResult = resultChange.result;
                }
                if ((i & 2) != 0) {
                    changeType = resultChange.type;
                }
                if ((i & 4) != 0) {
                    num = resultChange.oldIndex;
                }
                if ((i & 8) != 0) {
                    num2 = resultChange.newIndex;
                }
                return resultChange.copy(pipelineResult, changeType, num, num2);
            }

            public final PipelineResult component1() {
                return this.result;
            }

            public final ChangeType component2() {
                return this.type;
            }

            public final Integer component3() {
                return this.oldIndex;
            }

            public final Integer component4() {
                return this.newIndex;
            }

            public final ResultChange copy(PipelineResult pipelineResult, ChangeType changeType, Integer num, Integer num2) {
                pipelineResult.getClass();
                changeType.getClass();
                return new ResultChange(pipelineResult, changeType, num, num2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof ResultChange)) {
                    return false;
                }
                ResultChange resultChange = (ResultChange) obj;
                return nz1.m7903b(this.result, resultChange.result) && this.type == resultChange.type && nz1.m7903b(this.oldIndex, resultChange.oldIndex) && nz1.m7903b(this.newIndex, resultChange.newIndex);
            }

            public final Integer getNewIndex() {
                return this.newIndex;
            }

            public final Integer getOldIndex() {
                return this.oldIndex;
            }

            public final PipelineResult getResult() {
                return this.result;
            }

            public final ChangeType getType() {
                return this.type;
            }

            public int hashCode() {
                int iHashCode = (this.type.hashCode() + (this.result.hashCode() * 31)) * 31;
                Integer num = this.oldIndex;
                int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
                Integer num2 = this.newIndex;
                return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
            }

            public String toString() {
                return "ResultChange(result=" + this.result + ", type=" + this.type + ", oldIndex=" + this.oldIndex + ", newIndex=" + this.newIndex + ')';
            }

            /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
            public static final class Companion {

                /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
                public /* synthetic */ class WhenMappings {
                    public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                    static {
                        int[] iArr = new int[DocumentChange.Type.values().length];
                        try {
                            iArr[DocumentChange.Type.ADDED.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[DocumentChange.Type.MODIFIED.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[DocumentChange.Type.REMOVED.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        $EnumSwitchMapping$0 = iArr;
                    }
                }

                public /* synthetic */ Companion(si0 si0Var) {
                    this();
                }

                /* JADX INFO: Access modifiers changed from: private */
                public final ChangeType getChangeType(DocumentChange.Type type) {
                    int i = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
                    if (i == 1) {
                        return ChangeType.ADDED;
                    }
                    if (i == 2) {
                        return ChangeType.MODIFIED;
                    }
                    if (i == 3) {
                        return ChangeType.REMOVED;
                    }
                    C0522cg.m1945e();
                    return null;
                }

                private Companion() {
                }
            }

            public ResultChange(PipelineResult pipelineResult, ChangeType changeType, Integer num, Integer num2) {
                pipelineResult.getClass();
                changeType.getClass();
                this.result = pipelineResult;
                this.type = changeType;
                this.oldIndex = num;
                this.newIndex = num2;
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class ListenOptions {
        public static final Companion Companion = new Companion(null);
        public static final ListenOptions DEFAULT = new ListenOptions(ListenSource.DEFAULT, DocumentSnapshot.ServerTimestampBehavior.NONE, MetadataChanges.EXCLUDE, InternalOptions.EMPTY);
        private final MetadataChanges metadataChanges;
        private final DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior;
        private final ListenSource source;

        public ListenOptions() {
            this(ListenSource.DEFAULT, DocumentSnapshot.ServerTimestampBehavior.NONE, MetadataChanges.EXCLUDE, InternalOptions.EMPTY);
        }

        public final MetadataChanges getMetadataChanges$com_google_firebase_firebase_firestore() {
            return this.metadataChanges;
        }

        /* JADX INFO: renamed from: getServerTimestampBehavior$com_google_firebase_firebase_firestore */
        public final DocumentSnapshot.ServerTimestampBehavior m2304xb651e9d8() {
            return this.serverTimestampBehavior;
        }

        public final ListenSource getSource$com_google_firebase_firebase_firestore() {
            return this.source;
        }

        public final EventManager.ListenOptions toListenOptions$com_google_firebase_firebase_firestore() {
            EventManager.ListenOptions listenOptions = new EventManager.ListenOptions();
            listenOptions.source = this.source;
            MetadataChanges metadataChanges = this.metadataChanges;
            MetadataChanges metadataChanges2 = MetadataChanges.INCLUDE;
            listenOptions.includeQueryMetadataChanges = metadataChanges == metadataChanges2;
            listenOptions.includeDocumentMetadataChanges = metadataChanges == metadataChanges2;
            listenOptions.waitForSyncWhenOnline = false;
            listenOptions.serverTimestampBehavior = this.serverTimestampBehavior;
            return listenOptions;
        }

        public final ListenOptions withMetadataChanges(MetadataChanges metadataChanges) {
            metadataChanges.getClass();
            return new ListenOptions(this.source, this.serverTimestampBehavior, metadataChanges, InternalOptions.EMPTY);
        }

        public final ListenOptions withServerTimestampBehavior(DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior) {
            serverTimestampBehavior.getClass();
            return new ListenOptions(this.source, serverTimestampBehavior, this.metadataChanges, InternalOptions.EMPTY);
        }

        public final ListenOptions withSource(ListenSource listenSource) {
            listenSource.getClass();
            return new ListenOptions(listenSource, this.serverTimestampBehavior, this.metadataChanges, InternalOptions.EMPTY);
        }

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class Companion {
            public /* synthetic */ Companion(si0 si0Var) {
                this();
            }

            private Companion() {
            }
        }

        private ListenOptions(ListenSource listenSource, DocumentSnapshot.ServerTimestampBehavior serverTimestampBehavior, MetadataChanges metadataChanges, InternalOptions internalOptions) {
            this.source = listenSource;
            this.serverTimestampBehavior = serverTimestampBehavior;
            this.metadataChanges = metadataChanges;
        }
    }

    public final x21 snapshots() {
        return snapshots(ListenOptions.DEFAULT);
    }

    public /* synthetic */ RealtimePipeline(FirebaseFirestore firebaseFirestore, RemoteSerializer remoteSerializer, UserDataReader userDataReader, List list, EventManager.ListenOptions listenOptions, int i, si0 si0Var) {
        this(firebaseFirestore, remoteSerializer, userDataReader, list, (i & 16) != 0 ? null : listenOptions);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public RealtimePipeline(FirebaseFirestore firebaseFirestore, RemoteSerializer remoteSerializer, UserDataReader userDataReader, Stage<?> stage) {
        this(firebaseFirestore, remoteSerializer, userDataReader, jd1.m6413S(stage), null, 16, null);
        firebaseFirestore.getClass();
        remoteSerializer.getClass();
        userDataReader.getClass();
        stage.getClass();
    }

    public final ListenerRegistration addSnapshotListener(ListenOptions listenOptions, EventListener<Snapshot> eventListener) {
        listenOptions.getClass();
        eventListener.getClass();
        Executor executor = Executors.DEFAULT_CALLBACK_EXECUTOR;
        executor.getClass();
        return addSnapshotListener(executor, listenOptions, eventListener);
    }

    public final ListenerRegistration addSnapshotListener(Executor executor, EventListener<Snapshot> eventListener) {
        executor.getClass();
        eventListener.getClass();
        return addSnapshotListener(executor, ListenOptions.DEFAULT, eventListener);
    }

    public final ListenerRegistration addSnapshotListener(EventListener<Snapshot> eventListener) {
        eventListener.getClass();
        return addSnapshotListener(ListenOptions.DEFAULT, eventListener);
    }
}
