package p000;

import java.security.GeneralSecurityException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class j26 {

    /* JADX INFO: renamed from: c */
    public static final Logger f8131c = Logger.getLogger(j26.class.getName());

    /* JADX INFO: renamed from: d */
    public static final j26 f8132d;

    /* JADX INFO: renamed from: a */
    public ConcurrentHashMap f8133a;

    /* JADX INFO: renamed from: b */
    public ConcurrentHashMap f8134b;

    static {
        j26 j26Var = new j26();
        j26Var.f8133a = new ConcurrentHashMap();
        j26Var.f8134b = new ConcurrentHashMap();
        f8132d = j26Var;
    }

    /* JADX INFO: renamed from: a */
    public final w26 m6234a(Class cls, String str) throws GeneralSecurityException {
        w26 w26VarM6238e = m6238e(str);
        if (w26VarM6238e.f18040b.equals(cls)) {
            return w26VarM6238e;
        }
        String name = cls.getName();
        String strValueOf = String.valueOf(w26VarM6238e.getClass());
        String strValueOf2 = String.valueOf(w26VarM6238e.f18040b);
        StringBuilder sbM10666s = vc4.m10666s("Primitive type ", name, " not supported by key manager of type ", strValueOf, ", which only supports: ");
        sbM10666s.append(strValueOf2);
        throw new GeneralSecurityException(sbM10666s.toString());
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m6235b(w26 w26Var, int i, boolean z) {
        try {
            if (!(i != 1 ? vc4.m10650c(i) : vc4.m10652e(i))) {
                throw new GeneralSecurityException("Cannot register key manager: FIPS compatibility insufficient");
            }
            m6237d(w26Var, z);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m6236c(w26 w26Var, boolean z) {
        m6235b(w26Var, 1, z);
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m6237d(w26 w26Var, boolean z) {
        try {
            String str = w26Var.f18039a;
            if (z && this.f8134b.containsKey(str) && !((Boolean) this.f8134b.get(str)).booleanValue()) {
                throw new GeneralSecurityException("New keys are already disallowed for key type ".concat(str));
            }
            w26 w26Var2 = (w26) this.f8133a.get(str);
            if (w26Var2 != null && !w26Var2.getClass().equals(w26Var.getClass())) {
                f8131c.logp(Level.WARNING, "com.google.crypto.tink.internal.KeyManagerRegistry", "insertKeyManager", "Attempted overwrite of a registered key manager for key type ".concat(str));
                throw new GeneralSecurityException("typeUrl (" + str + ") is already registered with " + w26Var2.getClass().getName() + ", cannot be re-registered with " + w26Var.getClass().getName());
            }
            this.f8133a.putIfAbsent(str, w26Var);
            this.f8134b.put(str, Boolean.valueOf(z));
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized w26 m6238e(String str) {
        if (!this.f8133a.containsKey(str)) {
            throw new GeneralSecurityException("No key manager found for key type " + str + ", see https://developers.google.com/tink/faq/registration_errors");
        }
        return (w26) this.f8133a.get(str);
    }
}
