package p000;

import com.google.common.util.concurrent.ListenableFuture;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ua1 extends AbstractC2503m0 implements Runnable {

    /* JADX INFO: renamed from: w */
    public ListenableFuture f16858w;

    @Override // p000.AbstractC2856u0
    /* JADX INFO: renamed from: c */
    public final void mo6375c() {
        this.f16858w = null;
    }

    @Override // p000.AbstractC2856u0
    /* JADX INFO: renamed from: j */
    public final String mo6376j() {
        ListenableFuture listenableFuture = this.f16858w;
        if (listenableFuture == null) {
            return null;
        }
        return "delegate=[" + listenableFuture + "]";
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.f16858w;
        if (listenableFuture != null) {
            m10225n(listenableFuture);
        }
    }
}
