package p000;

/* JADX INFO: renamed from: nx */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2581nx {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f11432a;

    /* JADX INFO: renamed from: b */
    public int f11433b;

    /* JADX INFO: renamed from: c */
    public int[] f11434c;

    public C2581nx(int i) {
        this.f11432a = i;
        switch (i) {
            case 1:
                this.f11434c = new int[10];
                break;
            default:
                this.f11434c = dc0.f3577c;
                this.f11433b = 0;
                break;
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m7876h(int i, int i2, int[] iArr) {
        int i3 = ((i + i2) / 2) & (-2);
        int i4 = iArr[i3];
        int i5 = iArr[i3 + 1];
        int i6 = i;
        int i7 = i2;
        while (i6 <= i7) {
            while (i6 < i2) {
                int i8 = iArr[i6] - i4;
                if (i8 == 0) {
                    i8 = i5 - iArr[i6 + 1];
                }
                if (i8 >= 0) {
                    break;
                } else {
                    i6 += 2;
                }
            }
            while (i7 > i) {
                int i9 = iArr[i7] - i4;
                if (i9 == 0) {
                    i9 = i5 - iArr[i7 + 1];
                }
                if (i9 <= 0) {
                    break;
                } else {
                    i7 -= 2;
                }
            }
            if (i6 <= i7) {
                if (i6 != i7) {
                    int i10 = iArr[i6];
                    iArr[i6] = iArr[i7];
                    iArr[i7] = i10;
                    int i11 = i6 + 1;
                    int i12 = iArr[i11];
                    int i13 = i7 + 1;
                    iArr[i11] = iArr[i13];
                    iArr[i13] = i12;
                }
                i6 += 2;
                i7 -= 2;
            }
        }
        if (i < i7) {
            m7876h(i, i7, iArr);
        }
        if (i6 < i2) {
            m7876h(i6, i2, iArr);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m7877a(int i, int[] iArr) {
        int i2 = 0;
        if (i >= 0) {
            while (i2 < iArr.length) {
                m7880d(iArr[i2], iArr[i2 + 1]);
                i2 += 2;
            }
            return;
        }
        int i3 = 0;
        while (i2 < iArr.length) {
            int i4 = iArr[i2];
            int i5 = iArr[i2 + 1];
            int i6 = i4 - 1;
            if (i3 <= i6) {
                m7880d(i3, i6);
            }
            i3 = i5 + 1;
            i2 += 2;
        }
        if (i3 <= 1114111) {
            m7880d(i3, 1114111);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m7878b(int i, int i2) {
        if (i <= 65 && i2 >= 66639) {
            m7880d(i, i2);
            return;
        }
        if (i2 < 65 || i > 66639) {
            m7880d(i, i2);
            return;
        }
        if (i < 65) {
            m7880d(i, 64);
            i = 65;
        }
        if (i2 > 66639) {
            m7880d(66640, i2);
            i2 = 66639;
        }
        while (i <= i2) {
            m7880d(i, i);
            for (int iM6418Z = jd1.m6418Z(i); iM6418Z != i; iM6418Z = jd1.m6418Z(iM6418Z)) {
                m7880d(iM6418Z, iM6418Z);
            }
            i++;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m7879c(C2676px c2676px, boolean z) {
        int[] iArrM7885j = c2676px.f13740b;
        if (z) {
            C2581nx c2581nx = new C2581nx(0);
            for (int i = 0; i < iArrM7885j.length; i += 2) {
                c2581nx.m7878b(iArrM7885j[i], iArrM7885j[i + 1]);
            }
            c2581nx.m7882f();
            iArrM7885j = c2581nx.m7885j();
        }
        m7877a(c2676px.f13739a, iArrM7885j);
    }

    /* JADX INFO: renamed from: d */
    public void m7880d(int i, int i2) {
        if (this.f11433b > 0) {
            for (int i3 = 2; i3 <= 4; i3 += 2) {
                int i4 = this.f11433b;
                if (i4 >= i3) {
                    int[] iArr = this.f11434c;
                    int i5 = i4 - i3;
                    int i6 = iArr[i5];
                    int i7 = i5 + 1;
                    int i8 = iArr[i7];
                    if (i <= i8 + 1 && i6 <= i2 + 1) {
                        if (i < i6) {
                            iArr[i5] = i;
                        }
                        if (i2 > i8) {
                            iArr[i7] = i2;
                            return;
                        }
                        return;
                    }
                }
            }
        }
        int i9 = this.f11433b;
        int i10 = i9 + 2;
        int[] iArr2 = this.f11434c;
        if (iArr2.length < i10) {
            int i11 = i9 * 2;
            if (i10 < i11) {
                i10 = i11;
            }
            int[] iArr3 = new int[i10];
            System.arraycopy(iArr2, 0, iArr3, 0, i9);
            this.f11434c = iArr3;
        }
        int[] iArr4 = this.f11434c;
        int i12 = this.f11433b;
        int i13 = i12 + 1;
        this.f11433b = i13;
        iArr4[i12] = i;
        this.f11433b = i12 + 2;
        iArr4[i13] = i2;
    }

    /* JADX INFO: renamed from: e */
    public void m7881e(int[][] iArr) {
        for (int[] iArr2 : iArr) {
            int i = iArr2[0];
            int i2 = iArr2[1];
            int i3 = iArr2[2];
            if (i3 == 1) {
                m7880d(i, i2);
            } else {
                while (i <= i2) {
                    m7880d(i, i);
                    i += i3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public void m7882f() {
        int i = this.f11433b;
        if (i < 4) {
            return;
        }
        m7876h(0, i - 2, this.f11434c);
        int i2 = 2;
        for (int i3 = 2; i3 < this.f11433b; i3 += 2) {
            int[] iArr = this.f11434c;
            int i4 = iArr[i3];
            int i5 = iArr[i3 + 1];
            int i6 = i2 - 1;
            int i7 = iArr[i6];
            if (i4 > i7 + 1) {
                iArr[i2] = i4;
                iArr[i2 + 1] = i5;
                i2 += 2;
            } else if (i5 > i7) {
                iArr[i6] = i5;
            }
        }
        this.f11433b = i2;
    }

    /* JADX INFO: renamed from: g */
    public boolean m7883g(int i) {
        return (this.f11433b & (1 << i)) != 0;
    }

    /* JADX INFO: renamed from: i */
    public void m7884i(int i, int i2) {
        int[] iArr = this.f11434c;
        if (i >= iArr.length) {
            return;
        }
        this.f11433b = (1 << i) | this.f11433b;
        iArr[i] = i2;
    }

    /* JADX INFO: renamed from: j */
    public int[] m7885j() {
        int i = this.f11433b;
        int[] iArr = this.f11434c;
        if (i == iArr.length) {
            return iArr;
        }
        int[] iArr2 = new int[i];
        System.arraycopy(iArr, 0, iArr2, 0, i);
        return iArr2;
    }

    public String toString() {
        switch (this.f11432a) {
            case 0:
                int[] iArr = this.f11434c;
                int i = this.f11433b;
                StringBuilder sb = new StringBuilder("[");
                for (int i2 = 0; i2 < i; i2 += 2) {
                    if (i2 > 0) {
                        sb.append(' ');
                    }
                    int i3 = iArr[i2];
                    int i4 = iArr[i2 + 1];
                    if (i3 == i4) {
                        sb.append("0x");
                        sb.append(Integer.toHexString(i3));
                    } else {
                        sb.append("0x");
                        sb.append(Integer.toHexString(i3));
                        sb.append("-0x");
                        sb.append(Integer.toHexString(i4));
                    }
                }
                sb.append(']');
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public C2581nx(int[] iArr) {
        this.f11432a = 0;
        this.f11434c = iArr;
        this.f11433b = iArr.length;
    }
}
