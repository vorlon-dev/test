package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class co0 extends pf3 {

    /* JADX INFO: renamed from: a */
    public double[] f2371a;

    /* JADX INFO: renamed from: b */
    public int f2372b;

    @Override // p000.pf3
    /* JADX INFO: renamed from: a */
    public final Object mo1313a() {
        return Arrays.copyOf(this.f2371a, this.f2372b);
    }

    @Override // p000.pf3
    /* JADX INFO: renamed from: b */
    public final void mo1314b(int i) {
        double[] dArr = this.f2371a;
        if (dArr.length < i) {
            int length = dArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.f2371a = Arrays.copyOf(dArr, i);
        }
    }

    @Override // p000.pf3
    /* JADX INFO: renamed from: d */
    public final int mo1315d() {
        return this.f2372b;
    }
}
