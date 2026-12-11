package com.google.firebase.firestore.remote;

/* JADX INFO: renamed from: com.google.firebase.firestore.remote.d */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0819d implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2874a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f2875b;

    public /* synthetic */ RunnableC0819d(Object obj, int i) {
        this.f2874a = i;
        this.f2875b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2874a;
        Object obj = this.f2875b;
        switch (i) {
            case 0:
                ((AbstractStream.StreamObserver) obj).lambda$onOpen$2();
                break;
            default:
                ((OnlineStateTracker) obj).lambda$handleWatchStreamStart$0();
                break;
        }
    }
}
