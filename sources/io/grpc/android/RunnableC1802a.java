package io.grpc.android;

/* JADX INFO: renamed from: io.grpc.android.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC1802a implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AndroidChannelBuilder$AndroidChannel$NetworkReceiver f7389a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C1803b f7390b;

    public RunnableC1802a(C1803b c1803b, AndroidChannelBuilder$AndroidChannel$NetworkReceiver androidChannelBuilder$AndroidChannel$NetworkReceiver) {
        this.f7390b = c1803b;
        this.f7389a = androidChannelBuilder$AndroidChannel$NetworkReceiver;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7390b.f7392b.unregisterReceiver(this.f7389a);
    }
}
