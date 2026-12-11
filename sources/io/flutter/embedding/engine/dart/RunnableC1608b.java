package io.flutter.embedding.engine.dart;

/* JADX INFO: renamed from: io.flutter.embedding.engine.dart.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class RunnableC1608b implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DartMessenger.SerialTaskQueue f7343a;

    public /* synthetic */ RunnableC1608b(DartMessenger.SerialTaskQueue serialTaskQueue) {
        this.f7343a = serialTaskQueue;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f7343a.flush();
    }
}
