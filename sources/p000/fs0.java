package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fs0 extends yd3 {

    /* JADX INFO: renamed from: l */
    public final bx3 f5356l;

    /* JADX INFO: renamed from: m */
    public final bb4 f5357m;

    public fs0(String str, int i) {
        super(str, null, i);
        this.f5356l = bx3.f1837o;
        this.f5357m = new bb4(new es0(i, str, this));
    }

    @Override // p000.yd3
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof ww3)) {
            return false;
        }
        ww3 ww3Var = (ww3) obj;
        return ww3Var.getKind() == bx3.f1837o && this.f19603a.equals(ww3Var.mo356h()) && nz1.m7903b(tx3.m10179d(this), tx3.m10179d(ww3Var));
    }

    @Override // p000.yd3, p000.ww3
    /* JADX INFO: renamed from: g */
    public final ww3 mo355g(int i) {
        return ((ww3[]) this.f5357m.getValue())[i];
    }

    @Override // p000.yd3, p000.ww3
    public final yk3 getKind() {
        return this.f5356l;
    }

    @Override // p000.yd3
    public final int hashCode() {
        int iHashCode = this.f19603a.hashCode();
        C0455b1 c0455b1 = new C0455b1(this);
        int iHashCode2 = 1;
        while (c0455b1.hasNext()) {
            int i = iHashCode2 * 31;
            String str = (String) c0455b1.next();
            iHashCode2 = i + (str != null ? str.hashCode() : 0);
        }
        return (iHashCode * 31) + iHashCode2;
    }

    @Override // p000.yd3
    public final String toString() {
        return h10.m4367I0(new C2518me(this, 3), ", ", this.f19603a.concat("("), ")", null, 56);
    }
}
