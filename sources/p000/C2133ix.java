package p000;

import java.util.Arrays;

/* JADX INFO: renamed from: ix */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2133ix extends pf3 {

    /* JADX INFO: renamed from: a */
    public char[] f7580a;

    /* JADX INFO: renamed from: b */
    public int f7581b;

    @Override // p000.pf3
    /* JADX INFO: renamed from: a */
    public final Object mo1313a() {
        return Arrays.copyOf(this.f7580a, this.f7581b);
    }

    @Override // p000.pf3
    /* JADX INFO: renamed from: b */
    public final void mo1314b(int i) {
        char[] cArr = this.f7580a;
        if (cArr.length < i) {
            int length = cArr.length * 2;
            if (i < length) {
                i = length;
            }
            this.f7580a = Arrays.copyOf(cArr, i);
        }
    }

    @Override // p000.pf3
    /* JADX INFO: renamed from: d */
    public final int mo1315d() {
        return this.f7581b;
    }
}
