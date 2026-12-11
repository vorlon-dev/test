package io.flutter.embedding.engine;

import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: io.flutter.embedding.engine.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ThreadFactoryC1604b implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return ShorebirdHttpClient.lambda$newDeadlineExecutor$0(runnable);
    }
}
