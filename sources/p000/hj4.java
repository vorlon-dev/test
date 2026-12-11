package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class hj4 extends q65 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ int f6646e;

    /* JADX INFO: renamed from: f */
    public boolean f6647f;

    /* JADX INFO: renamed from: g */
    public int f6648g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ Object f6649h;

    public hj4(xs4 xs4Var) {
        this.f6646e = 1;
        this.f6649h = xs4Var;
        this.f6647f = false;
        this.f6648g = 0;
    }

    @Override // p000.q65, p000.ys4
    /* JADX INFO: renamed from: a */
    public void mo3258a() {
        switch (this.f6646e) {
            case 0:
                this.f6647f = true;
                break;
        }
    }

    @Override // p000.q65, p000.ys4
    /* JADX INFO: renamed from: b */
    public final void mo3259b() {
        int i = this.f6646e;
        Object obj = this.f6649h;
        switch (i) {
            case 0:
                ((ij4) obj).f7248a.setVisibility(0);
                break;
            default:
                if (!this.f6647f) {
                    this.f6647f = true;
                    ys4 ys4Var = ((xs4) obj).f19161d;
                    if (ys4Var != null) {
                        ys4Var.mo3259b();
                    }
                    break;
                }
                break;
        }
    }

    @Override // p000.ys4
    /* JADX INFO: renamed from: c */
    public final void mo3260c() {
        int i = this.f6646e;
        Object obj = this.f6649h;
        switch (i) {
            case 0:
                if (!this.f6647f) {
                    ((ij4) obj).f7248a.setVisibility(this.f6648g);
                }
                break;
            default:
                int i2 = this.f6648g + 1;
                this.f6648g = i2;
                xs4 xs4Var = (xs4) obj;
                if (i2 == xs4Var.f19158a.size()) {
                    ys4 ys4Var = xs4Var.f19161d;
                    if (ys4Var != null) {
                        ys4Var.mo3260c();
                    }
                    this.f6648g = 0;
                    this.f6647f = false;
                    xs4Var.f19162e = false;
                }
                break;
        }
    }

    public hj4(ij4 ij4Var, int i) {
        this.f6646e = 0;
        this.f6649h = ij4Var;
        this.f6648g = i;
        this.f6647f = false;
    }
}
