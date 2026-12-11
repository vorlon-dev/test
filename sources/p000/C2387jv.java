package p000;

/* JADX INFO: renamed from: jv */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2387jv {

    /* JADX INFO: renamed from: a */
    public Object f8737a;

    /* JADX INFO: renamed from: b */
    public C2488lv f8738b;

    /* JADX INFO: renamed from: c */
    public uo3 f8739c;

    /* JADX INFO: renamed from: d */
    public boolean f8740d;

    public final void finalize() {
        uo3 uo3Var;
        C2488lv c2488lv = this.f8738b;
        if (c2488lv != null) {
            C2436kv c2436kv = c2488lv.f10199b;
            if (!c2436kv.isDone()) {
                c2436kv.mo4407k(new C0001a0("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f8737a, 3));
            }
        }
        if (this.f8740d || (uo3Var = this.f8739c) == null) {
            return;
        }
        uo3Var.m4406j(null);
    }
}
