package p000;

/* JADX INFO: renamed from: vx */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2936vx extends AbstractC2894ux {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f17929a;

    /* JADX INFO: renamed from: b */
    public final char f17930b;

    public /* synthetic */ C2936vx(char c, int i) {
        this.f17929a = i;
        this.f17930b = c;
    }

    @Override // p000.AbstractC0450ay
    /* JADX INFO: renamed from: c */
    public final boolean mo1288c(char c) {
        switch (this.f17929a) {
            case 0:
                return c == this.f17930b;
            default:
                return c != this.f17930b;
        }
    }

    @Override // p000.AbstractC2894ux, p000.AbstractC0450ay
    /* JADX INFO: renamed from: d */
    public final AbstractC0450ay mo1289d() {
        switch (this.f17929a) {
            case 0:
                return new C2936vx(this.f17930b, 1);
            default:
                return new C2936vx(this.f17930b, 0);
        }
    }

    public final String toString() {
        int i = this.f17929a;
        char c = this.f17930b;
        switch (i) {
            case 0:
                return "CharMatcher.is('" + AbstractC0450ay.m1286a(c) + "')";
            default:
                return "CharMatcher.isNot('" + AbstractC0450ay.m1286a(c) + "')";
        }
    }
}
