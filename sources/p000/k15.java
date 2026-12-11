package p000;

import java.util.TimeZone;
import java.util.concurrent.ThreadFactory;
import okhttp3.internal._UtilJvmKt;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class k15 implements ThreadFactory {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f8857a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ boolean f8858b;

    public /* synthetic */ k15(String str, boolean z) {
        this.f8857a = str;
        this.f8858b = z;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        TimeZone timeZone = _UtilJvmKt.f12194a;
        Thread thread = new Thread(runnable, this.f8857a);
        thread.setDaemon(this.f8858b);
        return thread;
    }
}
