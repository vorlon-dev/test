package p000;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import kotlin.Result;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class tw2 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC2810sv f16535a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ ListenableFuture f16536b;

    public tw2(InterfaceC2810sv interfaceC2810sv, ListenableFuture listenableFuture) {
        this.f16535a = interfaceC2810sv;
        this.f16536b = listenableFuture;
    }

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC2810sv interfaceC2810sv = this.f16535a;
        try {
            interfaceC2810sv.resumeWith(Result.m12273constructorimpl(this.f16536b.get()));
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                cause = th;
            }
            if (th instanceof CancellationException) {
                interfaceC2810sv.cancel(cause);
            } else {
                interfaceC2810sv.resumeWith(Result.m12273constructorimpl(new Result.Failure(cause)));
            }
        }
    }
}
