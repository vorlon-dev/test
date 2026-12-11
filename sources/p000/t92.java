package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class t92 extends hs4 {

    /* JADX INFO: renamed from: d */
    public static final t71 f15956d = new t71(1);

    /* JADX INFO: renamed from: b */
    public final n44 f15957b = new n44();

    /* JADX INFO: renamed from: c */
    public boolean f15958c = false;

    @Override // p000.hs4
    /* JADX INFO: renamed from: d */
    public final void mo4553d() {
        n44 n44Var = this.f15957b;
        int i = n44Var.f10970c;
        for (int i2 = 0; i2 < i; i2++) {
            s92 s92Var = (s92) n44Var.f10969b[i2];
            j55 j55Var = s92Var.f15254l;
            j55Var.m6310a();
            j55Var.f8195c = true;
            l50 l50Var = s92Var.f15256n;
            if (l50Var != null) {
                s92Var.mo4867g(l50Var);
            }
            s92 s92Var2 = j55Var.f8193a;
            if (s92Var2 == null) {
                C0522cg.m1953m("No listener register");
                return;
            }
            if (s92Var2 != s92Var) {
                C0522cg.m1952l("Attempting to unregister the wrong listener");
                return;
            }
            j55Var.f8193a = null;
            if (l50Var != null) {
                boolean z = l50Var.f9678b;
            }
            j55Var.f8196d = true;
            j55Var.f8194b = false;
            j55Var.f8195c = false;
            j55Var.f8197e = false;
        }
        int i3 = n44Var.f10970c;
        Object[] objArr = n44Var.f10969b;
        for (int i4 = 0; i4 < i3; i4++) {
            objArr[i4] = null;
        }
        n44Var.f10970c = 0;
    }
}
