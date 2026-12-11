package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class le6 extends g36 {

    /* JADX INFO: renamed from: t */
    public Object[] f9865t;

    /* JADX INFO: renamed from: u */
    public int f9866u;

    @Override // p000.g36
    /* JADX INFO: renamed from: C */
    public final if6 mo4040C(int i) {
        if (i < this.f9866u) {
            return (if6) this.f9865t[i + i];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // p000.g36
    /* JADX INFO: renamed from: D */
    public final Object mo4041D(int i) {
        if (i < this.f9866u) {
            return this.f9865t[i + i + 1];
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // p000.g36
    /* JADX INFO: renamed from: F */
    public final Object mo4042F(if6 if6Var) {
        int iM7188H = m7188H(if6Var);
        if (iM7188H == -1) {
            return null;
        }
        return if6Var.f7179b.cast(this.f9865t[iM7188H + iM7188H + 1]);
    }

    /* JADX INFO: renamed from: G */
    public final void m7187G(if6 if6Var, Object obj) {
        int iM7188H;
        if (!if6Var.f7180c && (iM7188H = m7188H(if6Var)) != -1) {
            w95.m10912G(obj, "metadata value");
            this.f9865t[iM7188H + iM7188H + 1] = obj;
            return;
        }
        int i = this.f9866u + 1;
        Object[] objArr = this.f9865t;
        int length = objArr.length;
        if (i + i > length) {
            this.f9865t = Arrays.copyOf(objArr, length + length);
        }
        Object[] objArr2 = this.f9865t;
        int i2 = this.f9866u;
        int i3 = i2 + i2;
        objArr2[i3] = if6Var;
        w95.m10912G(obj, "metadata value");
        objArr2[i3 + 1] = obj;
        this.f9866u++;
    }

    /* JADX INFO: renamed from: H */
    public final int m7188H(if6 if6Var) {
        for (int i = 0; i < this.f9866u; i++) {
            if (this.f9865t[i + i].equals(if6Var)) {
                return i;
            }
        }
        return -1;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Metadata{");
        for (int i = 0; i < this.f9866u; i++) {
            sb.append(" '");
            sb.append(mo4040C(i));
            sb.append("': ");
            sb.append(mo4041D(i));
        }
        sb.append(" }");
        return sb.toString();
    }

    @Override // p000.g36
    /* JADX INFO: renamed from: v */
    public final int mo4043v() {
        return this.f9866u;
    }
}
