package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yk0 extends AbstractRunnableC0521cf {

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ int f19804c = 0;

    /* JADX INFO: renamed from: d */
    public final AbstractC2583nz f19805d;

    /* JADX INFO: renamed from: e */
    public final j64 f19806e;

    public yk0(ag2 ag2Var, AbstractC2583nz abstractC2583nz, j64 j64Var) {
        super(ag2Var.f285c, 2);
        this.f19805d = abstractC2583nz;
        this.f19806e = j64Var;
    }

    @Override // p000.AbstractRunnableC0521cf
    /* JADX INFO: renamed from: c */
    public final void mo1939c() {
        int i = this.f19804c;
        j64 j64Var = this.f19806e;
        AbstractC2583nz abstractC2583nz = this.f19805d;
        switch (i) {
            case 0:
                abstractC2583nz.onClose(j64Var, new fl2());
                break;
            default:
                abstractC2583nz.onClose(j64Var, new fl2());
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yk0(vf2 vf2Var, AbstractC2583nz abstractC2583nz, j64 j64Var) {
        super(vf2Var.f17648e, 2);
        this.f19805d = abstractC2583nz;
        this.f19806e = j64Var;
    }
}
