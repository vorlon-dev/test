package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vv0 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public static final vv0 f17880a = new vv0();

    public vv0() {
        super(1);
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        th.getClass();
        Throwable cause = th.getCause();
        if (cause == null || cause == th) {
            return null;
        }
        return cause;
    }
}
