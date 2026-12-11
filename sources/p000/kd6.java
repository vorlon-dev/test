package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kd6 extends xj0 {

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f9130b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kd6(int i) {
        super(5);
        this.f9130b = i;
    }

    @Override // p000.xj0
    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object mo6745k() {
        switch (this.f9130b) {
            case 0:
                return new nd6();
            case 1:
                return new rd6();
            case 2:
                return new of6();
            default:
                return new vf6();
        }
    }
}
