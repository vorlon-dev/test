package p000;

/* JADX INFO: renamed from: oz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2634oz {
    public abstract void cancel(String str, Throwable th);

    public C3045yf getAttributes() {
        return C3045yf.f19635b;
    }

    public abstract void halfClose();

    public boolean isReady() {
        return !(this instanceof g00);
    }

    public abstract void request(int i);

    public abstract void sendMessage(Object obj);

    public abstract void start(AbstractC2583nz abstractC2583nz, fl2 fl2Var);

    public void setMessageCompression(boolean z) {
    }
}
