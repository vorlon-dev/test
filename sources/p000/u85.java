package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class u85 extends t85 {

    /* JADX INFO: renamed from: c */
    public final byte[] f16835c;

    public u85(byte[] bArr) {
        bArr.getClass();
        this.f16835c = bArr;
    }

    @Override // p000.v85
    /* JADX INFO: renamed from: a */
    public final byte mo9761a(int i) {
        return this.f16835c[i];
    }

    @Override // p000.v85
    /* JADX INFO: renamed from: b */
    public final int mo9762b() {
        return this.f16835c.length;
    }

    @Override // p000.v85
    /* JADX INFO: renamed from: c */
    public final t85 mo9763c(int i, int i2) {
        byte[] bArr = this.f16835c;
        int iM10620k = v85.m10620k(0, i2, bArr.length);
        return iM10620k == 0 ? v85.f17534b : new s85(bArr, 0, iM10620k);
    }

    @Override // p000.v85
    /* JADX INFO: renamed from: d */
    public final void mo9764d(int i, byte[] bArr) {
        System.arraycopy(this.f16835c, 0, bArr, 0, i);
    }

    @Override // p000.v85
    /* JADX INFO: renamed from: e */
    public final void mo9765e(j95 j95Var) {
        byte[] bArr = this.f16835c;
        j95Var.mo246c(bArr, 0, bArr.length);
    }

    @Override // p000.v85
    /* JADX INFO: renamed from: f */
    public final boolean mo9766f(v85 v85Var) {
        boolean z = v85Var instanceof u85;
        byte[] bArr = this.f16835c;
        if (z) {
            return Arrays.equals(bArr, ((u85) v85Var).f16835c);
        }
        boolean z2 = v85Var instanceof s85;
        if (!z2) {
            return v85Var.mo9766f(this);
        }
        s85 s85Var = (s85) v85Var;
        int i = s85Var.f15250e;
        int length = bArr.length;
        if (length > i) {
            StringBuilder sb = new StringBuilder(String.valueOf(length).length() + 18 + String.valueOf(length).length());
            sb.append("Length too large: ");
            sb.append(length);
            sb.append(length);
            throw new IllegalArgumentException(sb.toString());
        }
        if (length <= i) {
            if (z) {
                return v85.m10621l(bArr, 0, 0, ((u85) v85Var).f16835c, length);
            }
            if (!z2) {
                return v85Var.mo9763c(0, length).equals(mo9763c(0, length));
            }
            return v85.m10621l(bArr, 0, s85Var.f15249d, s85Var.f15248c, length);
        }
        StringBuilder sb2 = new StringBuilder(String.valueOf(length).length() + 27 + String.valueOf(i).length());
        sb2.append("Ran off end of other: 0, ");
        sb2.append(length);
        sb2.append(", ");
        sb2.append(i);
        throw new IllegalArgumentException(sb2.toString());
    }

    @Override // p000.v85
    /* JADX INFO: renamed from: g */
    public final int mo9767g(int i, int i2) {
        return ka5.m6706a(i, this.f16835c, 0, i2);
    }
}
