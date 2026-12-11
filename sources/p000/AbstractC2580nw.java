package p000;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* JADX INFO: renamed from: nw */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2580nw extends AbstractC2897v implements InterfaceC2437kw {

    /* JADX INFO: renamed from: d */
    public final C2972ws f11421d;

    public AbstractC2580nw(fa0 fa0Var, C2972ws c2972ws, boolean z, boolean z2) {
        super(fa0Var, z, z2);
        this.f11421d = c2972ws;
    }

    @Override // p000.pl3
    /* JADX INFO: renamed from: b */
    public final Object mo7874b() {
        return this.f11421d.mo7874b();
    }

    @Override // p000.c22, p000.f12
    public final void cancel(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new g12(mo1787k(), null, this);
        }
        mo1785i(cancellationException);
    }

    @Override // p000.nw3
    public boolean close(Throwable th) {
        return this.f11421d.m11067f(th, false);
    }

    @Override // p000.c22
    /* JADX INFO: renamed from: i */
    public final void mo1785i(CancellationException cancellationException) {
        CancellationException cancellationExceptionM1772L = c22.m1772L(this, cancellationException);
        this.f11421d.m11067f(cancellationExceptionM1772L, true);
        m1784h(cancellationExceptionM1772L);
    }

    @Override // p000.nw3
    public final void invokeOnClose(n91 n91Var) {
        this.f11421d.invokeOnClose(n91Var);
    }

    @Override // p000.nw3
    public final boolean isClosedForSend() {
        return this.f11421d.isClosedForSend();
    }

    @Override // p000.pl3
    public final C2930vs iterator() {
        C2972ws c2972ws = this.f11421d;
        c2972ws.getClass();
        return new C2930vs(c2972ws);
    }

    @Override // p000.pl3
    public final Object receive(Continuation continuation) {
        return this.f11421d.receive(continuation);
    }

    @Override // p000.nw3
    public Object send(Object obj, Continuation continuation) {
        return this.f11421d.send(obj, continuation);
    }

    @Override // p000.nw3
    /* JADX INFO: renamed from: trySend-JP2dKIU */
    public Object mo12216trySendJP2dKIU(Object obj) {
        return this.f11421d.mo12216trySendJP2dKIU(obj);
    }
}
