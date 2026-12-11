package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zx3 extends yx3 {

    /* JADX INFO: renamed from: b */
    public final n91 f20809b;

    /* JADX INFO: renamed from: c */
    public Object f20810c;

    public zx3(n91 n91Var) {
        n91Var.getClass();
        this.f20809b = n91Var;
    }

    @Override // p000.yx3
    /* JADX INFO: renamed from: a */
    public final Object mo1291a(wx3 wx3Var) {
        Object obj = this.f20810c;
        if (obj != null) {
            return obj;
        }
        Object objInvoke = this.f20809b.invoke(wx3Var);
        this.f20810c = objInvoke;
        return objInvoke;
    }
}
