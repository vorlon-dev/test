package p000;

import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public class l80 {

    /* JADX INFO: renamed from: a */
    public static final Logger f9723a = Logger.getLogger(l80.class.getName());

    /* JADX INFO: renamed from: b */
    public static final l80 f9724b = new l80();

    /* JADX INFO: renamed from: b */
    public static l80 m7109b() {
        ((bd4) d80.f3502a).getClass();
        l80 l80Var = (l80) bd4.f1462b.get();
        l80 l80Var2 = f9724b;
        if (l80Var == null) {
            l80Var = l80Var2;
        }
        return l80Var == null ? l80Var2 : l80Var;
    }

    /* JADX INFO: renamed from: a */
    public final l80 m7110a() {
        ((bd4) d80.f3502a).getClass();
        ThreadLocal threadLocal = bd4.f1462b;
        l80 l80Var = (l80) threadLocal.get();
        l80 l80Var2 = f9724b;
        if (l80Var == null) {
            l80Var = l80Var2;
        }
        threadLocal.set(this);
        return l80Var == null ? l80Var2 : l80Var;
    }

    /* JADX INFO: renamed from: c */
    public final void m7111c(l80 l80Var) {
        if (l80Var == null) {
            C0522cg.m1954n("toAttach");
            return;
        }
        bd4 bd4Var = (bd4) d80.f3502a;
        ThreadLocal threadLocal = bd4.f1462b;
        bd4Var.getClass();
        l80 l80Var2 = (l80) threadLocal.get();
        l80 l80Var3 = f9724b;
        if (l80Var2 == null) {
            l80Var2 = l80Var3;
        }
        if (l80Var2 != this) {
            bd4.f1461a.log(Level.SEVERE, "Context was not attached when detaching", new Throwable().fillInStackTrace());
        }
        if (l80Var != l80Var3) {
            threadLocal.set(l80Var);
        } else {
            threadLocal.set(null);
        }
    }
}
