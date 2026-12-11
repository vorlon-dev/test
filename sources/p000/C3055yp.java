package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: yp */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3055yp extends pf3 {

    /* JADX INFO: renamed from: a */
    public boolean[] f19900a;

    /* JADX INFO: renamed from: b */
    public int f19901b;

    @Override // p000.pf3
    /* JADX INFO: renamed from: a */
    public final Object mo1313a() {
        return Arrays.copyOf(this.f19900a, this.f19901b);
    }

    @Override // p000.pf3
    /* JADX INFO: renamed from: b */
    public final void mo1314b(int i) {
        boolean[] zArr = this.f19900a;
        if (zArr.length < i) {
            int length = zArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.f19900a = Arrays.copyOf(zArr, i);
        }
    }

    @Override // p000.pf3
    /* JADX INFO: renamed from: d */
    public final int mo1315d() {
        return this.f19901b;
    }
}
