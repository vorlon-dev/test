package p000;

/* JADX INFO: renamed from: kv */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2436kv extends AbstractC1505h2 {

    /* JADX INFO: renamed from: w */
    public final /* synthetic */ C2488lv f9472w;

    public C2436kv(C2488lv c2488lv) {
        this.f9472w = c2488lv;
    }

    @Override // p000.AbstractC1505h2
    /* JADX INFO: renamed from: h */
    public final String mo4404h() {
        C2387jv c2387jv = (C2387jv) this.f9472w.f10198a.get();
        if (c2387jv == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + c2387jv.f8737a + "]";
    }
}
