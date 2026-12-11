package p000;

import kotlinx.serialization.builtins.BuiltinSerializersKt;

/* JADX INFO: renamed from: mx */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2541mx extends rf3 {

    /* JADX INFO: renamed from: c */
    public static final C2541mx f10853c = new C2541mx(BuiltinSerializersKt.serializer(C2632ox.f12986a));

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: d */
    public final int mo337d(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        return cArr.length;
    }

    @Override // p000.e10, p000.AbstractC2855u
    /* JADX INFO: renamed from: f */
    public final void mo1452f(p50 p50Var, int i, Object obj) {
        C2133ix c2133ix = (C2133ix) obj;
        c2133ix.getClass();
        char cMo3018e = p50Var.mo3018e(this.f14730b, i);
        c2133ix.mo1314b(c2133ix.mo1315d() + 1);
        char[] cArr = c2133ix.f7580a;
        int i2 = c2133ix.f7581b;
        c2133ix.f7581b = i2 + 1;
        cArr[i2] = cMo3018e;
    }

    @Override // p000.AbstractC2855u
    /* JADX INFO: renamed from: g */
    public final Object mo338g(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        C2133ix c2133ix = new C2133ix();
        c2133ix.f7580a = cArr;
        c2133ix.f7581b = cArr.length;
        c2133ix.mo1314b(10);
        return c2133ix;
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: j */
    public final Object mo1805j() {
        return new char[0];
    }

    @Override // p000.rf3
    /* JADX INFO: renamed from: k */
    public final void mo1806k(q50 q50Var, Object obj, int i) {
        char[] cArr = (char[]) obj;
        q50Var.getClass();
        cArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            char c = cArr[i2];
            y64 y64Var = (y64) q50Var;
            qf3 qf3Var = this.f14730b;
            qf3Var.getClass();
            y64Var.m11497u(qf3Var, i2);
            y64Var.mo10118p(c);
        }
    }
}
