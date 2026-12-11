package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class vs0 extends at0 {

    /* JADX INFO: renamed from: a */
    public final int f17843a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f17844b;

    public vs0(int i, int i2) {
        this.f17844b = i2;
        this.f17843a = i;
    }

    @Override // p000.at0
    /* JADX INFO: renamed from: b */
    public final boolean mo1228b(gq0 gq0Var, gq0 gq0Var2) {
        int i = this.f17844b;
        int i2 = this.f17843a;
        switch (i) {
            case 0:
                return gq0Var2.m4248K() == i2;
            case 1:
                return gq0Var2.m4248K() > i2;
            default:
                return gq0Var != gq0Var2 && gq0Var2.m4248K() < i2;
        }
    }

    public final String toString() {
        int i = this.f17844b;
        int i2 = this.f17843a;
        switch (i) {
            case 0:
                return String.format(":eq(%d)", Integer.valueOf(i2));
            case 1:
                return String.format(":gt(%d)", Integer.valueOf(i2));
            default:
                return String.format(":lt(%d)", Integer.valueOf(i2));
        }
    }
}
