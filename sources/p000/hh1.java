package p000;

import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hh1 {

    /* JADX INFO: renamed from: b */
    public final ll3 f6609b;

    /* JADX INFO: renamed from: a */
    public final ArrayList f6608a = new ArrayList();

    /* JADX INFO: renamed from: e */
    public dg1[] f6612e = new dg1[8];

    /* JADX INFO: renamed from: f */
    public int f6613f = 7;

    /* JADX INFO: renamed from: g */
    public int f6614g = 0;

    /* JADX INFO: renamed from: h */
    public int f6615h = 0;

    /* JADX INFO: renamed from: c */
    public int f6610c = 4096;

    /* JADX INFO: renamed from: d */
    public int f6611d = 4096;

    public hh1(ki1 ki1Var) {
        this.f6609b = new ll3(ki1Var);
    }

    /* JADX INFO: renamed from: a */
    public final int m4518a(int i) {
        int i2;
        int i3 = 0;
        if (i > 0) {
            int length = this.f6612e.length;
            while (true) {
                length--;
                i2 = this.f6613f;
                if (length < i2 || i <= 0) {
                    break;
                }
                int i4 = this.f6612e[length].f3660c;
                i -= i4;
                this.f6615h -= i4;
                this.f6614g--;
                i3++;
            }
            dg1[] dg1VarArr = this.f6612e;
            System.arraycopy(dg1VarArr, i2 + 1, dg1VarArr, i2 + 1 + i3, this.f6614g);
            this.f6613f += i3;
        }
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public final C1545hu m4519b(int i) throws IOException {
        if (i >= 0) {
            dg1[] dg1VarArr = jh1.f8454b;
            if (i <= dg1VarArr.length - 1) {
                return dg1VarArr[i].f3658a;
            }
        }
        int length = this.f6613f + 1 + (i - jh1.f8454b.length);
        if (length >= 0) {
            dg1[] dg1VarArr2 = this.f6612e;
            if (length < dg1VarArr2.length) {
                return dg1VarArr2[length].f3658a;
            }
        }
        qg1.m9197e(i + 1, "Header index too large ");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final void m4520c(dg1 dg1Var) {
        this.f6608a.add(dg1Var);
        int i = dg1Var.f3660c;
        int i2 = this.f6611d;
        if (i > i2) {
            Arrays.fill(this.f6612e, (Object) null);
            this.f6613f = this.f6612e.length - 1;
            this.f6614g = 0;
            this.f6615h = 0;
            return;
        }
        m4518a((this.f6615h + i) - i2);
        int i3 = this.f6614g + 1;
        dg1[] dg1VarArr = this.f6612e;
        if (i3 > dg1VarArr.length) {
            dg1[] dg1VarArr2 = new dg1[dg1VarArr.length * 2];
            System.arraycopy(dg1VarArr, 0, dg1VarArr2, dg1VarArr.length, dg1VarArr.length);
            this.f6613f = this.f6612e.length - 1;
            this.f6612e = dg1VarArr2;
        }
        int i4 = this.f6613f;
        this.f6613f = i4 - 1;
        this.f6612e[i4] = dg1Var;
        this.f6614g++;
        this.f6615h += i;
    }

    /* JADX INFO: renamed from: d */
    public final C1545hu m4521d() throws EOFException {
        ll3 ll3Var = this.f6609b;
        byte b = ll3Var.readByte();
        int i = b & 255;
        boolean z = (b & 128) == 128;
        int iM4522e = m4522e(i, 127);
        if (!z) {
            return ll3Var.mo1218A(iM4522e);
        }
        oj1 oj1Var = oj1.f11868d;
        long j = iM4522e;
        ll3Var.mo1223d(j);
        byte[] bArrM9328T = ll3Var.f10045b.m9328T(j);
        oj1Var.getClass();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        nj1 nj1Var = oj1Var.f11869a;
        nj1 nj1Var2 = nj1Var;
        int i2 = 0;
        int i3 = 0;
        for (byte b2 : bArrM9328T) {
            i2 = (i2 << 8) | (b2 & 255);
            i3 += 8;
            while (i3 >= 8) {
                nj1Var2 = ((nj1[]) nj1Var2.f11186c)[(i2 >>> (i3 - 8)) & 255];
                if (((nj1[]) nj1Var2.f11186c) == null) {
                    byteArrayOutputStream.write(nj1Var2.f11184a);
                    i3 -= nj1Var2.f11185b;
                    nj1Var2 = nj1Var;
                } else {
                    i3 -= 8;
                }
            }
        }
        while (i3 > 0) {
            nj1 nj1Var3 = ((nj1[]) nj1Var2.f11186c)[(i2 << (8 - i3)) & 255];
            nj1[] nj1VarArr = (nj1[]) nj1Var3.f11186c;
            int i4 = nj1Var3.f11185b;
            if (nj1VarArr != null || i4 > i3) {
                break;
            }
            byteArrayOutputStream.write(nj1Var3.f11184a);
            i3 -= i4;
            nj1Var2 = nj1Var;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C1545hu.Companion.getClass();
        return C1331du.m3193d(byteArray);
    }

    /* JADX INFO: renamed from: e */
    public final int m4522e(int i, int i2) {
        int i3 = i & i2;
        if (i3 < i2) {
            return i3;
        }
        int i4 = 0;
        while (true) {
            byte b = this.f6609b.readByte();
            int i5 = b & 255;
            if ((b & 128) == 0) {
                return i2 + (i5 << i4);
            }
            i2 += (b & 127) << i4;
            i4 += 7;
        }
    }
}
