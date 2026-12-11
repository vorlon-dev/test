package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class zy1 extends xj0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f20841b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ry1 f20842c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zy1(ry1 ry1Var, int i) {
        super(2);
        this.f20841b = i;
        this.f20842c = ry1Var;
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: g */
    public final void mo11319g() {
        int i = this.f20841b;
        ry1 ry1Var = this.f20842c;
        switch (i) {
            case 0:
                iz1 iz1Var = (iz1) ry1Var;
                ((dg2) iz1Var.f7647d.f18596c).f3663C.f4343Z.m11322j(iz1Var, true);
                break;
            case 1:
                ((eg2) ry1Var).m3394r();
                break;
            default:
                ((k23) ry1Var).f8897h.m8891b(true);
                break;
        }
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: h */
    public final void mo11320h() {
        int i = this.f20841b;
        ry1 ry1Var = this.f20842c;
        switch (i) {
            case 0:
                iz1 iz1Var = (iz1) ry1Var;
                ((dg2) iz1Var.f7647d.f18596c).f3663C.f4343Z.m11322j(iz1Var, false);
                break;
            case 1:
                eg2 eg2Var = (eg2) ry1Var;
                if (!eg2Var.f4324G.get()) {
                    eg2Var.m3395t();
                    break;
                }
                break;
            default:
                ((k23) ry1Var).f8897h.m8891b(false);
                break;
        }
    }
}
