package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class v13 extends o52 implements l91 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ t13 f17411a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ im1 f17412b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v13(t13 t13Var, im1 im1Var) {
        super(0);
        this.f17411a = t13Var;
        this.f17412b = im1Var;
    }

    @Override // p000.l91
    public final Object invoke() {
        boolean z;
        t13 t13Var = this.f17411a;
        if (nz1.m7903b(t13Var.f15799g, this.f17412b)) {
            t13Var.f15799g = null;
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
