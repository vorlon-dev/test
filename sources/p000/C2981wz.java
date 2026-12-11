package p000;

/* JADX INFO: renamed from: wz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2981wz implements w64 {

    /* JADX INFO: renamed from: a */
    public final AbstractC2634oz f18610a;

    /* JADX INFO: renamed from: b */
    public final boolean f18611b;

    /* JADX INFO: renamed from: c */
    public boolean f18612c = false;

    /* JADX INFO: renamed from: d */
    public boolean f18613d = false;

    public C2981wz(AbstractC2634oz abstractC2634oz, boolean z) {
        this.f18610a = abstractC2634oz;
        this.f18611b = z;
    }

    @Override // p000.w64
    /* JADX INFO: renamed from: o */
    public final void mo6392o(m64 m64Var) {
        this.f18610a.cancel("Cancelled by client with StreamObserver.onError()", m64Var);
        this.f18612c = true;
    }

    @Override // p000.w64
    public final void onNext(Object obj) {
        jd1.m6401A(!this.f18612c, "Stream was terminated by error, no further calls are allowed");
        jd1.m6401A(!this.f18613d, "Stream is already completed, no further calls are allowed");
        this.f18610a.sendMessage(obj);
    }

    @Override // p000.w64
    /* JADX INFO: renamed from: t */
    public final void mo6396t() {
        this.f18610a.halfClose();
        this.f18613d = true;
    }
}
