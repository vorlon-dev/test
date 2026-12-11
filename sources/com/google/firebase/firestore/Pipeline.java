package com.google.firebase.firestore;

import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.core.FirestoreClient;
import com.google.firebase.firestore.model.DatabaseId;
import com.google.firebase.firestore.model.DocumentKey;
import com.google.firebase.firestore.pipeline.AbstractOptions;
import com.google.firebase.firestore.pipeline.AddFieldsStage;
import com.google.firebase.firestore.pipeline.AggregateOptions;
import com.google.firebase.firestore.pipeline.AggregateStage;
import com.google.firebase.firestore.pipeline.AliasedAggregate;
import com.google.firebase.firestore.pipeline.AliasedExpression;
import com.google.firebase.firestore.pipeline.BooleanExpression;
import com.google.firebase.firestore.pipeline.DefineStage;
import com.google.firebase.firestore.pipeline.DistinctStage;
import com.google.firebase.firestore.pipeline.Expression;
import com.google.firebase.firestore.pipeline.Field;
import com.google.firebase.firestore.pipeline.FindNearestOptions;
import com.google.firebase.firestore.pipeline.FindNearestStage;
import com.google.firebase.firestore.pipeline.FunctionExpression;
import com.google.firebase.firestore.pipeline.InternalOptions;
import com.google.firebase.firestore.pipeline.LimitStage;
import com.google.firebase.firestore.pipeline.OffsetStage;
import com.google.firebase.firestore.pipeline.Ordering;
import com.google.firebase.firestore.pipeline.RawStage;
import com.google.firebase.firestore.pipeline.RemoveFieldsStage;
import com.google.firebase.firestore.pipeline.ReplaceStage;
import com.google.firebase.firestore.pipeline.SampleStage;
import com.google.firebase.firestore.pipeline.SearchStage;
import com.google.firebase.firestore.pipeline.SelectStage;
import com.google.firebase.firestore.pipeline.Selectable;
import com.google.firebase.firestore.pipeline.SortStage;
import com.google.firebase.firestore.pipeline.Stage;
import com.google.firebase.firestore.pipeline.UnionStage;
import com.google.firebase.firestore.pipeline.UnnestOptions;
import com.google.firebase.firestore.pipeline.UnnestStage;
import com.google.firebase.firestore.pipeline.WhereStage;
import com.google.firebase.firestore.pipeline.evaluation.UtilsKt;
import com.google.firebase.firestore.util.Logger;
import com.google.firestore.p005v1.ExecutePipelineRequest;
import com.google.firestore.p005v1.StructuredPipeline;
import com.google.firestore.p005v1.Value;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import p000.C0522cg;
import p000.gf4;
import p000.gr3;
import p000.h10;
import p000.h42;
import p000.j10;
import p000.jd1;
import p000.nz1;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class Pipeline {
    private final FirebaseFirestore firestore;
    private final List<Stage<?>> stages;
    private final UserDataReader userDataReader;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public final class ObserverSnapshotTask implements PipelineResultObserver {
        private final UserDataWriter userDataWriter;
        private final TaskCompletionSource<Snapshot> taskCompletionSource = new TaskCompletionSource<>();
        private final List<PipelineResult> results = new ArrayList();

        public ObserverSnapshotTask() {
            this.userDataWriter = new UserDataWriter(Pipeline.this.firestore, DocumentSnapshot.ServerTimestampBehavior.DEFAULT);
        }

        public final Task<Snapshot> getTask() {
            Task<Snapshot> task = this.taskCompletionSource.getTask();
            task.getClass();
            return task;
        }

        @Override // com.google.firebase.firestore.PipelineResultObserver
        public void onComplete(gf4 gf4Var) {
            gf4Var.getClass();
            this.taskCompletionSource.setResult(new Snapshot(gf4Var, this.results));
        }

        @Override // com.google.firebase.firestore.PipelineResultObserver
        public void onDocument(DocumentKey documentKey, Map<String, Value> map, gf4 gf4Var, gf4 gf4Var2) {
            map.getClass();
            this.results.add(new PipelineResult(this.userDataWriter, documentKey == null ? null : new DocumentReference(documentKey, Pipeline.this.firestore), map, gf4Var, gf4Var2));
        }

        @Override // com.google.firebase.firestore.PipelineResultObserver
        public void onError(FirebaseFirestoreException firebaseFirestoreException) {
            firebaseFirestoreException.getClass();
            this.taskCompletionSource.setException(firebaseFirestoreException);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Snapshot implements Iterable<PipelineResult>, h42 {
        private final gf4 executionTime;
        private final List<PipelineResult> results;

        public Snapshot(gf4 gf4Var, List<PipelineResult> list) {
            gf4Var.getClass();
            list.getClass();
            this.executionTime = gf4Var;
            this.results = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!Snapshot.class.equals(obj != null ? obj.getClass() : null)) {
                return false;
            }
            obj.getClass();
            return nz1.m7903b(this.results, ((Snapshot) obj).results);
        }

        public final gf4 getExecutionTime() {
            return this.executionTime;
        }

        public final List<PipelineResult> getResults() {
            return this.results;
        }

        public int hashCode() {
            return this.results.hashCode();
        }

        @Override // java.lang.Iterable
        public Iterator<PipelineResult> iterator() {
            return this.results.iterator();
        }

        public String toString() {
            return "Snapshot{executionTime=" + this.executionTime + ", results=" + this.results + '}';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Pipeline(FirebaseFirestore firebaseFirestore, UserDataReader userDataReader, List<? extends Stage<?>> list) {
        list.getClass();
        this.firestore = firebaseFirestore;
        this.userDataReader = userDataReader;
        this.stages = list;
    }

    private final Pipeline append(Stage<?> stage) {
        return new Pipeline(this.firestore, this.userDataReader, h10.m4373O0(this.stages, stage));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit execute$lambda$2(ExecutePipelineRequest executePipelineRequest, ObserverSnapshotTask observerSnapshotTask, FirestoreClient firestoreClient) {
        firestoreClient.getClass();
        firestoreClient.executePipeline(executePipelineRequest, observerSnapshotTask);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline addFields(Selectable selectable, Selectable... selectableArr) {
        selectable.getClass();
        selectableArr.getClass();
        gr3 gr3Var = new gr3(2);
        gr3Var.m4287m(selectable);
        gr3Var.m4288p(selectableArr);
        ArrayList arrayList = (ArrayList) gr3Var.f6099b;
        return append(new AddFieldsStage((Selectable[]) arrayList.toArray(new Selectable[arrayList.size()]), null, 2, 0 == true ? 1 : 0));
    }

    public final Pipeline aggregate(AliasedAggregate aliasedAggregate, AliasedAggregate... aliasedAggregateArr) {
        aliasedAggregate.getClass();
        aliasedAggregateArr.getClass();
        return append(AggregateStage.Companion.withAccumulators(aliasedAggregate, (AliasedAggregate[]) Arrays.copyOf(aliasedAggregateArr, aliasedAggregateArr.length)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline define(AliasedExpression aliasedExpression, AliasedExpression... aliasedExpressionArr) {
        aliasedExpression.getClass();
        aliasedExpressionArr.getClass();
        gr3 gr3Var = new gr3(2);
        gr3Var.m4287m(aliasedExpression);
        gr3Var.m4288p(aliasedExpressionArr);
        ArrayList arrayList = (ArrayList) gr3Var.f6099b;
        return append(new DefineStage((AliasedExpression[]) arrayList.toArray(new AliasedExpression[arrayList.size()]), null, 2, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline distinct(String str, Object... objArr) {
        str.getClass();
        objArr.getClass();
        int i = 2;
        gr3 gr3Var = new gr3(2);
        ArrayList arrayList = (ArrayList) gr3Var.f6099b;
        gr3Var.m4287m(Expression.Companion.field(str));
        Selectable.Companion companion = Selectable.Companion;
        ArrayList arrayList2 = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList2.add(companion.toSelectable(obj));
        }
        gr3Var.m4288p(arrayList2.toArray(new Selectable[0]));
        return append(new DistinctStage((Selectable[]) arrayList.toArray(new Selectable[arrayList.size()]), null, i, 0 == true ? 1 : 0));
    }

    public final DocumentReference documentReference$com_google_firebase_firebase_firestore(DocumentKey documentKey) {
        documentKey.getClass();
        return new DocumentReference(documentKey, this.firestore);
    }

    public final Task<Snapshot> execute(ExecuteOptions executeOptions) {
        executeOptions.getClass();
        return execute$com_google_firebase_firebase_firestore(executeOptions.getOptions$com_google_firebase_firebase_firestore());
    }

    public final Task<Snapshot> execute$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        final ExecutePipelineRequest executePipelineRequest$com_google_firebase_firebase_firestore = toExecutePipelineRequest$com_google_firebase_firebase_firestore(internalOptions);
        final ObserverSnapshotTask observerSnapshotTask = new ObserverSnapshotTask();
        Logger.debug("Pipeline", "Executing pipeline: " + executePipelineRequest$com_google_firebase_firebase_firestore, new Object[0]);
        FirebaseFirestore firebaseFirestore = this.firestore;
        if (firebaseFirestore != null) {
        }
        return observerSnapshotTask.getTask();
    }

    public final Pipeline findNearest(String str, double[] dArr, FindNearestStage.DistanceMeasure distanceMeasure) {
        str.getClass();
        dArr.getClass();
        distanceMeasure.getClass();
        return append(FindNearestStage.Companion.of$com_google_firebase_firebase_firestore$default(FindNearestStage.Companion, str, dArr, distanceMeasure, (FindNearestOptions) null, 8, (Object) null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline limit(int i) {
        return append(new LimitStage(i, null, 2, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline offset(int i) {
        return append(new OffsetStage(i, null, 2, 0 == true ? 1 : 0));
    }

    public final Pipeline rawStage(RawStage rawStage) {
        rawStage.getClass();
        return append(rawStage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline removeFields(String str, String... strArr) {
        str.getClass();
        strArr.getClass();
        int i = 2;
        gr3 gr3Var = new gr3(2);
        ArrayList arrayList = (ArrayList) gr3Var.f6099b;
        Expression.Companion companion = Expression.Companion;
        gr3Var.m4287m(companion.field(str));
        ArrayList arrayList2 = new ArrayList(strArr.length);
        for (String str2 : strArr) {
            arrayList2.add(companion.field(str2));
        }
        gr3Var.m4288p(arrayList2.toArray(new Field[0]));
        return append(new RemoveFieldsStage((Field[]) arrayList.toArray(new Field[arrayList.size()]), null, i, 0 == true ? 1 : 0));
    }

    public final Pipeline replaceWith(Expression expression) {
        expression.getClass();
        return append(new ReplaceStage(expression, ReplaceStage.Mode.Companion.getFULL_REPLACE(), null, 4, null));
    }

    public final Pipeline sample(int i) {
        return append(SampleStage.Companion.withDocLimit(i));
    }

    public final Pipeline search(SearchStage searchStage) {
        searchStage.getClass();
        return append(searchStage);
    }

    public final Pipeline select(Selectable selectable, Object... objArr) {
        selectable.getClass();
        objArr.getClass();
        return append(SelectStage.Companion.m2463of(selectable, Arrays.copyOf(objArr, objArr.length)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline sort(Ordering ordering, Ordering... orderingArr) {
        ordering.getClass();
        orderingArr.getClass();
        gr3 gr3Var = new gr3(2);
        gr3Var.m4287m(ordering);
        gr3Var.m4288p(orderingArr);
        ArrayList arrayList = (ArrayList) gr3Var.f6099b;
        return append(new SortStage((Ordering[]) arrayList.toArray(new Ordering[arrayList.size()]), null, 2, 0 == true ? 1 : 0));
    }

    public final Expression toArrayExpression() {
        return new FunctionExpression("array", UtilsKt.getNotImplemented(), Expression.Companion.toExprOrConstant$com_google_firebase_firebase_firestore(this));
    }

    public final ExecutePipelineRequest toExecutePipelineRequest$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
        FirebaseFirestore firebaseFirestore = this.firestore;
        if (firebaseFirestore == null) {
            C0522cg.m1953m("This pipeline was created without a database (e.g., as a subcollection pipeline) and cannot be executed directly. It can only be used as part of another pipeline.");
            return null;
        }
        DatabaseId databaseId = firebaseFirestore.getDatabaseId();
        databaseId.getClass();
        ExecutePipelineRequest.Builder builderNewBuilder = ExecutePipelineRequest.newBuilder();
        builderNewBuilder.setDatabase("projects/" + databaseId.getProjectId() + "/databases/" + databaseId.getDatabaseId());
        UserDataReader userDataReader = this.firestore.getUserDataReader();
        userDataReader.getClass();
        builderNewBuilder.setStructuredPipeline(toStructuredPipelineProto$com_google_firebase_firebase_firestore(internalOptions, userDataReader));
        ExecutePipelineRequest executePipelineRequestBuild = builderNewBuilder.build();
        executePipelineRequestBuild.getClass();
        return executePipelineRequestBuild;
    }

    public final com.google.firestore.p005v1.Pipeline toPipelineProto$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        userDataReader.getClass();
        com.google.firestore.v1.Pipeline.Builder builderNewBuilder = com.google.firestore.p005v1.Pipeline.newBuilder();
        List<Stage<?>> list = this.stages;
        ArrayList arrayList = new ArrayList(j10.m6215t0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Stage) it.next()).toProtoStage$com_google_firebase_firebase_firestore(userDataReader));
        }
        com.google.firestore.p005v1.Pipeline pipelineBuild = builderNewBuilder.addAllStages(arrayList).build();
        pipelineBuild.getClass();
        return pipelineBuild;
    }

    public final Expression toScalarExpression() {
        return new FunctionExpression("scalar", UtilsKt.getNotImplemented(), Expression.Companion.toExprOrConstant$com_google_firebase_firebase_firestore(this));
    }

    public final StructuredPipeline toStructuredPipelineProto$com_google_firebase_firebase_firestore(InternalOptions internalOptions, UserDataReader userDataReader) {
        userDataReader.getClass();
        StructuredPipeline.Builder builderNewBuilder = StructuredPipeline.newBuilder();
        builderNewBuilder.setPipeline(toPipelineProto$com_google_firebase_firebase_firestore(userDataReader));
        if (internalOptions != null) {
            internalOptions.forEach$com_google_firebase_firebase_firestore(new Pipeline$toStructuredPipelineProto$1(builderNewBuilder));
        }
        StructuredPipeline structuredPipelineBuild = builderNewBuilder.build();
        structuredPipelineBuild.getClass();
        return structuredPipelineBuild;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline union(Pipeline pipeline) {
        pipeline.getClass();
        return append(new UnionStage(pipeline, null, 2, 0 == true ? 1 : 0));
    }

    public final Pipeline unnest(String str, String str2) {
        str.getClass();
        str2.getClass();
        return unnest(Expression.Companion.field(str).alias(str2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline where(BooleanExpression booleanExpression) {
        booleanExpression.getClass();
        return append(new WhereStage(booleanExpression, null, 2, 0 == true ? 1 : 0));
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class ExecuteOptions extends AbstractOptions<ExecuteOptions> {
        public ExecuteOptions() {
            this(InternalOptions.EMPTY);
        }

        @Override // com.google.firebase.firestore.pipeline.AbstractOptions
        public ExecuteOptions self$com_google_firebase_firebase_firestore(InternalOptions internalOptions) {
            internalOptions.getClass();
            return new ExecuteOptions(internalOptions);
        }

        public final ExecuteOptions withIndexMode(IndexMode indexMode) {
            indexMode.getClass();
            return with("index_mode", indexMode.getValue$com_google_firebase_firebase_firestore());
        }

        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        public static final class IndexMode {
            public static final Companion Companion = new Companion(null);
            public static final IndexMode RECOMMENDED = new IndexMode("recommended");
            private final String value;

            private IndexMode(String str) {
                this.value = str;
            }

            public final String getValue$com_google_firebase_firebase_firestore() {
                return this.value;
            }

            /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
            public static final class Companion {
                public /* synthetic */ Companion(si0 si0Var) {
                    this();
                }

                private Companion() {
                }
            }
        }

        private ExecuteOptions(InternalOptions internalOptions) {
            super(internalOptions);
        }
    }

    public final Pipeline sample(SampleStage sampleStage) {
        sampleStage.getClass();
        return append(sampleStage);
    }

    public final Task<Snapshot> execute() {
        return execute$com_google_firebase_firebase_firestore(null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Pipeline(FirebaseFirestore firebaseFirestore, UserDataReader userDataReader, Stage<?> stage) {
        this(firebaseFirestore, userDataReader, (List<? extends Stage<?>>) jd1.m6413S(stage));
        stage.getClass();
    }

    public final Pipeline unnest(Selectable selectable) {
        selectable.getClass();
        return unnest(selectable, new UnnestOptions());
    }

    public final Pipeline select(String str, Object... objArr) {
        str.getClass();
        objArr.getClass();
        return append(SelectStage.Companion.m2464of(str, Arrays.copyOf(objArr, objArr.length)));
    }

    public final Pipeline unnest(Selectable selectable, UnnestOptions unnestOptions) {
        selectable.getClass();
        unnestOptions.getClass();
        return append(new UnnestStage(selectable, unnestOptions.getOptions$com_google_firebase_firebase_firestore()));
    }

    public final Pipeline replaceWith(String str) {
        str.getClass();
        return replaceWith(Expression.Companion.field(str));
    }

    public final Pipeline unnest(UnnestStage unnestStage) {
        unnestStage.getClass();
        return append(unnestStage);
    }

    public final Pipeline aggregate(AggregateStage aggregateStage) {
        aggregateStage.getClass();
        return aggregate(aggregateStage, new AggregateOptions());
    }

    public final Pipeline aggregate(AggregateStage aggregateStage, AggregateOptions aggregateOptions) {
        aggregateStage.getClass();
        aggregateOptions.getClass();
        return append(aggregateStage.withOptions$com_google_firebase_firebase_firestore(aggregateOptions));
    }

    public final Pipeline findNearest(Field field, double[] dArr, FindNearestStage.DistanceMeasure distanceMeasure) {
        field.getClass();
        dArr.getClass();
        distanceMeasure.getClass();
        return append(FindNearestStage.Companion.of$com_google_firebase_firebase_firestore$default(FindNearestStage.Companion, field, dArr, distanceMeasure, (FindNearestOptions) null, 8, (Object) null));
    }

    public final Pipeline findNearest(String str, Expression expression, FindNearestStage.DistanceMeasure distanceMeasure, FindNearestOptions findNearestOptions) {
        str.getClass();
        expression.getClass();
        distanceMeasure.getClass();
        findNearestOptions.getClass();
        return append(FindNearestStage.Companion.of$com_google_firebase_firebase_firestore(str, expression, distanceMeasure, findNearestOptions));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline removeFields(Field field, Field... fieldArr) {
        field.getClass();
        fieldArr.getClass();
        gr3 gr3Var = new gr3(2);
        gr3Var.m4287m(field);
        gr3Var.m4288p(fieldArr);
        ArrayList arrayList = (ArrayList) gr3Var.f6099b;
        return append(new RemoveFieldsStage((Field[]) arrayList.toArray(new Field[arrayList.size()]), null, 2, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline distinct(Selectable selectable, Object... objArr) {
        selectable.getClass();
        objArr.getClass();
        int i = 2;
        gr3 gr3Var = new gr3(2);
        ArrayList arrayList = (ArrayList) gr3Var.f6099b;
        gr3Var.m4287m(selectable);
        Selectable.Companion companion = Selectable.Companion;
        ArrayList arrayList2 = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            arrayList2.add(companion.toSelectable(obj));
        }
        gr3Var.m4288p(arrayList2.toArray(new Selectable[0]));
        return append(new DistinctStage((Selectable[]) arrayList.toArray(new Selectable[arrayList.size()]), null, i, 0 == true ? 1 : 0));
    }
}
