package p000;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class o60 {

    /* JADX INFO: renamed from: a */
    public boolean f11632a;

    /* JADX INFO: renamed from: b */
    public boolean f11633b;

    /* JADX INFO: renamed from: c */
    public Object f11634c;

    /* JADX INFO: renamed from: d */
    public Serializable f11635d;

    /* JADX WARN: Type inference failed for: r0v2, types: [java.io.Serializable, java.lang.String[]] */
    public o60(p60 p60Var) {
        this.f11632a = p60Var.f13176a;
        this.f11634c = p60Var.f13177b;
        this.f11635d = p60Var.f13178c;
        this.f11633b = p60Var.f13179d;
    }

    /* JADX INFO: renamed from: a */
    public void m7964a(EnumC2852ty... enumC2852tyArr) {
        if (!this.f11632a) {
            C0522cg.m1953m("no cipher suites for cleartext connections");
            return;
        }
        String[] strArr = new String[enumC2852tyArr.length];
        for (int i = 0; i < enumC2852tyArr.length; i++) {
            strArr[i] = enumC2852tyArr[i].f16597a;
        }
        this.f11634c = strArr;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [java.io.Serializable, java.lang.String[]] */
    /* JADX INFO: renamed from: b */
    public void m7965b(mf4... mf4VarArr) {
        if (!this.f11632a) {
            C0522cg.m1953m("no TLS versions for cleartext connections");
            return;
        }
        if (mf4VarArr.length == 0) {
            C0522cg.m1952l("At least one TlsVersion is required");
            return;
        }
        ?? r0 = new String[mf4VarArr.length];
        for (int i = 0; i < mf4VarArr.length; i++) {
            r0[i] = mf4VarArr[i].f10553a;
        }
        this.f11635d = r0;
    }
}
