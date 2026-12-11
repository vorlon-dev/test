package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class s23 {

    /* JADX INFO: renamed from: a */
    public final C2714qs f15140a;

    /* JADX INFO: renamed from: b */
    public int f15141b;

    /* JADX INFO: renamed from: c */
    public int f15142c;

    public s23(C2714qs c2714qs, int i) {
        this.f15140a = c2714qs;
        this.f15141b = i;
    }

    /* JADX INFO: renamed from: a */
    public final void m9729a(byte[] bArr, int i, int i2) {
        this.f15140a.write(bArr, i, i2);
        this.f15141b -= i2;
        this.f15142c += i2;
    }
}
