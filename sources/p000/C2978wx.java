package p000;

/* JADX INFO: renamed from: wx */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2978wx extends AbstractC2894ux {

    /* JADX INFO: renamed from: a */
    public final char f18584a;

    /* JADX INFO: renamed from: b */
    public final char f18585b;

    public C2978wx(char c, char c2) {
        this.f18584a = c;
        this.f18585b = c2;
    }

    @Override // p000.AbstractC0450ay
    /* JADX INFO: renamed from: c */
    public final boolean mo1288c(char c) {
        return c == this.f18584a || c == this.f18585b;
    }

    public final String toString() {
        return "CharMatcher.anyOf(\"" + AbstractC0450ay.m1286a(this.f18584a) + AbstractC0450ay.m1286a(this.f18585b) + "\")";
    }
}
