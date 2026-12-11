package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ov5 extends AbstractC1554i2 {
    public static final Parcelable.Creator<ov5> CREATOR = new gn5(10);

    /* JADX INFO: renamed from: a */
    public final String f12957a;

    /* JADX INFO: renamed from: b */
    public final byte[] f12958b;

    /* JADX INFO: renamed from: c */
    public final String f12959c;

    /* JADX INFO: renamed from: d */
    public final mv5[] f12960d;

    /* JADX INFO: renamed from: e */
    public final TreeMap f12961e = new TreeMap();

    /* JADX INFO: renamed from: f */
    public final boolean f12962f;

    /* JADX INFO: renamed from: v */
    public final long f12963v;

    public ov5(String str, String str2, mv5[] mv5VarArr, boolean z, byte[] bArr, long j) {
        this.f12957a = str;
        this.f12959c = str2;
        this.f12960d = mv5VarArr;
        this.f12962f = z;
        this.f12958b = bArr;
        this.f12963v = j;
        for (mv5 mv5Var : mv5VarArr) {
            this.f12961e.put(Integer.valueOf(mv5Var.f10837a), mv5Var);
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ov5)) {
            return false;
        }
        ov5 ov5Var = (ov5) obj;
        return gk5.m4203R(this.f12957a, ov5Var.f12957a) && gk5.m4203R(this.f12959c, ov5Var.f12959c) && this.f12961e.equals(ov5Var.f12961e) && this.f12962f == ov5Var.f12962f && Arrays.equals(this.f12958b, ov5Var.f12958b) && this.f12963v == ov5Var.f12963v;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f12957a, this.f12959c, this.f12961e, Boolean.valueOf(this.f12962f), this.f12958b, Long.valueOf(this.f12963v)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Configurations('");
        sb.append(this.f12957a);
        sb.append("', '");
        sb.append(this.f12959c);
        sb.append("', (");
        Iterator it = this.f12961e.values().iterator();
        while (it.hasNext()) {
            sb.append((mv5) it.next());
            sb.append(", ");
        }
        sb.append("), ");
        sb.append(this.f12962f);
        sb.append(", ");
        byte[] bArr = this.f12958b;
        sb.append(bArr == null ? "null" : Base64.encodeToString(bArr, 3));
        sb.append(", ");
        sb.append(this.f12963v);
        sb.append(')');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10277f0(parcel, 2, this.f12957a);
        u30.m10277f0(parcel, 3, this.f12959c);
        u30.m10281h0(parcel, 4, this.f12960d, i);
        u30.m10303u0(parcel, 5, 4);
        parcel.writeInt(this.f12962f ? 1 : 0);
        u30.m10264Y(parcel, 6, this.f12958b);
        u30.m10303u0(parcel, 7, 8);
        parcel.writeLong(this.f12963v);
        u30.m10313z0(parcel, iM10305v0);
    }
}
