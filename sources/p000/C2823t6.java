package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: t6 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class C2823t6 extends AbstractC2580nw implements InterfaceC2862u6 {
    @Override // p000.c22
    /* JADX INFO: renamed from: E */
    public final void mo1775E(Throwable th) {
        CancellationException cancellationExceptionM11772a = null;
        if (th != null) {
            cancellationExceptionM11772a = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionM11772a == null) {
                cancellationExceptionM11772a = AbstractC3062yw.m11772a(getClass().getSimpleName().concat(" was cancelled"), th);
            }
        }
        this.f11421d.cancel(cancellationExceptionM11772a);
    }

    @Override // p000.c22
    /* JADX INFO: renamed from: u */
    public final boolean mo1797u(Throwable th) {
        pd6.m8885y(this.f17379c, th);
        return true;
    }
}
