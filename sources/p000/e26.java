package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class e26 extends k26 {

    /* JADX INFO: renamed from: e */
    public volatile long f4050e;

    /* JADX INFO: renamed from: f */
    public final long f4051f;

    public e26(String str, a70 a70Var, long j) {
        super(str, a70Var);
        this.f4051f = j;
    }

    @Override // p000.k26
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Object mo3286a() {
        return Long.valueOf(this.f4051f);
    }

    @Override // p000.k26
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object mo3287b(String str) {
        return Long.valueOf(Long.parseLong(str));
    }

    @Override // p000.k26
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ Object mo3288c(Object obj) {
        return (Long) obj;
    }

    @Override // p000.k26
    /* JADX INFO: renamed from: d */
    public final /* synthetic */ Object mo3289d() {
        return Long.valueOf(this.f4050e);
    }

    @Override // p000.k26
    /* JADX INFO: renamed from: e */
    public final /* synthetic */ void mo3290e(Object obj) {
        this.f4050e = ((Long) obj).longValue();
    }
}
