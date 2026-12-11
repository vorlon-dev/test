package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class x51 extends AbstractC2634oz {
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String toString() {
        u11 u11VarM9565A = rl5.m9565A(this);
        u11VarM9565A.m10230b(delegate(), "delegate");
        return u11VarM9565A.toString();
    }

    @Override // p000.AbstractC2634oz
    public void cancel(String str, Throwable th) {
        delegate().cancel(str, th);
    }

    public abstract AbstractC2634oz delegate();

    @Override // p000.AbstractC2634oz
    public C3045yf getAttributes() {
        return delegate().getAttributes();
    }

    @Override // p000.AbstractC2634oz
    public void halfClose() {
        delegate().halfClose();
    }

    @Override // p000.AbstractC2634oz
    public boolean isReady() {
        return delegate().isReady();
    }

    @Override // p000.AbstractC2634oz
    public void request(int i) {
        delegate().request(i);
    }

    @Override // p000.AbstractC2634oz
    public void sendMessage(Object obj) {
        delegate().sendMessage(obj);
    }

    @Override // p000.AbstractC2634oz
    public void setMessageCompression(boolean z) {
        delegate().setMessageCompression(z);
    }

    @Override // p000.AbstractC2634oz
    public void start(AbstractC2583nz abstractC2583nz, fl2 fl2Var) {
        delegate().start(abstractC2583nz, fl2Var);
    }
}
