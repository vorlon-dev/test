package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class t16 extends k26 {

    /* JADX INFO: renamed from: e */
    public volatile boolean f15803e;

    /* JADX INFO: renamed from: f */
    public final boolean f15804f;

    public t16(String str, a70 a70Var, boolean z) {
        super(str, a70Var);
        this.f15804f = z;
    }

    @Override // p000.k26
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo3286a() {
        return Boolean.valueOf(this.f15804f);
    }

    @Override // p000.k26
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object mo3287b(String str) {
        return Boolean.valueOf(Boolean.parseBoolean(str));
    }

    @Override // p000.k26
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object mo3288c(Object obj) {
        return (Boolean) obj;
    }

    @Override // p000.k26
    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object mo3289d() {
        return Boolean.valueOf(this.f15803e);
    }

    @Override // p000.k26
    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void mo3290e(Object obj) {
        this.f15803e = ((Boolean) obj).booleanValue();
    }
}
