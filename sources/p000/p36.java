package p000;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p36 {

    /* JADX INFO: renamed from: b */
    public static final p36 f13117b;

    /* JADX INFO: renamed from: a */
    public final HashMap f13118a = new HashMap();

    static {
        no5 no5Var = new no5(12);
        p36 p36Var = new p36();
        try {
            p36Var.m8732b(no5Var, h36.class);
            f13117b = p36Var;
        } catch (GeneralSecurityException e) {
            qg1.m9203k("unexpected error.", e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final dc0 m8731a(um5 um5Var, Integer num) {
        dc0 dc0VarM7807a;
        synchronized (this) {
            no5 no5Var = (no5) this.f13118a.get(um5Var.getClass());
            if (no5Var == null) {
                throw new GeneralSecurityException("Cannot create a new key for parameters " + String.valueOf(um5Var) + ": no key creator for this class was registered.");
            }
            dc0VarM7807a = no5Var.m7807a(um5Var, num);
        }
        return dc0VarM7807a;
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m8732b(no5 no5Var, Class cls) {
        try {
            no5 no5Var2 = (no5) this.f13118a.get(cls);
            if (no5Var2 != null && !no5Var2.equals(no5Var)) {
                throw new GeneralSecurityException("Different key creator for parameters class " + String.valueOf(cls) + " already inserted");
            }
            this.f13118a.put(cls, no5Var);
        } catch (Throwable th) {
            throw th;
        }
    }
}
