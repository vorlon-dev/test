package com.google.firebase.firestore.remote;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.auth.CredentialsProvider;
import com.google.firebase.firestore.auth.User;
import com.google.firebase.firestore.core.DatabaseInfo;
import com.google.firebase.firestore.model.DatabaseId;
import com.google.firebase.firestore.util.Assert;
import com.google.firebase.firestore.util.AsyncQueue;
import com.google.firebase.firestore.util.Util;
import java.util.BitSet;
import p000.AbstractC2583nz;
import p000.AbstractC2634oz;
import p000.al2;
import p000.ba0;
import p000.bd0;
import p000.cl2;
import p000.fl2;
import p000.gu0;
import p000.j64;
import p000.jg1;
import p000.n32;
import p000.sl2;
import p000.x51;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class FirestoreChannel {
    private static final cl2 RESOURCE_PREFIX_HEADER;
    private static final cl2 X_GOOG_API_CLIENT_HEADER;
    private static final cl2 X_GOOG_REQUEST_PARAMS_HEADER;
    private static volatile String clientLanguage;
    private final CredentialsProvider<String> appCheckProvider;
    private final AsyncQueue asyncQueue;
    private final CredentialsProvider<User> authProvider;
    private final GrpcCallProvider callProvider;
    private final GrpcMetadataProvider metadataProvider;
    private final String resourcePrefixValue;

    static {
        jg1 jg1Var = fl2.f5120d;
        BitSet bitSet = cl2.f2350d;
        X_GOOG_API_CLIENT_HEADER = new al2("x-goog-api-client", jg1Var);
        RESOURCE_PREFIX_HEADER = new al2("google-cloud-resource-prefix", jg1Var);
        X_GOOG_REQUEST_PARAMS_HEADER = new al2("x-goog-request-params", jg1Var);
        clientLanguage = "gl-java/";
    }

    public FirestoreChannel(AsyncQueue asyncQueue, CredentialsProvider<User> credentialsProvider, CredentialsProvider<String> credentialsProvider2, DatabaseId databaseId, GrpcMetadataProvider grpcMetadataProvider, GrpcCallProvider grpcCallProvider) {
        this.asyncQueue = asyncQueue;
        this.metadataProvider = grpcMetadataProvider;
        this.authProvider = credentialsProvider;
        this.appCheckProvider = credentialsProvider2;
        this.callProvider = grpcCallProvider;
        this.resourcePrefixValue = n32.m7634j("projects/", databaseId.getProjectId(), "/databases/", databaseId.getDatabaseId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public FirebaseFirestoreException exceptionFromStatus(j64 j64Var) {
        return Datastore.isMissingSslCiphers(j64Var) ? new FirebaseFirestoreException("The Cloud Firestore client failed to establish a secure connection. This is likely a problem with your app, rather than with Cloud Firestore itself. See https://bit.ly/2XFpdma for instructions on how to enable TLS on Android 4.x devices.", FirebaseFirestoreException.Code.fromValue(j64Var.f8230a.f7010a), j64Var.f8232c) : Util.exceptionFromStatus(j64Var);
    }

    private String getGoogApiClientValue() {
        return ba0.m1374m(clientLanguage, " fire/26.6.0 grpc/");
    }

    private static GrpcCallProvider getGrpcCallProvider(AsyncQueue asyncQueue, Context context, CredentialsProvider<User> credentialsProvider, CredentialsProvider<String> credentialsProvider2, DatabaseInfo databaseInfo) {
        return new GrpcCallProvider(asyncQueue, context, databaseInfo, new FirestoreCallCredentials(credentialsProvider, credentialsProvider2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runBidiStreamingRpc$0(final AbstractC2634oz[] abstractC2634ozArr, final IncomingStreamObserver incomingStreamObserver, Task task) {
        AbstractC2634oz abstractC2634oz = (AbstractC2634oz) task.getResult();
        abstractC2634ozArr[0] = abstractC2634oz;
        abstractC2634oz.start(new AbstractC2583nz() { // from class: com.google.firebase.firestore.remote.FirestoreChannel.1
            @Override // p000.AbstractC2583nz
            public void onClose(j64 j64Var, fl2 fl2Var) {
                try {
                    incomingStreamObserver.onClose(j64Var);
                } catch (Throwable th) {
                    FirestoreChannel.this.asyncQueue.panic(th);
                }
            }

            @Override // p000.AbstractC2583nz
            public void onHeaders(fl2 fl2Var) {
                try {
                    incomingStreamObserver.onHeaders(fl2Var);
                } catch (Throwable th) {
                    FirestoreChannel.this.asyncQueue.panic(th);
                }
            }

            @Override // p000.AbstractC2583nz
            public void onMessage(RespT respt) {
                try {
                    incomingStreamObserver.onNext(respt);
                    abstractC2634ozArr[0].request(1);
                } catch (Throwable th) {
                    FirestoreChannel.this.asyncQueue.panic(th);
                }
            }

            @Override // p000.AbstractC2583nz
            public void onReady() {
            }
        }, requestHeaders());
        incomingStreamObserver.onOpen();
        abstractC2634ozArr[0].request(1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runRpc$2(final TaskCompletionSource taskCompletionSource, Object obj, Task task) {
        AbstractC2634oz abstractC2634oz = (AbstractC2634oz) task.getResult();
        abstractC2634oz.start(new AbstractC2583nz() { // from class: com.google.firebase.firestore.remote.FirestoreChannel.4
            @Override // p000.AbstractC2583nz
            public void onClose(j64 j64Var, fl2 fl2Var) {
                boolean zM6332f = j64Var.m6332f();
                TaskCompletionSource taskCompletionSource2 = taskCompletionSource;
                if (!zM6332f) {
                    taskCompletionSource2.setException(FirestoreChannel.this.exceptionFromStatus(j64Var));
                } else {
                    if (taskCompletionSource2.getTask().isComplete()) {
                        return;
                    }
                    taskCompletionSource.setException(new FirebaseFirestoreException("Received onClose with status OK, but no message.", FirebaseFirestoreException.Code.INTERNAL));
                }
            }

            @Override // p000.AbstractC2583nz
            public void onMessage(RespT respt) {
                taskCompletionSource.setResult(respt);
            }
        }, requestHeaders());
        abstractC2634oz.request(2);
        abstractC2634oz.sendMessage(obj);
        abstractC2634oz.halfClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runStreamingResponseRpc$1(final StreamingListener streamingListener, Object obj, Task task) {
        final AbstractC2634oz abstractC2634oz = (AbstractC2634oz) task.getResult();
        abstractC2634oz.start(new AbstractC2583nz() { // from class: com.google.firebase.firestore.remote.FirestoreChannel.3
            @Override // p000.AbstractC2583nz
            public void onClose(j64 j64Var, fl2 fl2Var) {
                streamingListener.onClose(j64Var);
            }

            @Override // p000.AbstractC2583nz
            public void onMessage(RespT respt) {
                streamingListener.onMessage(respt);
                abstractC2634oz.request(1);
            }
        }, requestHeaders());
        abstractC2634oz.request(1);
        abstractC2634oz.sendMessage(obj);
        abstractC2634oz.halfClose();
    }

    private fl2 requestHeaders() {
        fl2 fl2Var = new fl2();
        fl2Var.m3668f(X_GOOG_API_CLIENT_HEADER, getGoogApiClientValue());
        fl2Var.m3668f(RESOURCE_PREFIX_HEADER, this.resourcePrefixValue);
        fl2Var.m3668f(X_GOOG_REQUEST_PARAMS_HEADER, this.resourcePrefixValue);
        GrpcMetadataProvider grpcMetadataProvider = this.metadataProvider;
        if (grpcMetadataProvider != null) {
            grpcMetadataProvider.updateMetadata(fl2Var);
        }
        return fl2Var;
    }

    public static void setClientLanguage(String str) {
        clientLanguage = str;
    }

    public void invalidateToken() {
        this.authProvider.invalidateToken();
        this.appCheckProvider.invalidateToken();
    }

    public <ReqT, RespT> AbstractC2634oz runBidiStreamingRpc(sl2 sl2Var, IncomingStreamObserver<RespT> incomingStreamObserver) {
        final AbstractC2634oz[] abstractC2634ozArr = {null};
        final Task<AbstractC2634oz> taskCreateClientCall = this.callProvider.createClientCall(sl2Var);
        taskCreateClientCall.addOnCompleteListener(this.asyncQueue.getExecutor(), new C0820e(this, incomingStreamObserver, abstractC2634ozArr));
        return new x51() { // from class: com.google.firebase.firestore.remote.FirestoreChannel.2
            @Override // p000.x51
            public AbstractC2634oz delegate() {
                Assert.hardAssert(abstractC2634ozArr[0] != null, "ClientCall used before onOpen() callback", new Object[0]);
                return abstractC2634ozArr[0];
            }

            @Override // p000.x51, p000.AbstractC2634oz
            public void halfClose() {
                if (abstractC2634ozArr[0] == null) {
                    taskCreateClientCall.addOnSuccessListener(FirestoreChannel.this.asyncQueue.getExecutor(), new gu0(15));
                } else {
                    super.halfClose();
                }
            }
        };
    }

    public <ReqT, RespT> Task<RespT> runRpc(sl2 sl2Var, ReqT reqt) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        this.callProvider.createClientCall(sl2Var).addOnCompleteListener(this.asyncQueue.getExecutor(), new bd0(this, taskCompletionSource, reqt));
        return taskCompletionSource.getTask();
    }

    public <ReqT, RespT> void runStreamingResponseRpc(sl2 sl2Var, ReqT reqt, StreamingListener<RespT> streamingListener) {
        this.callProvider.createClientCall(sl2Var).addOnCompleteListener(this.asyncQueue.getExecutor(), new bd0(this, streamingListener, reqt, 4));
    }

    public void shutdown() {
        this.callProvider.shutdown();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static abstract class StreamingListener<T> {
        public void onClose(j64 j64Var) {
        }

        public void onMessage(T t) {
        }
    }

    public FirestoreChannel(AsyncQueue asyncQueue, Context context, CredentialsProvider<User> credentialsProvider, CredentialsProvider<String> credentialsProvider2, DatabaseInfo databaseInfo, GrpcMetadataProvider grpcMetadataProvider) {
        this(asyncQueue, credentialsProvider, credentialsProvider2, databaseInfo.getDatabaseId(), grpcMetadataProvider, getGrpcCallProvider(asyncQueue, context, credentialsProvider, credentialsProvider2, databaseInfo));
    }
}
