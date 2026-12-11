package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class uv5 extends AbstractC1554i2 {
    public static final Parcelable.Creator<uv5> CREATOR = new gn5(12);

    /* JADX INFO: renamed from: a */
    public final String f17293a;

    /* JADX INFO: renamed from: b */
    public final byte[] f17294b;

    /* JADX INFO: renamed from: c */
    public final byte[][] f17295c;

    /* JADX INFO: renamed from: d */
    public final byte[][] f17296d;

    /* JADX INFO: renamed from: e */
    public final byte[][] f17297e;

    /* JADX INFO: renamed from: f */
    public final byte[][] f17298f;

    /* JADX INFO: renamed from: v */
    public final int[] f17299v;

    /* JADX INFO: renamed from: w */
    public final byte[][] f17300w;

    /* JADX INFO: renamed from: x */
    public final int[] f17301x;

    /* JADX INFO: renamed from: y */
    public final byte[][] f17302y;

    public uv5(String str, byte[] bArr, byte[][] bArr2, byte[][] bArr3, byte[][] bArr4, byte[][] bArr5, int[] iArr, byte[][] bArr6, int[] iArr2, byte[][] bArr7) {
        this.f17293a = str;
        this.f17294b = bArr;
        this.f17295c = bArr2;
        this.f17296d = bArr3;
        this.f17297e = bArr4;
        this.f17298f = bArr5;
        this.f17299v = iArr;
        this.f17300w = bArr6;
        this.f17301x = iArr2;
        this.f17302y = bArr7;
    }

    /* JADX INFO: renamed from: i */
    public static void m10511i(StringBuilder sb, String str, byte[][] bArr) {
        sb.append(str);
        sb.append("=");
        if (bArr == null) {
            sb.append("null");
            return;
        }
        sb.append("(");
        boolean z = true;
        int i = 0;
        while (i < bArr.length) {
            byte[] bArr2 = bArr[i];
            if (!z) {
                sb.append(", ");
            }
            sb.append("'");
            lh0.m7228k(bArr2);
            sb.append(Base64.encodeToString(bArr2, 3));
            sb.append("'");
            i++;
            z = false;
        }
        sb.append(")");
    }

    /* JADX INFO: renamed from: k */
    public static Set m10512k(byte[][] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) == 0) {
            return Collections.EMPTY_SET;
        }
        HashSet hashSet = new HashSet(nz1.m7905d(length));
        for (byte[] bArr2 : bArr) {
            lh0.m7228k(bArr2);
            hashSet.add(Base64.encodeToString(bArr2, 3));
        }
        return hashSet;
    }

    /* JADX INFO: renamed from: l */
    public static List m10513l(int[] iArr) {
        if (iArr == null) {
            return Collections.EMPTY_LIST;
        }
        ArrayList arrayList = new ArrayList(iArr.length >> 1);
        for (int i = 0; i < iArr.length; i += 2) {
            arrayList.add(new gw5(iArr[i], iArr[i + 1]));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.HashSet] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashSet] */
    public final boolean equals(Object obj) {
        Object hashSet;
        Object hashSet2;
        int length;
        int length2;
        if (obj instanceof uv5) {
            uv5 uv5Var = (uv5) obj;
            if (gk5.m4203R(this.f17293a, uv5Var.f17293a) && gk5.m4203R(m10514j(), uv5Var.m10514j()) && gk5.m4203R(m10512k(this.f17295c), m10512k(uv5Var.f17295c)) && gk5.m4203R(m10512k(this.f17296d), m10512k(uv5Var.f17296d)) && gk5.m4203R(m10512k(this.f17297e), m10512k(uv5Var.f17297e)) && gk5.m4203R(m10512k(this.f17298f), m10512k(uv5Var.f17298f))) {
                int[] iArr = this.f17299v;
                if (iArr == null || (length2 = iArr.length) == 0) {
                    hashSet = Collections.EMPTY_SET;
                } else {
                    hashSet = new HashSet(nz1.m7905d(length2));
                    for (int i : iArr) {
                        hashSet.add(Integer.valueOf(i));
                    }
                }
                int[] iArr2 = uv5Var.f17299v;
                if (iArr2 == null || (length = iArr2.length) == 0) {
                    hashSet2 = Collections.EMPTY_SET;
                } else {
                    hashSet2 = new HashSet(nz1.m7905d(length));
                    for (int i2 : iArr2) {
                        hashSet2.add(Integer.valueOf(i2));
                    }
                }
                if (gk5.m4203R(hashSet, hashSet2) && gk5.m4203R(m10513l(this.f17301x), m10513l(uv5Var.f17301x)) && gk5.m4203R(m10512k(this.f17302y), m10512k(uv5Var.f17302y))) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: j */
    public final Set m10514j() {
        ArrayList arrayList = new ArrayList();
        byte[][] bArr = this.f17300w;
        if (bArr != null) {
            Collections.addAll(arrayList, bArr);
        }
        byte[] bArr2 = this.f17294b;
        if (bArr2 != null) {
            arrayList.add(bArr2);
        }
        return m10512k((byte[][]) arrayList.toArray(new byte[0][]));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ExperimentTokens");
        sb.append("(");
        String str = this.f17293a;
        sb.append(str == null ? "null" : n32.m7636l(new StringBuilder(str.length() + 2), "'", str, "'"));
        sb.append(", direct==");
        byte[] bArr = this.f17294b;
        if (bArr == null) {
            sb.append("null");
        } else {
            sb.append("'");
            sb.append(Base64.encodeToString(bArr, 3));
            sb.append("'");
        }
        sb.append(", ");
        m10511i(sb, "GAIA=", this.f17295c);
        sb.append(", ");
        m10511i(sb, "PSEUDO=", this.f17296d);
        sb.append(", ");
        m10511i(sb, "ALWAYS=", this.f17297e);
        sb.append(", ");
        m10511i(sb, "OTHER=", this.f17298f);
        sb.append(", weak=");
        sb.append(Arrays.toString(this.f17299v));
        sb.append(", ");
        m10511i(sb, "directs=", this.f17300w);
        sb.append(", genDims=");
        sb.append(Arrays.toString(m10513l(this.f17301x).toArray()));
        sb.append(", ");
        m10511i(sb, "external=", this.f17302y);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 2, this.f17293a);
        u30.m10264Y(parcel, 3, this.f17294b);
        u30.m10265Z(parcel, 4, this.f17295c);
        u30.m10265Z(parcel, 5, this.f17296d);
        u30.m10265Z(parcel, 6, this.f17297e);
        u30.m10265Z(parcel, 7, this.f17298f);
        u30.m10269b0(parcel, 8, this.f17299v);
        u30.m10265Z(parcel, 9, this.f17300w);
        u30.m10269b0(parcel, 10, this.f17301x);
        u30.m10265Z(parcel, 11, this.f17302y);
        u30.m10313z0(parcel, iM10305v0);
    }
}
