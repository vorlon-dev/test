package p000;

import java.security.GeneralSecurityException;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class y36 {

    /* JADX INFO: renamed from: b */
    public static final y36 f19368b;

    /* JADX INFO: renamed from: a */
    public final AtomicReference f19369a = new AtomicReference(new i56(new by3(20)));

    static {
        try {
            y36 y36Var = new y36();
            y36Var.m11483d(new u26(a36.class, new s06(1)));
            y36Var.m11485f(new k46(h36.class, new t06(1)));
            f19368b = y36Var;
        } catch (Exception e) {
            a34.m143q(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public final jf4 m11480a(um5 um5Var) throws GeneralSecurityException {
        HashMap map = ((i56) this.f19369a.get()).f6978c;
        if (map.containsKey(um5Var.getClass())) {
            return ((k46) map.get(um5Var.getClass())).f8947b.mo1601f(um5Var);
        }
        throw new GeneralSecurityException(n32.m7633i("No Key Format serializer for ", String.valueOf(um5Var.getClass()), " available"));
    }

    /* JADX INFO: renamed from: b */
    public final um5 m11481b(jf4 jf4Var) throws GeneralSecurityException {
        i56 i56Var = (i56) this.f19369a.get();
        i56Var.getClass();
        String str = (String) jf4Var.f8404c;
        HashMap map = i56Var.f6979d;
        if (map.containsKey(str)) {
            return ((g46) map.get(str)).f5610b.mo1599c(jf4Var);
        }
        throw new GeneralSecurityException(n32.m7633i("No Parameters Parser for requested key type ", str, " available"));
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m11482c(n26 n26Var) {
        by3 by3Var = new by3((i56) this.f19369a.get());
        String str = n26Var.f10943a;
        HashMap map = (HashMap) by3Var.f1864b;
        if (map.containsKey(str)) {
            n26 n26Var2 = (n26) map.get(str);
            if (!n26Var2.equals(n26Var) || n26Var != n26Var2) {
                throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(str));
            }
        } else {
            map.put(str, n26Var);
        }
        this.f19369a.set(new i56(by3Var));
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m11483d(u26 u26Var) {
        by3 by3Var = new by3((i56) this.f19369a.get());
        HashMap map = (HashMap) by3Var.f1863a;
        Class cls = u26Var.f16687a;
        if (map.containsKey(cls)) {
            u26 u26Var2 = (u26) map.get(cls);
            if (!u26Var2.equals(u26Var) || u26Var != u26Var2) {
                throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(String.valueOf(cls)));
            }
        } else {
            map.put(cls, u26Var);
        }
        this.f19369a.set(new i56(by3Var));
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m11484e(g46 g46Var) {
        by3 by3Var = new by3((i56) this.f19369a.get());
        String str = g46Var.f5609a;
        HashMap map = (HashMap) by3Var.f1866d;
        if (map.containsKey(str)) {
            g46 g46Var2 = (g46) map.get(str);
            if (!g46Var2.equals(g46Var) || g46Var != g46Var2) {
                throw new GeneralSecurityException("Attempt to register non-equal parser for already existing object of type: ".concat(str));
            }
        } else {
            map.put(str, g46Var);
        }
        this.f19369a.set(new i56(by3Var));
    }

    /* JADX INFO: renamed from: f */
    public final synchronized void m11485f(k46 k46Var) {
        by3 by3Var = new by3((i56) this.f19369a.get());
        HashMap map = (HashMap) by3Var.f1865c;
        Class cls = k46Var.f8946a;
        if (map.containsKey(cls)) {
            k46 k46Var2 = (k46) map.get(cls);
            if (!k46Var2.equals(k46Var) || k46Var != k46Var2) {
                throw new GeneralSecurityException("Attempt to register non-equal serializer for already existing object of type: ".concat(String.valueOf(cls)));
            }
        } else {
            map.put(cls, k46Var);
        }
        this.f19369a.set(new i56(by3Var));
    }
}
