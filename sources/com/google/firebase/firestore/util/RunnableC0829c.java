package com.google.firebase.firestore.util;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.concurrent.Callable;

/* JADX INFO: renamed from: com.google.firebase.firestore.util.c */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0829c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2885a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2886b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object f2887c;

    public /* synthetic */ RunnableC0829c(int i, Object obj, Object obj2) {
        this.f2885a = i;
        this.f2886b = obj;
        this.f2887c = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2885a;
        Object obj = this.f2887c;
        Object obj2 = this.f2886b;
        switch (i) {
            case 0:
                AsyncQueue.SynchronizedShutdownAwareExecutor.lambda$executeAndReportResult$1((TaskCompletionSource) obj2, (Callable) obj);
                break;
            case 1:
                BackgroundQueue.submit$lambda$1((Runnable) obj2, (BackgroundQueue.State) obj);
                break;
            default:
                ((ThrottledForwardingExecutor) obj2).lambda$execute$0((Runnable) obj);
                break;
        }
    }
}
