package p000;

/* JADX INFO: renamed from: sx */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2812sx extends AbstractC3019xx {

    /* JADX INFO: renamed from: c */
    public static final C2812sx f15732c = new C2812sx("CharMatcher.any()", 0);

    /* JADX INFO: renamed from: d */
    public static final C2812sx f15733d = new C2812sx("CharMatcher.ascii()", 1);

    /* JADX INFO: renamed from: e */
    public static final C2812sx f15734e = new C2812sx("CharMatcher.javaIsoControl()", 2);

    /* JADX INFO: renamed from: f */
    public static final C2812sx f15735f = new C2812sx("CharMatcher.none()", 3);

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f15736b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2812sx(String str, int i) {
        super(str);
        this.f15736b = i;
    }

    @Override // p000.AbstractC0450ay
    /* JADX INFO: renamed from: c */
    public final boolean mo1288c(char c) {
        switch (this.f15736b) {
            case 0:
                return true;
            case 1:
                return c <= 127;
            case 2:
                return c <= 31 || (c >= 127 && c <= 159);
            default:
                return false;
        }
    }

    @Override // p000.AbstractC2894ux, p000.AbstractC0450ay
    /* JADX INFO: renamed from: d */
    public AbstractC0450ay mo1289d() {
        switch (this.f15736b) {
            case 0:
                return f15735f;
            case 3:
                return f15732c;
            default:
                return super.mo1289d();
        }
    }
}
