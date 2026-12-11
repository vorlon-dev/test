package com.google.firestore.p005v1;

import com.google.common.util.concurrent.ListenableFuture;
import com.google.protobuf.Empty;
import com.google.protobuf.ExtensionRegistryLite;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.logging.Logger;
import p000.AbstractC2395k;
import p000.AbstractC2442l;
import p000.AbstractC2489lw;
import p000.AbstractC2634oz;
import p000.AbstractC2940w0;
import p000.C0447av;
import p000.C0522cg;
import p000.C2635p;
import p000.C2981wz;
import p000.C3120zz;
import p000.InterfaceC2398k2;
import p000.a73;
import p000.c00;
import p000.fl2;
import p000.ih3;
import p000.im4;
import p000.jc4;
import p000.jd1;
import p000.jh3;
import p000.lx4;
import p000.n32;
import p000.ox3;
import p000.px3;
import p000.rl2;
import p000.se3;
import p000.sl2;
import p000.ux3;
import p000.w64;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FirestoreGrpc {
    private static final int METHODID_BATCH_GET_DOCUMENTS = 4;
    private static final int METHODID_BEGIN_TRANSACTION = 5;
    private static final int METHODID_COMMIT = 6;
    private static final int METHODID_CREATE_DOCUMENT = 12;
    private static final int METHODID_DELETE_DOCUMENT = 3;
    private static final int METHODID_EXECUTE_PIPELINE = 9;
    private static final int METHODID_GET_DOCUMENT = 0;
    private static final int METHODID_LISTEN = 14;
    private static final int METHODID_LIST_COLLECTION_IDS = 11;
    private static final int METHODID_LIST_DOCUMENTS = 1;
    private static final int METHODID_ROLLBACK = 7;
    private static final int METHODID_RUN_AGGREGATION_QUERY = 10;
    private static final int METHODID_RUN_QUERY = 8;
    private static final int METHODID_UPDATE_DOCUMENT = 2;
    private static final int METHODID_WRITE = 13;
    public static final String SERVICE_NAME = "google.firestore.v1.Firestore";
    private static volatile sl2 getBatchGetDocumentsMethod;
    private static volatile sl2 getBeginTransactionMethod;
    private static volatile sl2 getCommitMethod;
    private static volatile sl2 getCreateDocumentMethod;
    private static volatile sl2 getDeleteDocumentMethod;
    private static volatile sl2 getExecutePipelineMethod;
    private static volatile sl2 getGetDocumentMethod;
    private static volatile sl2 getListCollectionIdsMethod;
    private static volatile sl2 getListDocumentsMethod;
    private static volatile sl2 getListenMethod;
    private static volatile sl2 getRollbackMethod;
    private static volatile sl2 getRunAggregationQueryMethod;
    private static volatile sl2 getRunQueryMethod;
    private static volatile sl2 getUpdateDocumentMethod;
    private static volatile sl2 getWriteMethod;
    private static volatile ux3 serviceDescriptor;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public interface AsyncService {
        default void batchGetDocuments(BatchGetDocumentsRequest batchGetDocumentsRequest, w64 w64Var) {
            im4.m4984c(FirestoreGrpc.getBatchGetDocumentsMethod(), w64Var);
        }

        default void beginTransaction(BeginTransactionRequest beginTransactionRequest, w64 w64Var) {
            im4.m4984c(FirestoreGrpc.getBeginTransactionMethod(), w64Var);
        }

        default void commit(CommitRequest commitRequest, w64 w64Var) {
            im4.m4984c(FirestoreGrpc.getCommitMethod(), w64Var);
        }

        default void createDocument(CreateDocumentRequest createDocumentRequest, w64 w64Var) {
            im4.m4984c(FirestoreGrpc.getCreateDocumentMethod(), w64Var);
        }

        default void deleteDocument(DeleteDocumentRequest deleteDocumentRequest, w64 w64Var) {
            im4.m4984c(FirestoreGrpc.getDeleteDocumentMethod(), w64Var);
        }

        default void executePipeline(ExecutePipelineRequest executePipelineRequest, w64 w64Var) {
            im4.m4984c(FirestoreGrpc.getExecutePipelineMethod(), w64Var);
        }

        default void getDocument(GetDocumentRequest getDocumentRequest, w64 w64Var) {
            im4.m4984c(FirestoreGrpc.getGetDocumentMethod(), w64Var);
        }

        default void listCollectionIds(ListCollectionIdsRequest listCollectionIdsRequest, w64 w64Var) {
            im4.m4984c(FirestoreGrpc.getListCollectionIdsMethod(), w64Var);
        }

        default void listDocuments(ListDocumentsRequest listDocumentsRequest, w64 w64Var) {
            im4.m4984c(FirestoreGrpc.getListDocumentsMethod(), w64Var);
        }

        default w64 listen(w64 w64Var) {
            im4.m4984c(FirestoreGrpc.getListenMethod(), w64Var);
            return new jc4(27);
        }

        default void rollback(RollbackRequest rollbackRequest, w64 w64Var) {
            im4.m4984c(FirestoreGrpc.getRollbackMethod(), w64Var);
        }

        default void runAggregationQuery(RunAggregationQueryRequest runAggregationQueryRequest, w64 w64Var) {
            im4.m4984c(FirestoreGrpc.getRunAggregationQueryMethod(), w64Var);
        }

        default void runQuery(RunQueryRequest runQueryRequest, w64 w64Var) {
            im4.m4984c(FirestoreGrpc.getRunQueryMethod(), w64Var);
        }

        default void updateDocument(UpdateDocumentRequest updateDocumentRequest, w64 w64Var) {
            im4.m4984c(FirestoreGrpc.getUpdateDocumentMethod(), w64Var);
        }

        default w64 write(w64 w64Var) {
            im4.m4984c(FirestoreGrpc.getWriteMethod(), w64Var);
            return new jc4(27);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class FirestoreBlockingStub extends AbstractC2442l {
        private FirestoreBlockingStub(AbstractC2489lw abstractC2489lw, C0447av c0447av) {
            super(abstractC2489lw, c0447av);
        }

        public Iterator<BatchGetDocumentsResponse> batchGetDocuments(BatchGetDocumentsRequest batchGetDocumentsRequest) {
            return c00.m1729c(getChannel(), FirestoreGrpc.getBatchGetDocumentsMethod(), getCallOptions(), batchGetDocumentsRequest);
        }

        public BeginTransactionResponse beginTransaction(BeginTransactionRequest beginTransactionRequest) {
            return (BeginTransactionResponse) c00.m1730d(getChannel(), FirestoreGrpc.getBeginTransactionMethod(), getCallOptions(), beginTransactionRequest);
        }

        @Override // p000.AbstractC2445l2
        public FirestoreBlockingStub build(AbstractC2489lw abstractC2489lw, C0447av c0447av) {
            return new FirestoreBlockingStub(abstractC2489lw, c0447av);
        }

        public CommitResponse commit(CommitRequest commitRequest) {
            return (CommitResponse) c00.m1730d(getChannel(), FirestoreGrpc.getCommitMethod(), getCallOptions(), commitRequest);
        }

        public Document createDocument(CreateDocumentRequest createDocumentRequest) {
            return (Document) c00.m1730d(getChannel(), FirestoreGrpc.getCreateDocumentMethod(), getCallOptions(), createDocumentRequest);
        }

        public Empty deleteDocument(DeleteDocumentRequest deleteDocumentRequest) {
            return (Empty) c00.m1730d(getChannel(), FirestoreGrpc.getDeleteDocumentMethod(), getCallOptions(), deleteDocumentRequest);
        }

        public Iterator<ExecutePipelineResponse> executePipeline(ExecutePipelineRequest executePipelineRequest) {
            return c00.m1729c(getChannel(), FirestoreGrpc.getExecutePipelineMethod(), getCallOptions(), executePipelineRequest);
        }

        public Document getDocument(GetDocumentRequest getDocumentRequest) {
            return (Document) c00.m1730d(getChannel(), FirestoreGrpc.getGetDocumentMethod(), getCallOptions(), getDocumentRequest);
        }

        public ListCollectionIdsResponse listCollectionIds(ListCollectionIdsRequest listCollectionIdsRequest) {
            return (ListCollectionIdsResponse) c00.m1730d(getChannel(), FirestoreGrpc.getListCollectionIdsMethod(), getCallOptions(), listCollectionIdsRequest);
        }

        public ListDocumentsResponse listDocuments(ListDocumentsRequest listDocumentsRequest) {
            return (ListDocumentsResponse) c00.m1730d(getChannel(), FirestoreGrpc.getListDocumentsMethod(), getCallOptions(), listDocumentsRequest);
        }

        public Empty rollback(RollbackRequest rollbackRequest) {
            return (Empty) c00.m1730d(getChannel(), FirestoreGrpc.getRollbackMethod(), getCallOptions(), rollbackRequest);
        }

        public Iterator<RunAggregationQueryResponse> runAggregationQuery(RunAggregationQueryRequest runAggregationQueryRequest) {
            return c00.m1729c(getChannel(), FirestoreGrpc.getRunAggregationQueryMethod(), getCallOptions(), runAggregationQueryRequest);
        }

        public Iterator<RunQueryResponse> runQuery(RunQueryRequest runQueryRequest) {
            return c00.m1729c(getChannel(), FirestoreGrpc.getRunQueryMethod(), getCallOptions(), runQueryRequest);
        }

        public Document updateDocument(UpdateDocumentRequest updateDocumentRequest) {
            return (Document) c00.m1730d(getChannel(), FirestoreGrpc.getUpdateDocumentMethod(), getCallOptions(), updateDocumentRequest);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class FirestoreFutureStub extends AbstractC2940w0 {
        private FirestoreFutureStub(AbstractC2489lw abstractC2489lw, C0447av c0447av) {
            super(abstractC2489lw, c0447av);
        }

        public ListenableFuture beginTransaction(BeginTransactionRequest beginTransactionRequest) {
            return c00.m1732f(getChannel().mo1454g(FirestoreGrpc.getBeginTransactionMethod(), getCallOptions()), beginTransactionRequest);
        }

        @Override // p000.AbstractC2445l2
        public FirestoreFutureStub build(AbstractC2489lw abstractC2489lw, C0447av c0447av) {
            return new FirestoreFutureStub(abstractC2489lw, c0447av);
        }

        public ListenableFuture commit(CommitRequest commitRequest) {
            return c00.m1732f(getChannel().mo1454g(FirestoreGrpc.getCommitMethod(), getCallOptions()), commitRequest);
        }

        public ListenableFuture createDocument(CreateDocumentRequest createDocumentRequest) {
            return c00.m1732f(getChannel().mo1454g(FirestoreGrpc.getCreateDocumentMethod(), getCallOptions()), createDocumentRequest);
        }

        public ListenableFuture deleteDocument(DeleteDocumentRequest deleteDocumentRequest) {
            return c00.m1732f(getChannel().mo1454g(FirestoreGrpc.getDeleteDocumentMethod(), getCallOptions()), deleteDocumentRequest);
        }

        public ListenableFuture getDocument(GetDocumentRequest getDocumentRequest) {
            return c00.m1732f(getChannel().mo1454g(FirestoreGrpc.getGetDocumentMethod(), getCallOptions()), getDocumentRequest);
        }

        public ListenableFuture listCollectionIds(ListCollectionIdsRequest listCollectionIdsRequest) {
            return c00.m1732f(getChannel().mo1454g(FirestoreGrpc.getListCollectionIdsMethod(), getCallOptions()), listCollectionIdsRequest);
        }

        public ListenableFuture listDocuments(ListDocumentsRequest listDocumentsRequest) {
            return c00.m1732f(getChannel().mo1454g(FirestoreGrpc.getListDocumentsMethod(), getCallOptions()), listDocumentsRequest);
        }

        public ListenableFuture rollback(RollbackRequest rollbackRequest) {
            return c00.m1732f(getChannel().mo1454g(FirestoreGrpc.getRollbackMethod(), getCallOptions()), rollbackRequest);
        }

        public ListenableFuture updateDocument(UpdateDocumentRequest updateDocumentRequest) {
            return c00.m1732f(getChannel().mo1454g(FirestoreGrpc.getUpdateDocumentMethod(), getCallOptions()), updateDocumentRequest);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static abstract class FirestoreImplBase implements AsyncService {
        public final px3 bindService() {
            return FirestoreGrpc.bindService(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class FirestoreStub extends AbstractC2395k {
        private FirestoreStub(AbstractC2489lw abstractC2489lw, C0447av c0447av) {
            super(abstractC2489lw, c0447av);
        }

        public void batchGetDocuments(BatchGetDocumentsRequest batchGetDocumentsRequest, w64 w64Var) {
            AbstractC2634oz abstractC2634ozMo1454g = getChannel().mo1454g(FirestoreGrpc.getBatchGetDocumentsMethod(), getCallOptions());
            Logger logger = c00.f1921a;
            jd1.m6448t(w64Var, "responseObserver");
            c00.m1728b(abstractC2634ozMo1454g, batchGetDocumentsRequest, new C3120zz(w64Var, new C2981wz(abstractC2634ozMo1454g, true)));
        }

        public void beginTransaction(BeginTransactionRequest beginTransactionRequest, w64 w64Var) {
            c00.m1727a(getChannel().mo1454g(FirestoreGrpc.getBeginTransactionMethod(), getCallOptions()), beginTransactionRequest, w64Var);
        }

        @Override // p000.AbstractC2445l2
        public FirestoreStub build(AbstractC2489lw abstractC2489lw, C0447av c0447av) {
            return new FirestoreStub(abstractC2489lw, c0447av);
        }

        public void commit(CommitRequest commitRequest, w64 w64Var) {
            c00.m1727a(getChannel().mo1454g(FirestoreGrpc.getCommitMethod(), getCallOptions()), commitRequest, w64Var);
        }

        public void createDocument(CreateDocumentRequest createDocumentRequest, w64 w64Var) {
            c00.m1727a(getChannel().mo1454g(FirestoreGrpc.getCreateDocumentMethod(), getCallOptions()), createDocumentRequest, w64Var);
        }

        public void deleteDocument(DeleteDocumentRequest deleteDocumentRequest, w64 w64Var) {
            c00.m1727a(getChannel().mo1454g(FirestoreGrpc.getDeleteDocumentMethod(), getCallOptions()), deleteDocumentRequest, w64Var);
        }

        public void executePipeline(ExecutePipelineRequest executePipelineRequest, w64 w64Var) {
            AbstractC2634oz abstractC2634ozMo1454g = getChannel().mo1454g(FirestoreGrpc.getExecutePipelineMethod(), getCallOptions());
            Logger logger = c00.f1921a;
            jd1.m6448t(w64Var, "responseObserver");
            c00.m1728b(abstractC2634ozMo1454g, executePipelineRequest, new C3120zz(w64Var, new C2981wz(abstractC2634ozMo1454g, true)));
        }

        public void getDocument(GetDocumentRequest getDocumentRequest, w64 w64Var) {
            c00.m1727a(getChannel().mo1454g(FirestoreGrpc.getGetDocumentMethod(), getCallOptions()), getDocumentRequest, w64Var);
        }

        public void listCollectionIds(ListCollectionIdsRequest listCollectionIdsRequest, w64 w64Var) {
            c00.m1727a(getChannel().mo1454g(FirestoreGrpc.getListCollectionIdsMethod(), getCallOptions()), listCollectionIdsRequest, w64Var);
        }

        public void listDocuments(ListDocumentsRequest listDocumentsRequest, w64 w64Var) {
            c00.m1727a(getChannel().mo1454g(FirestoreGrpc.getListDocumentsMethod(), getCallOptions()), listDocumentsRequest, w64Var);
        }

        public w64 listen(w64 w64Var) {
            AbstractC2634oz abstractC2634ozMo1454g = getChannel().mo1454g(FirestoreGrpc.getListenMethod(), getCallOptions());
            Logger logger = c00.f1921a;
            jd1.m6448t(w64Var, "responseObserver");
            C2981wz c2981wz = new C2981wz(abstractC2634ozMo1454g, true);
            C3120zz c3120zz = new C3120zz(w64Var, c2981wz);
            abstractC2634ozMo1454g.start(c3120zz, new fl2());
            c3120zz.mo10540a();
            return c2981wz;
        }

        public void rollback(RollbackRequest rollbackRequest, w64 w64Var) {
            c00.m1727a(getChannel().mo1454g(FirestoreGrpc.getRollbackMethod(), getCallOptions()), rollbackRequest, w64Var);
        }

        public void runAggregationQuery(RunAggregationQueryRequest runAggregationQueryRequest, w64 w64Var) {
            AbstractC2634oz abstractC2634ozMo1454g = getChannel().mo1454g(FirestoreGrpc.getRunAggregationQueryMethod(), getCallOptions());
            Logger logger = c00.f1921a;
            jd1.m6448t(w64Var, "responseObserver");
            c00.m1728b(abstractC2634ozMo1454g, runAggregationQueryRequest, new C3120zz(w64Var, new C2981wz(abstractC2634ozMo1454g, true)));
        }

        public void runQuery(RunQueryRequest runQueryRequest, w64 w64Var) {
            AbstractC2634oz abstractC2634ozMo1454g = getChannel().mo1454g(FirestoreGrpc.getRunQueryMethod(), getCallOptions());
            Logger logger = c00.f1921a;
            jd1.m6448t(w64Var, "responseObserver");
            c00.m1728b(abstractC2634ozMo1454g, runQueryRequest, new C3120zz(w64Var, new C2981wz(abstractC2634ozMo1454g, true)));
        }

        public void updateDocument(UpdateDocumentRequest updateDocumentRequest, w64 w64Var) {
            c00.m1727a(getChannel().mo1454g(FirestoreGrpc.getUpdateDocumentMethod(), getCallOptions()), updateDocumentRequest, w64Var);
        }

        public w64 write(w64 w64Var) {
            AbstractC2634oz abstractC2634ozMo1454g = getChannel().mo1454g(FirestoreGrpc.getWriteMethod(), getCallOptions());
            Logger logger = c00.f1921a;
            jd1.m6448t(w64Var, "responseObserver");
            C2981wz c2981wz = new C2981wz(abstractC2634ozMo1454g, true);
            C3120zz c3120zz = new C3120zz(w64Var, c2981wz);
            abstractC2634ozMo1454g.start(c3120zz, new fl2());
            c3120zz.mo10540a();
            return c2981wz;
        }
    }

    private FirestoreGrpc() {
    }

    public static final px3 bindService(AsyncService asyncService) {
        lx4 lx4Var = new lx4(getServiceDescriptor());
        sl2 getDocumentMethod = getGetDocumentMethod();
        boolean z = false;
        new MethodHandlers(asyncService, 0);
        jd1.m6448t(getDocumentMethod, "method must not be null");
        ox3 ox3Var = new ox3(getDocumentMethod);
        String str = (String) lx4Var.f10255b;
        boolean zEquals = str.equals(getDocumentMethod.f15524c);
        String str2 = getDocumentMethod.f15523b;
        jd1.m6445q(zEquals, "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, str2);
        HashMap map = (HashMap) lx4Var.f10257d;
        jd1.m6453y(str2, "Method by same name already registered: %s", !map.containsKey(str2));
        map.put(str2, ox3Var);
        sl2 listDocumentsMethod = getListDocumentsMethod();
        new MethodHandlers(asyncService, 1);
        jd1.m6448t(listDocumentsMethod, "method must not be null");
        ox3 ox3Var2 = new ox3(listDocumentsMethod);
        boolean zEquals2 = str.equals(listDocumentsMethod.f15524c);
        String str3 = listDocumentsMethod.f15523b;
        jd1.m6445q(zEquals2, "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, str3);
        jd1.m6453y(str3, "Method by same name already registered: %s", !map.containsKey(str3));
        map.put(str3, ox3Var2);
        sl2 updateDocumentMethod = getUpdateDocumentMethod();
        new MethodHandlers(asyncService, 2);
        jd1.m6448t(updateDocumentMethod, "method must not be null");
        ox3 ox3Var3 = new ox3(updateDocumentMethod);
        boolean zEquals3 = str.equals(updateDocumentMethod.f15524c);
        String str4 = updateDocumentMethod.f15523b;
        jd1.m6445q(zEquals3, "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, str4);
        jd1.m6453y(str4, "Method by same name already registered: %s", !map.containsKey(str4));
        map.put(str4, ox3Var3);
        sl2 deleteDocumentMethod = getDeleteDocumentMethod();
        new MethodHandlers(asyncService, 3);
        jd1.m6448t(deleteDocumentMethod, "method must not be null");
        ox3 ox3Var4 = new ox3(deleteDocumentMethod);
        boolean zEquals4 = str.equals(deleteDocumentMethod.f15524c);
        String str5 = deleteDocumentMethod.f15523b;
        jd1.m6445q(zEquals4, "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, str5);
        jd1.m6453y(str5, "Method by same name already registered: %s", !map.containsKey(str5));
        map.put(str5, ox3Var4);
        sl2 batchGetDocumentsMethod = getBatchGetDocumentsMethod();
        new MethodHandlers(asyncService, 4);
        jd1.m6448t(batchGetDocumentsMethod, "method must not be null");
        ox3 ox3Var5 = new ox3(batchGetDocumentsMethod);
        boolean zEquals5 = str.equals(batchGetDocumentsMethod.f15524c);
        String str6 = batchGetDocumentsMethod.f15523b;
        jd1.m6445q(zEquals5, "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, str6);
        jd1.m6453y(str6, "Method by same name already registered: %s", !map.containsKey(str6));
        map.put(str6, ox3Var5);
        sl2 beginTransactionMethod = getBeginTransactionMethod();
        new MethodHandlers(asyncService, 5);
        jd1.m6448t(beginTransactionMethod, "method must not be null");
        ox3 ox3Var6 = new ox3(beginTransactionMethod);
        boolean zEquals6 = str.equals(beginTransactionMethod.f15524c);
        String str7 = beginTransactionMethod.f15523b;
        jd1.m6445q(zEquals6, "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, str7);
        jd1.m6453y(str7, "Method by same name already registered: %s", !map.containsKey(str7));
        map.put(str7, ox3Var6);
        sl2 commitMethod = getCommitMethod();
        new MethodHandlers(asyncService, 6);
        jd1.m6448t(commitMethod, "method must not be null");
        ox3 ox3Var7 = new ox3(commitMethod);
        boolean zEquals7 = str.equals(commitMethod.f15524c);
        String str8 = commitMethod.f15523b;
        jd1.m6445q(zEquals7, "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, str8);
        jd1.m6453y(str8, "Method by same name already registered: %s", !map.containsKey(str8));
        map.put(str8, ox3Var7);
        sl2 rollbackMethod = getRollbackMethod();
        new MethodHandlers(asyncService, 7);
        jd1.m6448t(rollbackMethod, "method must not be null");
        ox3 ox3Var8 = new ox3(rollbackMethod);
        boolean zEquals8 = str.equals(rollbackMethod.f15524c);
        String str9 = rollbackMethod.f15523b;
        jd1.m6445q(zEquals8, "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, str9);
        jd1.m6453y(str9, "Method by same name already registered: %s", !map.containsKey(str9));
        map.put(str9, ox3Var8);
        sl2 runQueryMethod = getRunQueryMethod();
        new MethodHandlers(asyncService, 8);
        jd1.m6448t(runQueryMethod, "method must not be null");
        ox3 ox3Var9 = new ox3(runQueryMethod);
        boolean zEquals9 = str.equals(runQueryMethod.f15524c);
        String str10 = runQueryMethod.f15523b;
        jd1.m6445q(zEquals9, "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, str10);
        jd1.m6453y(str10, "Method by same name already registered: %s", !map.containsKey(str10));
        map.put(str10, ox3Var9);
        sl2 executePipelineMethod = getExecutePipelineMethod();
        new MethodHandlers(asyncService, 9);
        jd1.m6448t(executePipelineMethod, "method must not be null");
        ox3 ox3Var10 = new ox3(executePipelineMethod);
        boolean zEquals10 = str.equals(executePipelineMethod.f15524c);
        String str11 = executePipelineMethod.f15523b;
        jd1.m6445q(zEquals10, "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, str11);
        jd1.m6453y(str11, "Method by same name already registered: %s", !map.containsKey(str11));
        map.put(str11, ox3Var10);
        sl2 runAggregationQueryMethod = getRunAggregationQueryMethod();
        new MethodHandlers(asyncService, 10);
        jd1.m6448t(runAggregationQueryMethod, "method must not be null");
        ox3 ox3Var11 = new ox3(runAggregationQueryMethod);
        boolean zEquals11 = str.equals(runAggregationQueryMethod.f15524c);
        String str12 = runAggregationQueryMethod.f15523b;
        jd1.m6445q(zEquals11, "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, str12);
        jd1.m6453y(str12, "Method by same name already registered: %s", !map.containsKey(str12));
        map.put(str12, ox3Var11);
        sl2 writeMethod = getWriteMethod();
        new MethodHandlers(asyncService, 13);
        jd1.m6448t(writeMethod, "method must not be null");
        ox3 ox3Var12 = new ox3(writeMethod);
        boolean zEquals12 = str.equals(writeMethod.f15524c);
        String str13 = writeMethod.f15523b;
        jd1.m6445q(zEquals12, "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, str13);
        jd1.m6453y(str13, "Method by same name already registered: %s", !map.containsKey(str13));
        map.put(str13, ox3Var12);
        sl2 listenMethod = getListenMethod();
        int i = 14;
        new MethodHandlers(asyncService, 14);
        jd1.m6448t(listenMethod, "method must not be null");
        ox3 ox3Var13 = new ox3(listenMethod);
        boolean zEquals13 = str.equals(listenMethod.f15524c);
        String str14 = listenMethod.f15523b;
        jd1.m6445q(zEquals13, "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, str14);
        jd1.m6453y(str14, "Method by same name already registered: %s", !map.containsKey(str14));
        map.put(str14, ox3Var13);
        sl2 listCollectionIdsMethod = getListCollectionIdsMethod();
        new MethodHandlers(asyncService, 11);
        jd1.m6448t(listCollectionIdsMethod, "method must not be null");
        ox3 ox3Var14 = new ox3(listCollectionIdsMethod);
        boolean zEquals14 = str.equals(listCollectionIdsMethod.f15524c);
        String str15 = listCollectionIdsMethod.f15523b;
        jd1.m6445q(zEquals14, "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, str15);
        jd1.m6453y(str15, "Method by same name already registered: %s", !map.containsKey(str15));
        map.put(str15, ox3Var14);
        sl2 createDocumentMethod = getCreateDocumentMethod();
        new MethodHandlers(asyncService, 12);
        jd1.m6448t(createDocumentMethod, "method must not be null");
        ox3 ox3Var15 = new ox3(createDocumentMethod);
        boolean zEquals15 = str.equals(createDocumentMethod.f15524c);
        String str16 = createDocumentMethod.f15523b;
        jd1.m6445q(zEquals15, "Method name should be prefixed with service name and separated with '/'. Expected service name: '%s'. Actual fully qualifed method name: '%s'.", str, str16);
        jd1.m6453y(str16, "Method by same name already registered: %s", !map.containsKey(str16));
        map.put(str16, ox3Var15);
        ux3 ux3Var = (ux3) lx4Var.f10256c;
        if (ux3Var == null) {
            ArrayList arrayList = new ArrayList(map.size());
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                arrayList.add(((ox3) it.next()).f12996a);
            }
            se3 se3Var = new se3(i, z);
            ArrayList arrayList2 = new ArrayList();
            se3Var.f15405c = arrayList2;
            jd1.m6448t(str, "name");
            se3Var.f15404b = str;
            arrayList2.addAll(arrayList);
            ux3Var = new ux3(se3Var);
        }
        HashMap map2 = new HashMap(map);
        for (sl2 sl2Var : ux3Var.f17333b) {
            String str17 = sl2Var.f15523b;
            ox3 ox3Var16 = (ox3) map2.remove(str17);
            if (ox3Var16 == null) {
                C0522cg.m1953m(n32.m7632h("No method bound for descriptor entry ", str17));
                return null;
            }
            if (ox3Var16.f12996a != sl2Var) {
                C0522cg.m1953m(n32.m7633i("Bound method for ", str17, " not same instance as method in service descriptor"));
                return null;
            }
        }
        if (map2.size() > 0) {
            a73.m196g(((ox3) map2.values().iterator().next()).f12996a.f15523b, "No entry in descriptor matching bound method ");
            return null;
        }
        px3 px3Var = new px3();
        Collections.unmodifiableMap(new HashMap(map));
        return px3Var;
    }

    public static sl2 getBatchGetDocumentsMethod() {
        sl2 sl2VarM8713e;
        sl2 sl2Var = getBatchGetDocumentsMethod;
        if (sl2Var != null) {
            return sl2Var;
        }
        synchronized (FirestoreGrpc.class) {
            try {
                sl2VarM8713e = getBatchGetDocumentsMethod;
                if (sl2VarM8713e == null) {
                    C2635p c2635pM9860b = sl2.m9860b();
                    c2635pM9860b.f13041d = rl2.f14863b;
                    c2635pM9860b.f13042e = sl2.m9859a(SERVICE_NAME, "BatchGetDocuments");
                    c2635pM9860b.f13038a = true;
                    BatchGetDocumentsRequest defaultInstance = BatchGetDocumentsRequest.getDefaultInstance();
                    ExtensionRegistryLite extensionRegistryLite = jh3.f8456a;
                    c2635pM9860b.f13039b = new ih3(defaultInstance);
                    c2635pM9860b.f13040c = new ih3(BatchGetDocumentsResponse.getDefaultInstance());
                    sl2VarM8713e = c2635pM9860b.m8713e();
                    getBatchGetDocumentsMethod = sl2VarM8713e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sl2VarM8713e;
    }

    public static sl2 getBeginTransactionMethod() {
        sl2 sl2VarM8713e;
        sl2 sl2Var = getBeginTransactionMethod;
        if (sl2Var != null) {
            return sl2Var;
        }
        synchronized (FirestoreGrpc.class) {
            try {
                sl2VarM8713e = getBeginTransactionMethod;
                if (sl2VarM8713e == null) {
                    C2635p c2635pM9860b = sl2.m9860b();
                    c2635pM9860b.f13041d = rl2.f14862a;
                    c2635pM9860b.f13042e = sl2.m9859a(SERVICE_NAME, "BeginTransaction");
                    c2635pM9860b.f13038a = true;
                    BeginTransactionRequest defaultInstance = BeginTransactionRequest.getDefaultInstance();
                    ExtensionRegistryLite extensionRegistryLite = jh3.f8456a;
                    c2635pM9860b.f13039b = new ih3(defaultInstance);
                    c2635pM9860b.f13040c = new ih3(BeginTransactionResponse.getDefaultInstance());
                    sl2VarM8713e = c2635pM9860b.m8713e();
                    getBeginTransactionMethod = sl2VarM8713e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sl2VarM8713e;
    }

    public static sl2 getCommitMethod() {
        sl2 sl2VarM8713e;
        sl2 sl2Var = getCommitMethod;
        if (sl2Var != null) {
            return sl2Var;
        }
        synchronized (FirestoreGrpc.class) {
            try {
                sl2VarM8713e = getCommitMethod;
                if (sl2VarM8713e == null) {
                    C2635p c2635pM9860b = sl2.m9860b();
                    c2635pM9860b.f13041d = rl2.f14862a;
                    c2635pM9860b.f13042e = sl2.m9859a(SERVICE_NAME, "Commit");
                    c2635pM9860b.f13038a = true;
                    CommitRequest defaultInstance = CommitRequest.getDefaultInstance();
                    ExtensionRegistryLite extensionRegistryLite = jh3.f8456a;
                    c2635pM9860b.f13039b = new ih3(defaultInstance);
                    c2635pM9860b.f13040c = new ih3(CommitResponse.getDefaultInstance());
                    sl2VarM8713e = c2635pM9860b.m8713e();
                    getCommitMethod = sl2VarM8713e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sl2VarM8713e;
    }

    public static sl2 getCreateDocumentMethod() {
        sl2 sl2VarM8713e;
        sl2 sl2Var = getCreateDocumentMethod;
        if (sl2Var != null) {
            return sl2Var;
        }
        synchronized (FirestoreGrpc.class) {
            try {
                sl2VarM8713e = getCreateDocumentMethod;
                if (sl2VarM8713e == null) {
                    C2635p c2635pM9860b = sl2.m9860b();
                    c2635pM9860b.f13041d = rl2.f14862a;
                    c2635pM9860b.f13042e = sl2.m9859a(SERVICE_NAME, "CreateDocument");
                    c2635pM9860b.f13038a = true;
                    CreateDocumentRequest defaultInstance = CreateDocumentRequest.getDefaultInstance();
                    ExtensionRegistryLite extensionRegistryLite = jh3.f8456a;
                    c2635pM9860b.f13039b = new ih3(defaultInstance);
                    c2635pM9860b.f13040c = new ih3(Document.getDefaultInstance());
                    sl2VarM8713e = c2635pM9860b.m8713e();
                    getCreateDocumentMethod = sl2VarM8713e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sl2VarM8713e;
    }

    public static sl2 getDeleteDocumentMethod() {
        sl2 sl2VarM8713e;
        sl2 sl2Var = getDeleteDocumentMethod;
        if (sl2Var != null) {
            return sl2Var;
        }
        synchronized (FirestoreGrpc.class) {
            try {
                sl2VarM8713e = getDeleteDocumentMethod;
                if (sl2VarM8713e == null) {
                    C2635p c2635pM9860b = sl2.m9860b();
                    c2635pM9860b.f13041d = rl2.f14862a;
                    c2635pM9860b.f13042e = sl2.m9859a(SERVICE_NAME, "DeleteDocument");
                    c2635pM9860b.f13038a = true;
                    DeleteDocumentRequest defaultInstance = DeleteDocumentRequest.getDefaultInstance();
                    ExtensionRegistryLite extensionRegistryLite = jh3.f8456a;
                    c2635pM9860b.f13039b = new ih3(defaultInstance);
                    c2635pM9860b.f13040c = new ih3(Empty.getDefaultInstance());
                    sl2VarM8713e = c2635pM9860b.m8713e();
                    getDeleteDocumentMethod = sl2VarM8713e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sl2VarM8713e;
    }

    public static sl2 getExecutePipelineMethod() {
        sl2 sl2VarM8713e;
        sl2 sl2Var = getExecutePipelineMethod;
        if (sl2Var != null) {
            return sl2Var;
        }
        synchronized (FirestoreGrpc.class) {
            try {
                sl2VarM8713e = getExecutePipelineMethod;
                if (sl2VarM8713e == null) {
                    C2635p c2635pM9860b = sl2.m9860b();
                    c2635pM9860b.f13041d = rl2.f14863b;
                    c2635pM9860b.f13042e = sl2.m9859a(SERVICE_NAME, "ExecutePipeline");
                    c2635pM9860b.f13038a = true;
                    ExecutePipelineRequest defaultInstance = ExecutePipelineRequest.getDefaultInstance();
                    ExtensionRegistryLite extensionRegistryLite = jh3.f8456a;
                    c2635pM9860b.f13039b = new ih3(defaultInstance);
                    c2635pM9860b.f13040c = new ih3(ExecutePipelineResponse.getDefaultInstance());
                    sl2VarM8713e = c2635pM9860b.m8713e();
                    getExecutePipelineMethod = sl2VarM8713e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sl2VarM8713e;
    }

    public static sl2 getGetDocumentMethod() {
        sl2 sl2VarM8713e;
        sl2 sl2Var = getGetDocumentMethod;
        if (sl2Var != null) {
            return sl2Var;
        }
        synchronized (FirestoreGrpc.class) {
            try {
                sl2VarM8713e = getGetDocumentMethod;
                if (sl2VarM8713e == null) {
                    C2635p c2635pM9860b = sl2.m9860b();
                    c2635pM9860b.f13041d = rl2.f14862a;
                    c2635pM9860b.f13042e = sl2.m9859a(SERVICE_NAME, "GetDocument");
                    c2635pM9860b.f13038a = true;
                    GetDocumentRequest defaultInstance = GetDocumentRequest.getDefaultInstance();
                    ExtensionRegistryLite extensionRegistryLite = jh3.f8456a;
                    c2635pM9860b.f13039b = new ih3(defaultInstance);
                    c2635pM9860b.f13040c = new ih3(Document.getDefaultInstance());
                    sl2VarM8713e = c2635pM9860b.m8713e();
                    getGetDocumentMethod = sl2VarM8713e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sl2VarM8713e;
    }

    public static sl2 getListCollectionIdsMethod() {
        sl2 sl2VarM8713e;
        sl2 sl2Var = getListCollectionIdsMethod;
        if (sl2Var != null) {
            return sl2Var;
        }
        synchronized (FirestoreGrpc.class) {
            try {
                sl2VarM8713e = getListCollectionIdsMethod;
                if (sl2VarM8713e == null) {
                    C2635p c2635pM9860b = sl2.m9860b();
                    c2635pM9860b.f13041d = rl2.f14862a;
                    c2635pM9860b.f13042e = sl2.m9859a(SERVICE_NAME, "ListCollectionIds");
                    c2635pM9860b.f13038a = true;
                    ListCollectionIdsRequest defaultInstance = ListCollectionIdsRequest.getDefaultInstance();
                    ExtensionRegistryLite extensionRegistryLite = jh3.f8456a;
                    c2635pM9860b.f13039b = new ih3(defaultInstance);
                    c2635pM9860b.f13040c = new ih3(ListCollectionIdsResponse.getDefaultInstance());
                    sl2VarM8713e = c2635pM9860b.m8713e();
                    getListCollectionIdsMethod = sl2VarM8713e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sl2VarM8713e;
    }

    public static sl2 getListDocumentsMethod() {
        sl2 sl2VarM8713e;
        sl2 sl2Var = getListDocumentsMethod;
        if (sl2Var != null) {
            return sl2Var;
        }
        synchronized (FirestoreGrpc.class) {
            try {
                sl2VarM8713e = getListDocumentsMethod;
                if (sl2VarM8713e == null) {
                    C2635p c2635pM9860b = sl2.m9860b();
                    c2635pM9860b.f13041d = rl2.f14862a;
                    c2635pM9860b.f13042e = sl2.m9859a(SERVICE_NAME, "ListDocuments");
                    c2635pM9860b.f13038a = true;
                    ListDocumentsRequest defaultInstance = ListDocumentsRequest.getDefaultInstance();
                    ExtensionRegistryLite extensionRegistryLite = jh3.f8456a;
                    c2635pM9860b.f13039b = new ih3(defaultInstance);
                    c2635pM9860b.f13040c = new ih3(ListDocumentsResponse.getDefaultInstance());
                    sl2VarM8713e = c2635pM9860b.m8713e();
                    getListDocumentsMethod = sl2VarM8713e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sl2VarM8713e;
    }

    public static sl2 getListenMethod() {
        sl2 sl2VarM8713e;
        sl2 sl2Var = getListenMethod;
        if (sl2Var != null) {
            return sl2Var;
        }
        synchronized (FirestoreGrpc.class) {
            try {
                sl2VarM8713e = getListenMethod;
                if (sl2VarM8713e == null) {
                    C2635p c2635pM9860b = sl2.m9860b();
                    c2635pM9860b.f13041d = rl2.f14864c;
                    c2635pM9860b.f13042e = sl2.m9859a(SERVICE_NAME, "Listen");
                    c2635pM9860b.f13038a = true;
                    ListenRequest defaultInstance = ListenRequest.getDefaultInstance();
                    ExtensionRegistryLite extensionRegistryLite = jh3.f8456a;
                    c2635pM9860b.f13039b = new ih3(defaultInstance);
                    c2635pM9860b.f13040c = new ih3(ListenResponse.getDefaultInstance());
                    sl2VarM8713e = c2635pM9860b.m8713e();
                    getListenMethod = sl2VarM8713e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sl2VarM8713e;
    }

    public static sl2 getRollbackMethod() {
        sl2 sl2VarM8713e;
        sl2 sl2Var = getRollbackMethod;
        if (sl2Var != null) {
            return sl2Var;
        }
        synchronized (FirestoreGrpc.class) {
            try {
                sl2VarM8713e = getRollbackMethod;
                if (sl2VarM8713e == null) {
                    C2635p c2635pM9860b = sl2.m9860b();
                    c2635pM9860b.f13041d = rl2.f14862a;
                    c2635pM9860b.f13042e = sl2.m9859a(SERVICE_NAME, "Rollback");
                    c2635pM9860b.f13038a = true;
                    RollbackRequest defaultInstance = RollbackRequest.getDefaultInstance();
                    ExtensionRegistryLite extensionRegistryLite = jh3.f8456a;
                    c2635pM9860b.f13039b = new ih3(defaultInstance);
                    c2635pM9860b.f13040c = new ih3(Empty.getDefaultInstance());
                    sl2VarM8713e = c2635pM9860b.m8713e();
                    getRollbackMethod = sl2VarM8713e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sl2VarM8713e;
    }

    public static sl2 getRunAggregationQueryMethod() {
        sl2 sl2VarM8713e;
        sl2 sl2Var = getRunAggregationQueryMethod;
        if (sl2Var != null) {
            return sl2Var;
        }
        synchronized (FirestoreGrpc.class) {
            try {
                sl2VarM8713e = getRunAggregationQueryMethod;
                if (sl2VarM8713e == null) {
                    C2635p c2635pM9860b = sl2.m9860b();
                    c2635pM9860b.f13041d = rl2.f14863b;
                    c2635pM9860b.f13042e = sl2.m9859a(SERVICE_NAME, "RunAggregationQuery");
                    c2635pM9860b.f13038a = true;
                    RunAggregationQueryRequest defaultInstance = RunAggregationQueryRequest.getDefaultInstance();
                    ExtensionRegistryLite extensionRegistryLite = jh3.f8456a;
                    c2635pM9860b.f13039b = new ih3(defaultInstance);
                    c2635pM9860b.f13040c = new ih3(RunAggregationQueryResponse.getDefaultInstance());
                    sl2VarM8713e = c2635pM9860b.m8713e();
                    getRunAggregationQueryMethod = sl2VarM8713e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sl2VarM8713e;
    }

    public static sl2 getRunQueryMethod() {
        sl2 sl2VarM8713e;
        sl2 sl2Var = getRunQueryMethod;
        if (sl2Var != null) {
            return sl2Var;
        }
        synchronized (FirestoreGrpc.class) {
            try {
                sl2VarM8713e = getRunQueryMethod;
                if (sl2VarM8713e == null) {
                    C2635p c2635pM9860b = sl2.m9860b();
                    c2635pM9860b.f13041d = rl2.f14863b;
                    c2635pM9860b.f13042e = sl2.m9859a(SERVICE_NAME, "RunQuery");
                    c2635pM9860b.f13038a = true;
                    RunQueryRequest defaultInstance = RunQueryRequest.getDefaultInstance();
                    ExtensionRegistryLite extensionRegistryLite = jh3.f8456a;
                    c2635pM9860b.f13039b = new ih3(defaultInstance);
                    c2635pM9860b.f13040c = new ih3(RunQueryResponse.getDefaultInstance());
                    sl2VarM8713e = c2635pM9860b.m8713e();
                    getRunQueryMethod = sl2VarM8713e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sl2VarM8713e;
    }

    public static ux3 getServiceDescriptor() {
        ux3 ux3Var;
        ux3 ux3Var2 = serviceDescriptor;
        if (ux3Var2 != null) {
            return ux3Var2;
        }
        synchronized (FirestoreGrpc.class) {
            try {
                ux3Var = serviceDescriptor;
                if (ux3Var == null) {
                    se3 se3Var = new se3(14, false);
                    se3Var.f15405c = new ArrayList();
                    se3Var.f15404b = SERVICE_NAME;
                    se3Var.m9816e(getGetDocumentMethod());
                    se3Var.m9816e(getListDocumentsMethod());
                    se3Var.m9816e(getUpdateDocumentMethod());
                    se3Var.m9816e(getDeleteDocumentMethod());
                    se3Var.m9816e(getBatchGetDocumentsMethod());
                    se3Var.m9816e(getBeginTransactionMethod());
                    se3Var.m9816e(getCommitMethod());
                    se3Var.m9816e(getRollbackMethod());
                    se3Var.m9816e(getRunQueryMethod());
                    se3Var.m9816e(getExecutePipelineMethod());
                    se3Var.m9816e(getRunAggregationQueryMethod());
                    se3Var.m9816e(getWriteMethod());
                    se3Var.m9816e(getListenMethod());
                    se3Var.m9816e(getListCollectionIdsMethod());
                    se3Var.m9816e(getCreateDocumentMethod());
                    ux3Var = new ux3(se3Var);
                    serviceDescriptor = ux3Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return ux3Var;
    }

    public static sl2 getUpdateDocumentMethod() {
        sl2 sl2VarM8713e;
        sl2 sl2Var = getUpdateDocumentMethod;
        if (sl2Var != null) {
            return sl2Var;
        }
        synchronized (FirestoreGrpc.class) {
            try {
                sl2VarM8713e = getUpdateDocumentMethod;
                if (sl2VarM8713e == null) {
                    C2635p c2635pM9860b = sl2.m9860b();
                    c2635pM9860b.f13041d = rl2.f14862a;
                    c2635pM9860b.f13042e = sl2.m9859a(SERVICE_NAME, "UpdateDocument");
                    c2635pM9860b.f13038a = true;
                    UpdateDocumentRequest defaultInstance = UpdateDocumentRequest.getDefaultInstance();
                    ExtensionRegistryLite extensionRegistryLite = jh3.f8456a;
                    c2635pM9860b.f13039b = new ih3(defaultInstance);
                    c2635pM9860b.f13040c = new ih3(Document.getDefaultInstance());
                    sl2VarM8713e = c2635pM9860b.m8713e();
                    getUpdateDocumentMethod = sl2VarM8713e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sl2VarM8713e;
    }

    public static sl2 getWriteMethod() {
        sl2 sl2VarM8713e;
        sl2 sl2Var = getWriteMethod;
        if (sl2Var != null) {
            return sl2Var;
        }
        synchronized (FirestoreGrpc.class) {
            try {
                sl2VarM8713e = getWriteMethod;
                if (sl2VarM8713e == null) {
                    C2635p c2635pM9860b = sl2.m9860b();
                    c2635pM9860b.f13041d = rl2.f14864c;
                    c2635pM9860b.f13042e = sl2.m9859a(SERVICE_NAME, "Write");
                    c2635pM9860b.f13038a = true;
                    WriteRequest defaultInstance = WriteRequest.getDefaultInstance();
                    ExtensionRegistryLite extensionRegistryLite = jh3.f8456a;
                    c2635pM9860b.f13039b = new ih3(defaultInstance);
                    c2635pM9860b.f13040c = new ih3(WriteResponse.getDefaultInstance());
                    sl2VarM8713e = c2635pM9860b.m8713e();
                    getWriteMethod = sl2VarM8713e;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return sl2VarM8713e;
    }

    public static FirestoreBlockingStub newBlockingStub(AbstractC2489lw abstractC2489lw) {
        return (FirestoreBlockingStub) AbstractC2442l.newStub(new InterfaceC2398k2() { // from class: com.google.firestore.v1.FirestoreGrpc.2
            @Override // p000.InterfaceC2398k2
            public FirestoreBlockingStub newStub(AbstractC2489lw abstractC2489lw2, C0447av c0447av) {
                return new FirestoreBlockingStub(abstractC2489lw2, c0447av);
            }
        }, abstractC2489lw);
    }

    public static FirestoreFutureStub newFutureStub(AbstractC2489lw abstractC2489lw) {
        return (FirestoreFutureStub) AbstractC2940w0.newStub(new InterfaceC2398k2() { // from class: com.google.firestore.v1.FirestoreGrpc.3
            @Override // p000.InterfaceC2398k2
            public FirestoreFutureStub newStub(AbstractC2489lw abstractC2489lw2, C0447av c0447av) {
                return new FirestoreFutureStub(abstractC2489lw2, c0447av);
            }
        }, abstractC2489lw);
    }

    public static FirestoreStub newStub(AbstractC2489lw abstractC2489lw) {
        return (FirestoreStub) AbstractC2395k.newStub(new InterfaceC2398k2() { // from class: com.google.firestore.v1.FirestoreGrpc.1
            @Override // p000.InterfaceC2398k2
            public FirestoreStub newStub(AbstractC2489lw abstractC2489lw2, C0447av c0447av) {
                return new FirestoreStub(abstractC2489lw2, c0447av);
            }
        }, abstractC2489lw);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class MethodHandlers<Req, Resp> {
        private final int methodId;
        private final AsyncService serviceImpl;

        public MethodHandlers(AsyncService asyncService, int i) {
            this.serviceImpl = asyncService;
            this.methodId = i;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public void invoke(Req req, w64 w64Var) {
            switch (this.methodId) {
                case 0:
                    this.serviceImpl.getDocument((GetDocumentRequest) req, w64Var);
                    break;
                case 1:
                    this.serviceImpl.listDocuments((ListDocumentsRequest) req, w64Var);
                    break;
                case 2:
                    this.serviceImpl.updateDocument((UpdateDocumentRequest) req, w64Var);
                    break;
                case 3:
                    this.serviceImpl.deleteDocument((DeleteDocumentRequest) req, w64Var);
                    break;
                case 4:
                    this.serviceImpl.batchGetDocuments((BatchGetDocumentsRequest) req, w64Var);
                    break;
                case 5:
                    this.serviceImpl.beginTransaction((BeginTransactionRequest) req, w64Var);
                    break;
                case 6:
                    this.serviceImpl.commit((CommitRequest) req, w64Var);
                    break;
                case 7:
                    this.serviceImpl.rollback((RollbackRequest) req, w64Var);
                    break;
                case 8:
                    this.serviceImpl.runQuery((RunQueryRequest) req, w64Var);
                    break;
                case 9:
                    this.serviceImpl.executePipeline((ExecutePipelineRequest) req, w64Var);
                    break;
                case 10:
                    this.serviceImpl.runAggregationQuery((RunAggregationQueryRequest) req, w64Var);
                    break;
                case 11:
                    this.serviceImpl.listCollectionIds((ListCollectionIdsRequest) req, w64Var);
                    break;
                case 12:
                    this.serviceImpl.createDocument((CreateDocumentRequest) req, w64Var);
                    break;
                default:
                    a73.m199j();
                    break;
            }
        }

        public w64 invoke(w64 w64Var) {
            int i = this.methodId;
            if (i == 13) {
                return this.serviceImpl.write(w64Var);
            }
            if (i == 14) {
                return this.serviceImpl.listen(w64Var);
            }
            a73.m199j();
            return null;
        }
    }
}
