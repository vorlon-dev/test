package p000;

/* JADX INFO: renamed from: rx */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2768rx extends AbstractC0450ay {

    /* JADX INFO: renamed from: a */
    public final AbstractC0450ay f15062a;

    /* JADX INFO: renamed from: b */
    public final AbstractC0450ay f15063b;

    public C2768rx(AbstractC0450ay abstractC0450ay, AbstractC0450ay abstractC0450ay2) {
        abstractC0450ay.getClass();
        this.f15062a = abstractC0450ay;
        abstractC0450ay2.getClass();
        this.f15063b = abstractC0450ay2;
    }

    @Override // p000.je3
    public final boolean apply(Object obj) {
        return mo1288c(((Character) obj).charValue());
    }

    @Override // p000.AbstractC0450ay
    /* JADX INFO: renamed from: c */
    public final boolean mo1288c(char c) {
        return this.f15062a.mo1288c(c) && this.f15063b.mo1288c(c);
    }

    public final String toString() {
        return "CharMatcher.and(" + this.f15062a + ", " + this.f15063b + ")";
    }
}
