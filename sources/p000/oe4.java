package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class oe4 extends pe4 {
    @Override // p000.pe4
    /* JADX INFO: renamed from: a */
    public final void mo8113a(String str, Object... objArr) {
        for (pe4 pe4Var : qe4.f14118c) {
            pe4Var.mo8113a(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // p000.pe4
    /* JADX INFO: renamed from: b */
    public final void mo8114b(Exception exc, String str, Object... objArr) {
        for (pe4 pe4Var : qe4.f14118c) {
            pe4Var.mo8114b(exc, str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // p000.pe4
    /* JADX INFO: renamed from: d */
    public final void mo7724d(int i, String str, String str2) {
        throw new AssertionError();
    }

    @Override // p000.pe4
    /* JADX INFO: renamed from: f */
    public final void mo8115f(String str, Object... objArr) {
        for (pe4 pe4Var : qe4.f14118c) {
            pe4Var.mo8115f(str, Arrays.copyOf(objArr, objArr.length));
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m8116g(String str) {
        pe4[] pe4VarArr = qe4.f14118c;
        int length = pe4VarArr.length;
        int i = 0;
        while (i < length) {
            pe4 pe4Var = pe4VarArr[i];
            i++;
            pe4Var.f13390a.set(str);
        }
    }
}
