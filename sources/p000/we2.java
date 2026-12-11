package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class we2 implements Cloneable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ boolean f18271a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ long[] f18272b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ Object[] f18273c;

    /* JADX INFO: renamed from: d */
    public /* synthetic */ int f18274d;

    public we2() {
        int i;
        int i2 = 4;
        while (true) {
            i = 80;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (80 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 8;
        this.f18272b = new long[i4];
        this.f18273c = new Object[i4];
    }

    /* JADX INFO: renamed from: a */
    public final void m11000a() {
        int i = this.f18274d;
        Object[] objArr = this.f18273c;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.f18274d = 0;
        this.f18271a = false;
    }

    /* JADX INFO: renamed from: c */
    public final Object m11001c(long j) {
        Object obj;
        int iM4990i = im4.m4990i(this.f18272b, this.f18274d, j);
        if (iM4990i < 0 || (obj = this.f18273c[iM4990i]) == lh0.f9938e) {
            return null;
        }
        return obj;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        we2 we2Var = (we2) objClone;
        we2Var.f18272b = (long[]) this.f18272b.clone();
        we2Var.f18273c = (Object[]) this.f18273c.clone();
        return we2Var;
    }

    /* JADX INFO: renamed from: d */
    public final long m11002d(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.f18274d)) {
            C0522cg.m1951k(n32.m7629e(i, "Expected index to be within 0..size()-1, but was "));
            return 0L;
        }
        if (this.f18271a) {
            long[] jArr = this.f18272b;
            Object[] objArr = this.f18273c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != lh0.f9938e) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f18271a = false;
            this.f18274d = i3;
        }
        return this.f18272b[i];
    }

    /* JADX INFO: renamed from: e */
    public final void m11003e(long j, Object obj) {
        Object obj2 = lh0.f9938e;
        int iM4990i = im4.m4990i(this.f18272b, this.f18274d, j);
        if (iM4990i >= 0) {
            this.f18273c[iM4990i] = obj;
            return;
        }
        int i = ~iM4990i;
        int i2 = this.f18274d;
        if (i < i2) {
            Object[] objArr = this.f18273c;
            if (objArr[i] == obj2) {
                this.f18272b[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.f18271a) {
            long[] jArr = this.f18272b;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.f18273c;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.f18271a = false;
                this.f18274d = i3;
                i = ~im4.m4990i(this.f18272b, i3, j);
            }
        }
        int i5 = this.f18274d;
        if (i5 >= this.f18272b.length) {
            int i6 = (i5 + 1) * 8;
            for (int i7 = 4; i7 < 32; i7++) {
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
            }
            int i9 = i6 / 8;
            this.f18272b = Arrays.copyOf(this.f18272b, i9);
            this.f18273c = Arrays.copyOf(this.f18273c, i9);
        }
        int i10 = this.f18274d - i;
        if (i10 != 0) {
            long[] jArr2 = this.f18272b;
            int i11 = i + 1;
            jArr2.getClass();
            System.arraycopy(jArr2, i, jArr2, i11, i10);
            Object[] objArr3 = this.f18273c;
            AbstractC2606oe.m8088i(i11, i, this.f18274d, objArr3, objArr3);
        }
        this.f18272b[i] = j;
        this.f18273c[i] = obj;
        this.f18274d++;
    }

    /* JADX INFO: renamed from: f */
    public final int m11004f() {
        if (this.f18271a) {
            int i = this.f18274d;
            long[] jArr = this.f18272b;
            Object[] objArr = this.f18273c;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != lh0.f9938e) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.f18271a = false;
            this.f18274d = i2;
        }
        return this.f18274d;
    }

    /* JADX INFO: renamed from: g */
    public final Object m11005g(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.f18274d)) {
            C0522cg.m1951k(n32.m7629e(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        if (this.f18271a) {
            long[] jArr = this.f18272b;
            Object[] objArr = this.f18273c;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != lh0.f9938e) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f18271a = false;
            this.f18274d = i3;
        }
        return this.f18273c[i];
    }

    public final String toString() {
        if (m11004f() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f18274d * 28);
        sb.append('{');
        int i = this.f18274d;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(m11002d(i2));
            sb.append('=');
            Object objM11005g = m11005g(i2);
            if (objM11005g != sb) {
                sb.append(objM11005g);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
