package com.google.firebase.firestore.remote;

import androidx.media3.exoplayer.rtsp.RtspHeaders;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.firestore.auth.CredentialsProvider;
import com.google.firebase.firestore.auth.User;
import com.google.firebase.firestore.util.Executors;
import com.google.firebase.firestore.util.Logger;
import java.util.BitSet;
import java.util.concurrent.Executor;
import p000.AbstractC2847tu;
import p000.AbstractC2888uu;
import p000.AbstractC2932vu;
import p000.al2;
import p000.b01;
import p000.cl2;
import p000.fl2;
import p000.j64;
import p000.jg1;
import p000.w11;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class FirestoreCallCredentials extends AbstractC2932vu {
    private static final cl2 AUTHORIZATION_HEADER;
    private static final String LOG_TAG = "FirestoreCallCredentials";
    private static final cl2 X_FIREBASE_APPCHECK;
    private final CredentialsProvider<String> appCheckProvider;
    private final CredentialsProvider<User> authProvider;

    static {
        jg1 jg1Var = fl2.f5120d;
        BitSet bitSet = cl2.f2350d;
        AUTHORIZATION_HEADER = new al2(RtspHeaders.AUTHORIZATION, jg1Var);
        X_FIREBASE_APPCHECK = new al2("x-firebase-appcheck", jg1Var);
    }

    public FirestoreCallCredentials(CredentialsProvider<User> credentialsProvider, CredentialsProvider<String> credentialsProvider2) {
        this.authProvider = credentialsProvider;
        this.appCheckProvider = credentialsProvider2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$applyRequestMetadata$0(Task task, AbstractC2847tu abstractC2847tu, Task task2, Task task3) {
        fl2 fl2Var = new fl2();
        if (task.isSuccessful()) {
            String str = (String) task.getResult();
            Logger.debug(LOG_TAG, "Successfully fetched auth token.", new Object[0]);
            if (str != null) {
                fl2Var.m3668f(AUTHORIZATION_HEADER, "Bearer ".concat(str));
            }
        } else {
            Exception exception = task.getException();
            if (exception instanceof b01) {
                Logger.debug(LOG_TAG, "Firebase Auth API not available, not using authentication.", new Object[0]);
            } else {
                if (!(exception instanceof w11)) {
                    Logger.warn(LOG_TAG, "Failed to get auth token: %s.", exception);
                    abstractC2847tu.mo4231b(j64.f8222j.m6333g(exception));
                    return;
                }
                Logger.debug(LOG_TAG, "No user signed in, not using authentication.", new Object[0]);
            }
        }
        if (task2.isSuccessful()) {
            String str2 = (String) task2.getResult();
            if (str2 != null && !str2.isEmpty()) {
                Logger.debug(LOG_TAG, "Successfully fetched AppCheck token.", new Object[0]);
                fl2Var.m3668f(X_FIREBASE_APPCHECK, str2);
            }
        } else {
            Exception exception2 = task2.getException();
            if (!(exception2 instanceof b01)) {
                Logger.warn(LOG_TAG, "Failed to get AppCheck token: %s.", exception2);
                abstractC2847tu.mo4231b(j64.f8222j.m6333g(exception2));
                return;
            }
            Logger.debug(LOG_TAG, "Firebase AppCheck API not available.", new Object[0]);
        }
        abstractC2847tu.mo4230a(fl2Var);
    }

    @Override // p000.AbstractC2932vu
    public void applyRequestMetadata(AbstractC2888uu abstractC2888uu, Executor executor, AbstractC2847tu abstractC2847tu) {
        Task<String> token = this.authProvider.getToken();
        Task<String> token2 = this.appCheckProvider.getToken();
        Tasks.whenAll((Task<?>[]) new Task[]{token, token2}).addOnCompleteListener(Executors.DIRECT_EXECUTOR, new C0820e(token, abstractC2847tu, token2));
    }

    public void thisUsesUnstableApi() {
    }
}
