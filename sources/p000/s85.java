package p000;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s85 extends t85 {

    /* JADX INFO: renamed from: c */
    public final byte[] f15248c;

    /* JADX INFO: renamed from: d */
    public final int f15249d;

    /* JADX INFO: renamed from: e */
    public final int f15250e;

    public s85(byte[] bArr, int i, int i2) {
        v85.m10620k(i, i + i2, bArr.length);
        this.f15248c = bArr;
        this.f15249d = i;
        this.f15250e = i2;
    }

    @Override // p000.v85
    /* JADX INFO: renamed from: a */
    public final byte mo9761a(int i) {
        return this.f15248c[this.f15249d + i];
    }

    @Override // p000.v85
    /* JADX INFO: renamed from: b */
    public final int mo9762b() {
        return this.f15250e;
    }

    @Override // p000.v85
    /* JADX INFO: renamed from: c */
    public final t85 mo9763c(int i, int i2) {
        int iM10620k = v85.m10620k(i, i2, this.f15250e);
        if (iM10620k == 0) {
            return v85.f17534b;
        }
        return new s85(this.f15248c, this.f15249d + i, iM10620k);
    }

    @Override // p000.v85
    /* JADX INFO: renamed from: d */
    public final void mo9764d(int i, byte[] bArr) {
        System.arraycopy(this.f15248c, this.f15249d, bArr, 0, i);
    }

    @Override // p000.v85
    /* JADX INFO: renamed from: e */
    public final void mo9765e(j95 j95Var) {
        j95Var.mo246c(this.f15248c, this.f15249d, this.f15250e);
    }

    @Override // p000.v85
    /* JADX INFO: renamed from: f */
    public final boolean mo9766f(v85 v85Var) {
        boolean z = v85Var instanceof u85;
        if (!z && !(v85Var instanceof s85)) {
            return v85Var.mo9766f(this);
        }
        int iMo9762b = v85Var.mo9762b();
        int i = this.f15250e;
        if (i > iMo9762b) {
            StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 18 + String.valueOf(i).length());
            sb.append("Length too large: ");
            sb.append(i);
            sb.append(i);
            throw new IllegalArgumentException(sb.toString());
        }
        if (i > v85Var.mo9762b()) {
            int iMo9762b2 = v85Var.mo9762b();
            StringBuilder sb2 = new StringBuilder(String.valueOf(i).length() + 27 + String.valueOf(iMo9762b2).length());
            sb2.append("Ran off end of other: 0, ");
            sb2.append(i);
            sb2.append(", ");
            sb2.append(iMo9762b2);
            throw new IllegalArgumentException(sb2.toString());
        }
        byte[] bArr = this.f15248c;
        int i2 = this.f15249d;
        if (z) {
            return v85.m10621l(bArr, i2, 0, ((u85) v85Var).f16835c, i);
        }
        if (!(v85Var instanceof s85)) {
            return v85Var.mo9763c(0, i).equals(mo9763c(i2, i + i2));
        }
        s85 s85Var = (s85) v85Var;
        return v85.m10621l(bArr, i2, s85Var.f15249d, s85Var.f15248c, i);
    }

    @Override // p000.v85
    /* JADX INFO: renamed from: g */
    public final int mo9767g(int i, int i2) {
        return ka5.m6706a(i, this.f15248c, this.f15249d, i2);
    }
}
