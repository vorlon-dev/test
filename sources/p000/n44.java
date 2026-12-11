package p000;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n44 implements Cloneable {

    /* JADX INFO: renamed from: a */
    public /* synthetic */ int[] f10968a;

    /* JADX INFO: renamed from: b */
    public /* synthetic */ Object[] f10969b;

    /* JADX INFO: renamed from: c */
    public /* synthetic */ int f10970c;

    public n44() {
        int i;
        int i2 = 4;
        while (true) {
            i = 40;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (40 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 4;
        this.f10968a = new int[i4];
        this.f10969b = new Object[i4];
    }

    /* JADX INFO: renamed from: a */
    public final void m7650a(int i, Object obj) {
        int iM4989h = im4.m4989h(this.f10970c, i, this.f10968a);
        if (iM4989h >= 0) {
            this.f10969b[iM4989h] = obj;
            return;
        }
        int i2 = ~iM4989h;
        int i3 = this.f10970c;
        if (i2 < i3) {
            Object[] objArr = this.f10969b;
            if (objArr[i2] == g36.f5583c) {
                this.f10968a[i2] = i;
                objArr[i2] = obj;
                return;
            }
        }
        if (i3 >= this.f10968a.length) {
            int i4 = (i3 + 1) * 4;
            for (int i5 = 4; i5 < 32; i5++) {
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
            }
            int i7 = i4 / 4;
            this.f10968a = Arrays.copyOf(this.f10968a, i7);
            this.f10969b = Arrays.copyOf(this.f10969b, i7);
        }
        int i8 = this.f10970c;
        if (i8 - i2 != 0) {
            int[] iArr = this.f10968a;
            int i9 = i2 + 1;
            AbstractC2606oe.m8086h(i9, i2, i8, iArr, iArr);
            Object[] objArr2 = this.f10969b;
            AbstractC2606oe.m8088i(i9, i2, this.f10970c, objArr2, objArr2);
        }
        this.f10968a[i2] = i;
        this.f10969b[i2] = obj;
        this.f10970c++;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        objClone.getClass();
        n44 n44Var = (n44) objClone;
        n44Var.f10968a = (int[]) this.f10968a.clone();
        n44Var.f10969b = (Object[]) this.f10969b.clone();
        return n44Var;
    }

    public final String toString() {
        int i = this.f10970c;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this.f10970c;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(this.f10968a[i3]);
            sb.append('=');
            Object obj = this.f10969b[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
