package p000;

/* JADX INFO: renamed from: zz */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3120zz extends AbstractC3067yz {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f20860a;

    /* JADX INFO: renamed from: b */
    public boolean f20861b;

    /* JADX INFO: renamed from: c */
    public final Object f20862c;

    /* JADX INFO: renamed from: d */
    public Object f20863d;

    public C3120zz(C3021xz c3021xz) {
        this.f20860a = 1;
        this.f20861b = false;
        this.f20862c = c3021xz;
    }

    @Override // p000.AbstractC3067yz
    /* JADX INFO: renamed from: a */
    public final void mo10540a() {
        switch (this.f20860a) {
            case 0:
                C2981wz c2981wz = (C2981wz) this.f20863d;
                AbstractC2634oz abstractC2634oz = c2981wz.f18610a;
                if (!c2981wz.f18611b) {
                    abstractC2634oz.request(2);
                } else {
                    abstractC2634oz.request(1);
                }
                break;
            default:
                ((C3021xz) this.f20862c).f19283w.request(2);
                break;
        }
    }

    @Override // p000.AbstractC2583nz
    public final void onClose(j64 j64Var, fl2 fl2Var) {
        int i = this.f20860a;
        Object obj = this.f20862c;
        switch (i) {
            case 0:
                w64 w64Var = (w64) obj;
                if (!j64Var.m6332f()) {
                    w64Var.mo6392o(new m64(j64Var, fl2Var));
                } else {
                    w64Var.mo6396t();
                }
                break;
            default:
                C3021xz c3021xz = (C3021xz) obj;
                if (!j64Var.m6332f()) {
                    c3021xz.m10224m(new m64(j64Var, fl2Var));
                } else {
                    if (!this.f20861b) {
                        c3021xz.m10224m(new m64(j64.f8226n.m6334h("No value received for unary call"), fl2Var));
                    }
                    c3021xz.m10223l(this.f20863d);
                }
                break;
        }
    }

    @Override // p000.AbstractC2583nz
    public final void onHeaders(fl2 fl2Var) {
        int i = this.f20860a;
    }

    @Override // p000.AbstractC2583nz
    public final void onMessage(Object obj) {
        switch (this.f20860a) {
            case 0:
                C2981wz c2981wz = (C2981wz) this.f20863d;
                boolean z = c2981wz.f18611b;
                if (this.f20861b && !z) {
                    throw j64.f8226n.m6334h("More than one responses received for unary or client-streaming call").m6330a();
                }
                this.f20861b = true;
                ((w64) this.f20862c).onNext(obj);
                if (z) {
                    AbstractC2634oz abstractC2634oz = c2981wz.f18610a;
                    if (z) {
                        abstractC2634oz.request(1);
                        return;
                    } else {
                        abstractC2634oz.request(2);
                        return;
                    }
                }
                return;
            default:
                if (this.f20861b) {
                    throw j64.f8226n.m6334h("More than one value received for unary call").m6330a();
                }
                this.f20863d = obj;
                this.f20861b = true;
                return;
        }
    }

    @Override // p000.AbstractC2583nz
    public void onReady() {
        switch (this.f20860a) {
            case 0:
                break;
            default:
                super.onReady();
                break;
        }
    }

    public C3120zz(w64 w64Var, C2981wz c2981wz) {
        this.f20860a = 0;
        this.f20862c = w64Var;
        this.f20863d = c2981wz;
    }

    /* JADX INFO: renamed from: d */
    private final void m12131d() {
    }

    /* JADX INFO: renamed from: b */
    private final void m12129b(fl2 fl2Var) {
    }

    /* JADX INFO: renamed from: c */
    private final void m12130c(fl2 fl2Var) {
    }
}
