package p000;

import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ql4 extends v31 implements RunnableFuture {

    /* JADX INFO: renamed from: x */
    public volatile mz1 f14238x;

    public ql4(Callable callable) {
        this.f14238x = new pl4(this, callable);
    }

    @Override // p000.AbstractC2856u0
    /* JADX INFO: renamed from: c */
    public final void mo6375c() {
        mz1 mz1Var;
        if (m10227p() && (mz1Var = this.f14238x) != null) {
            mz1Var.m7600c();
        }
        this.f14238x = null;
    }

    @Override // p000.AbstractC2856u0
    /* JADX INFO: renamed from: j */
    public final String mo6376j() {
        mz1 mz1Var = this.f14238x;
        if (mz1Var == null) {
            return super.mo6376j();
        }
        return "task=[" + mz1Var + "]";
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public final void run() {
        mz1 mz1Var = this.f14238x;
        if (mz1Var != null) {
            mz1Var.run();
        }
        this.f14238x = null;
    }
}
