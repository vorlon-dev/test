package io.ktor.client.engine;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import p000.f12;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class UtilsKt$attachToUserJob$cleanupHandler$1 implements n91 {
    final /* synthetic */ f12 $callJob;

    public UtilsKt$attachToUserJob$cleanupHandler$1(f12 f12Var) {
        this.$callJob = f12Var;
    }

    public final void invoke(Throwable th) {
        if (th == null) {
            return;
        }
        this.$callJob.cancel(new CancellationException(th.getMessage()));
    }

    @Override // p000.n91
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.INSTANCE;
    }
}
