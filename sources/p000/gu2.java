package p000;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gu2 extends AbstractC2939w implements f12 {

    /* JADX INFO: renamed from: a */
    public static final gu2 f6141a = new gu2(xp0.f19105d);

    @Override // p000.f12
    public final InterfaceC2721qy attachChild(InterfaceC2813sy interfaceC2813sy) {
        return hu2.f6807a;
    }

    @Override // p000.f12
    public final CancellationException getCancellationException() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // p000.f12
    public final qw3 getChildren() {
        return or0.f12860a;
    }

    @Override // p000.f12
    public final on0 invokeOnCompletion(n91 n91Var) {
        return hu2.f6807a;
    }

    @Override // p000.f12
    public final boolean isActive() {
        return true;
    }

    @Override // p000.f12
    public final boolean isCancelled() {
        return false;
    }

    @Override // p000.f12
    public final boolean isCompleted() {
        return false;
    }

    @Override // p000.f12
    public final Object join(Continuation continuation) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // p000.f12
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // p000.f12
    public final on0 invokeOnCompletion(boolean z, boolean z2, n91 n91Var) {
        return hu2.f6807a;
    }

    @Override // p000.f12
    public final void cancel(CancellationException cancellationException) {
    }
}
