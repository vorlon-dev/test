package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class xv5 extends AbstractC1554i2 implements Comparable {
    public static final Parcelable.Creator<xv5> CREATOR = new gn5(13);

    /* JADX INFO: renamed from: a */
    public final String f19226a;

    /* JADX INFO: renamed from: b */
    public final long f19227b;

    /* JADX INFO: renamed from: c */
    public final boolean f19228c;

    /* JADX INFO: renamed from: d */
    public final double f19229d;

    /* JADX INFO: renamed from: e */
    public final String f19230e;

    /* JADX INFO: renamed from: f */
    public final byte[] f19231f;

    /* JADX INFO: renamed from: v */
    public final int f19232v;

    /* JADX INFO: renamed from: w */
    public final int f19233w;

    /* JADX INFO: renamed from: x */
    public final int f19234x;

    public xv5(String str, long j, boolean z, double d, String str2, byte[] bArr, int i, int i2, int i3) {
        this.f19226a = str;
        this.f19227b = j;
        this.f19228c = z;
        this.f19229d = d;
        this.f19230e = str2;
        this.f19231f = bArr;
        this.f19232v = i;
        this.f19233w = i2;
        this.f19234x = i3;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x00a3 A[RETURN] */
    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        int i;
        xv5 xv5Var = (xv5) obj;
        int iCompareTo = this.f19226a.compareTo(xv5Var.f19226a);
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int i2 = xv5Var.f19232v;
        int i3 = this.f19232v;
        if (i3 < i2) {
            i = -1;
        } else {
            i = i3 != i2 ? 1 : 0;
        }
        if (i != 0) {
            return i;
        }
        if (i3 == 1) {
            long j = this.f19227b;
            long j2 = xv5Var.f19227b;
            if (j >= j2) {
                if (j == j2) {
                    return 0;
                }
                return 1;
            }
            return -1;
        }
        if (i3 == 2) {
            boolean z = xv5Var.f19228c;
            boolean z2 = this.f19228c;
            if (z2 != z) {
                if (z2) {
                    return 1;
                }
                return -1;
            }
            return 0;
        }
        if (i3 == 3) {
            return Double.compare(this.f19229d, xv5Var.f19229d);
        }
        if (i3 == 4) {
            String str = xv5Var.f19230e;
            String str2 = this.f19230e;
            if (str2 != str) {
                if (str2 != null) {
                    if (str != null) {
                        return str2.compareTo(str);
                    }
                    return 1;
                }
                return -1;
            }
            return 0;
        }
        if (i3 != 5) {
            C0522cg.m1948h(vc4.m10663p(i3, "Invalid enum value: ", new StringBuilder(String.valueOf(i3).length() + 20)));
            return 0;
        }
        byte[] bArr = xv5Var.f19231f;
        byte[] bArr2 = this.f19231f;
        if (bArr2 != bArr) {
            if (bArr2 != null) {
                if (bArr != null) {
                    int i4 = 0;
                    while (true) {
                        int length = bArr.length;
                        int length2 = bArr2.length;
                        if (i4 >= Math.min(length2, length)) {
                            if (length2 < length) {
                                return -1;
                            }
                            return length2 != length ? 1 : 0;
                        }
                        int i5 = bArr2[i4] - bArr[i4];
                        if (i5 != 0) {
                            return i5;
                        }
                        i4++;
                    }
                }
                return 1;
            }
            return -1;
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof xv5) {
            xv5 xv5Var = (xv5) obj;
            if (gk5.m4203R(this.f19226a, xv5Var.f19226a)) {
                int i = xv5Var.f19232v;
                int i2 = this.f19232v;
                if (i2 == i && this.f19233w == xv5Var.f19233w && this.f19234x == xv5Var.f19234x) {
                    if (i2 == 1) {
                        return this.f19227b == xv5Var.f19227b;
                    }
                    if (i2 == 2) {
                        return this.f19228c == xv5Var.f19228c;
                    }
                    if (i2 == 3) {
                        return this.f19229d == xv5Var.f19229d;
                    }
                    if (i2 == 4) {
                        return gk5.m4203R(this.f19230e, xv5Var.f19230e);
                    }
                    if (i2 == 5) {
                        return Arrays.equals(this.f19231f, xv5Var.f19231f);
                    }
                    C0522cg.m1948h(vc4.m10663p(i2, "Invalid enum value: ", new StringBuilder(String.valueOf(i2).length() + 20)));
                    return false;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: i */
    public final void m11425i(StringBuilder sb) {
        sb.append("Flag(");
        String str = this.f19226a;
        sb.append(str);
        sb.append(", ");
        int i = this.f19232v;
        if (i == 1) {
            sb.append(this.f19227b);
        } else if (i == 2) {
            sb.append(this.f19228c);
        } else if (i == 3) {
            sb.append(this.f19229d);
        } else if (i == 4) {
            sb.append("'");
            String str2 = this.f19230e;
            lh0.m7228k(str2);
            sb.append(str2);
            sb.append("'");
        } else {
            if (i != 5) {
                StringBuilder sb2 = new StringBuilder(String.valueOf(str).length() + 16 + String.valueOf(i).length());
                sb2.append("Invalid type: ");
                sb2.append(str);
                sb2.append(", ");
                sb2.append(i);
                throw new AssertionError(sb2.toString());
            }
            sb.append("'");
            byte[] bArr = this.f19231f;
            lh0.m7228k(bArr);
            sb.append(Base64.encodeToString(bArr, 3));
            sb.append("'");
        }
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(this.f19233w);
        sb.append(", ");
        sb.append(this.f19234x);
        sb.append(")");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        m11425i(sb);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String str = this.f19226a;
        boolean z = str == null;
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        if (!z) {
            u30.m10277f0(parcel, 2, str);
        }
        long j = this.f19227b;
        if (j != 0) {
            u30.m10303u0(parcel, 3, 8);
            parcel.writeLong(j);
        }
        if (this.f19228c) {
            u30.m10303u0(parcel, 4, 4);
            parcel.writeInt(1);
        }
        double d = this.f19229d;
        if (d != 0.0d) {
            u30.m10303u0(parcel, 5, 8);
            parcel.writeDouble(d);
        }
        String str2 = this.f19230e;
        if (str2 != null) {
            u30.m10277f0(parcel, 6, str2);
        }
        byte[] bArr = this.f19231f;
        if (bArr != null) {
            u30.m10264Y(parcel, 7, bArr);
        }
        int i2 = this.f19232v;
        if (i2 != 0) {
            u30.m10303u0(parcel, 8, 4);
            parcel.writeInt(i2);
        }
        int i3 = this.f19233w;
        if (i3 != 0) {
            u30.m10303u0(parcel, 9, 4);
            parcel.writeInt(i3);
        }
        int i4 = this.f19234x;
        if (i4 != 0) {
            u30.m10303u0(parcel, 10, 4);
            parcel.writeInt(i4);
        }
        u30.m10313z0(parcel, iM10305v0);
    }
}
