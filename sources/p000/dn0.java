package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class dn0 implements fp1 {
    @Override // p000.fp1
    public final void start() {
        ce3 ce3Var;
        b43.f1297a.getClass();
        synchronized (b43.f1301e) {
            b43.f1302f = true;
            ce3Var = b43.f1303g;
            b43.f1303g = null;
        }
        if (ce3Var != null) {
            try {
                StringBuilder sb = new StringBuilder();
                sb.append(ce3Var.f2211b);
                sb.append("; pools=");
                sb.append(ce3Var.f2210a instanceof y52 ? "lazy" : "bootstrap");
                String strConcat = "OneSignalDispatchers: sdk_dispatcher_bootstrap ".concat(sb.toString());
                Throwable th = ce3Var.f2213d;
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.WARN, strConcat, th);
            } catch (RuntimeException unused) {
            }
        }
    }
}
