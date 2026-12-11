package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class za0 extends o52 implements n91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ eb0 f20397a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ long f20398b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public za0(eb0 eb0Var, long j) {
        super(1);
        this.f20397a = eb0Var;
        this.f20398b = j;
    }

    @Override // p000.n91
    public final Object invoke(Object obj) {
        ya0 ya0Var = (ya0) obj;
        ya0Var.getClass();
        db0.f3562a.getClass();
        Long lM2949a = db0.m2949a(ya0Var, this.f20397a);
        return "name=" + ya0Var.f19547a + " bytes=" + ya0Var.f19549c + " ageMs=" + (lM2949a != null ? Long.valueOf(this.f20398b - lM2949a.longValue()) : "unknown");
    }
}
