package p000;

import java.security.GeneralSecurityException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class i56 implements bn5 {

    /* JADX INFO: renamed from: a */
    public final HashMap f6976a;

    /* JADX INFO: renamed from: b */
    public final HashMap f6977b;

    /* JADX INFO: renamed from: c */
    public final HashMap f6978c;

    /* JADX INFO: renamed from: d */
    public final HashMap f6979d;

    public i56(by3 by3Var) {
        this.f6976a = new HashMap((HashMap) by3Var.f1863a);
        this.f6977b = new HashMap((HashMap) by3Var.f1864b);
        this.f6978c = new HashMap((HashMap) by3Var.f1865c);
        this.f6979d = new HashMap((HashMap) by3Var.f1866d);
    }

    @Override // p000.bn5
    /* JADX INFO: renamed from: b */
    public final w92 mo1585b(dc0 dc0Var) {
        Class<?> cls = dc0Var.getClass();
        HashMap map = this.f6976a;
        if (map.containsKey(cls)) {
            return ((u26) map.get(dc0Var.getClass())).f16688b.mo1598b(dc0Var);
        }
        throw new GeneralSecurityException(n32.m7633i("No Key serializer for ", String.valueOf(dc0Var.getClass()), " available"));
    }

    @Override // p000.bn5
    /* JADX INFO: renamed from: d */
    public final dc0 mo1586d(w92 w92Var) {
        String str = (String) w92Var.f18165b;
        HashMap map = this.f6977b;
        if (map.containsKey(str)) {
            return ((n26) map.get(str)).f10944b.mo1600d(w92Var);
        }
        throw new GeneralSecurityException(n32.m7633i("No Key Parser for requested key type ", str, " available"));
    }
}
