package com.google.firebase.firestore.remote;

import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.core.DatabaseInfo;
import com.google.firebase.firestore.util.AsyncQueue;
import com.google.firebase.firestore.util.Executors;
import com.google.firebase.firestore.util.Logger;
import com.google.firebase.firestore.util.Supplier;
import com.google.firestore.p005v1.FirestoreGrpc;
import java.util.concurrent.ExecutionException;
import p000.AbstractC2634oz;
import p000.AbstractC2932vu;
import p000.C0447av;
import p000.C2511m7;
import p000.C2646p8;
import p000.CallableC3044ye;
import p000.e23;
import p000.gf1;
import p000.jd1;
import p000.je1;
import p000.ke1;
import p000.of2;
import p000.pf2;
import p000.sl2;
import p000.wh3;
import p000.x60;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class GrpcCallProvider {
    private static final int CONNECTIVITY_ATTEMPT_TIMEOUT_MS = 15000;
    private static final String LOG_TAG = "GrpcCallProvider";
    private static final int MAX_INBOUND_MESSAGE_SIZE = 17825792;
    private static Supplier<pf2> overrideChannelBuilderSupplier;
    private final AsyncQueue asyncQueue;
    private C0447av callOptions;
    private Task<of2> channelTask;
    private AsyncQueue.DelayedTask connectivityAttemptTimer;
    private final Context context;
    private final DatabaseInfo databaseInfo;
    private final AbstractC2932vu firestoreHeaders;

    public GrpcCallProvider(AsyncQueue asyncQueue, Context context, DatabaseInfo databaseInfo, AbstractC2932vu abstractC2932vu) {
        this.asyncQueue = asyncQueue;
        this.context = context;
        this.databaseInfo = databaseInfo;
        this.firestoreHeaders = abstractC2932vu;
        initChannelTask();
    }

    private void clearConnectivityAttemptTimer() {
        if (this.connectivityAttemptTimer != null) {
            Logger.debug(LOG_TAG, "Clearing the connectivityAttemptTimer", new Object[0]);
            this.connectivityAttemptTimer.cancel();
            this.connectivityAttemptTimer = null;
        }
    }

    private of2 initChannel(Context context, DatabaseInfo databaseInfo) {
        pf2 pf2Var;
        try {
            wh3.m11022a(context);
        } catch (IllegalStateException | je1 | ke1 e) {
            Logger.warn(LOG_TAG, "Failed to update ssl context: %s", e);
        }
        Supplier<pf2> supplier = overrideChannelBuilderSupplier;
        if (supplier != null) {
            pf2Var = supplier.get();
            if (pf2Var instanceof e23) {
                e23 e23Var = (e23) pf2Var;
                int grpcFlowControlWindow = databaseInfo.getGrpcFlowControlWindow();
                jd1.m6401A(grpcFlowControlWindow > 0, "flowControlWindow must be positive");
                e23Var.f4045j = grpcFlowControlWindow;
            }
        } else {
            e23 e23Var2 = new e23(databaseInfo.getHost());
            int grpcFlowControlWindow2 = databaseInfo.getGrpcFlowControlWindow();
            jd1.m6401A(grpcFlowControlWindow2 > 0, "flowControlWindow must be positive");
            e23Var2.f4045j = grpcFlowControlWindow2;
            if (!databaseInfo.isSslEnabled()) {
                e23Var2.f4042g = 2;
            }
            pf2Var = e23Var2;
        }
        pf2Var.mo3283b();
        pf2Var.mo3284c();
        C2646p8 c2646p8 = new C2646p8(pf2Var);
        c2646p8.f13217b = context;
        return c2646p8.mo3612a();
    }

    private void initChannelTask() {
        this.channelTask = Tasks.call(Executors.BACKGROUND_EXECUTOR, new CallableC3044ye(this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Task lambda$createClientCall$0(sl2 sl2Var, Task task) throws Exception {
        return Tasks.forResult(((of2) task.getResult()).mo1454g(sl2Var, this.callOptions));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ of2 lambda$initChannelTask$6() throws Exception {
        of2 of2VarInitChannel = initChannel(this.context, this.databaseInfo);
        this.asyncQueue.enqueueAndForget(new gf1(this, of2VarInitChannel, 4));
        this.callOptions = ((FirestoreGrpc.FirestoreStub) ((FirestoreGrpc.FirestoreStub) FirestoreGrpc.newStub(of2VarInitChannel).withCallCredentials(this.firestoreHeaders)).withExecutor(this.asyncQueue.getExecutor())).getCallOptions();
        Logger.debug(LOG_TAG, "Channel successfully reset.", new Object[0]);
        return of2VarInitChannel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnectivityStateChange$1(of2 of2Var) {
        Logger.debug(LOG_TAG, "connectivityAttemptTimer elapsed. Resetting the channel.", new Object[0]);
        clearConnectivityAttemptTimer();
        resetChannel(of2Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onConnectivityStateChange$3(of2 of2Var) {
        this.asyncQueue.enqueueAndForget(new gf1(this, of2Var, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$resetChannel$4(of2 of2Var) {
        of2Var.mo3392m();
        initChannelTask();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: onConnectivityStateChange, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public void lambda$onConnectivityStateChange$2(of2 of2Var) {
        x60 x60VarMo3389j = of2Var.mo3389j();
        int i = 0;
        Logger.debug(LOG_TAG, "Current gRPC connectivity state: " + x60VarMo3389j, new Object[0]);
        clearConnectivityAttemptTimer();
        if (x60VarMo3389j == x60.f18733a) {
            Logger.debug(LOG_TAG, "Setting the connectivityAttemptTimer", new Object[0]);
            this.connectivityAttemptTimer = this.asyncQueue.enqueueAfterDelay(AsyncQueue.TimerId.CONNECTIVITY_ATTEMPT_TIMER, 15000L, new gf1(this, of2Var, i));
        }
        of2Var.mo3390k(x60VarMo3389j, new gf1(this, of2Var, 1));
    }

    private void resetChannel(of2 of2Var) {
        this.asyncQueue.enqueueAndForget(new gf1(this, of2Var, 3));
    }

    public <ReqT, RespT> Task<AbstractC2634oz> createClientCall(sl2 sl2Var) {
        return this.channelTask.continueWithTask(this.asyncQueue.getExecutor(), new C2511m7(18, this, sl2Var));
    }

    public void shutdown() {
        try {
            of2 of2Var = (of2) Tasks.await(this.channelTask);
            of2Var.mo3391l();
            try {
                if (of2Var.mo3387h(1L)) {
                    return;
                }
                Logger.debug("FirestoreChannel", "Unable to gracefully shutdown the gRPC ManagedChannel. Will attempt an immediate shutdown.", new Object[0]);
                of2Var.mo3392m();
                if (of2Var.mo3387h(60L)) {
                    return;
                }
                Logger.warn("FirestoreChannel", "Unable to forcefully shutdown the gRPC ManagedChannel.", new Object[0]);
            } catch (InterruptedException unused) {
                of2Var.mo3392m();
                Logger.warn("FirestoreChannel", "Interrupted while shutting down the gRPC Managed Channel", new Object[0]);
                Thread.currentThread().interrupt();
            }
        } catch (InterruptedException unused2) {
            Logger.warn("FirestoreChannel", "Interrupted while retrieving the gRPC Managed Channel", new Object[0]);
            Thread.currentThread().interrupt();
        } catch (ExecutionException e) {
            Logger.warn("FirestoreChannel", "Channel is not initialized, shutdown will just do nothing. Channel initializing run into exception: %s", e);
        }
    }
}
