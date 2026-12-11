package com.google.firebase.firestore.remote;

/* JADX INFO: renamed from: com.google.firebase.firestore.remote.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0816a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f2866a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractStream f2867b;

    public /* synthetic */ RunnableC0816a(AbstractStream abstractStream, int i) {
        this.f2866a = i;
        this.f2867b = abstractStream;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f2866a;
        AbstractStream abstractStream = this.f2867b;
        switch (i) {
            case 0:
                abstractStream.lambda$performBackoff$1();
                break;
            default:
                abstractStream.lambda$onOpen$0();
                break;
        }
    }
}
