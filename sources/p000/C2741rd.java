package p000;

/* JADX INFO: renamed from: rd */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2741rd implements CharSequence {

    /* JADX INFO: renamed from: a */
    public final char[] f14696a;

    /* JADX INFO: renamed from: b */
    public int f14697b;

    public C2741rd(char[] cArr) {
        this.f14696a = cArr;
        this.f14697b = cArr.length;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i) {
        return this.f14696a[i];
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f14697b;
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i, int i2) {
        return v74.m10594H0(this.f14696a, i, Math.min(i2, this.f14697b));
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        int i = this.f14697b;
        return v74.m10594H0(this.f14696a, 0, Math.min(i, i));
    }
}
