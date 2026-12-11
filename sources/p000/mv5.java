package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mv5 extends AbstractC1554i2 implements Comparable {
    public static final Parcelable.Creator<mv5> CREATOR = new gn5(9);

    /* JADX INFO: renamed from: a */
    public final int f10837a;

    /* JADX INFO: renamed from: b */
    public final xv5[] f10838b;

    /* JADX INFO: renamed from: c */
    public final String[] f10839c;

    /* JADX INFO: renamed from: d */
    public final TreeMap f10840d = new TreeMap();

    public mv5(int i, xv5[] xv5VarArr, String[] strArr) {
        this.f10837a = i;
        this.f10838b = xv5VarArr;
        for (xv5 xv5Var : xv5VarArr) {
            this.f10840d.put(xv5Var.f19226a, xv5Var);
        }
        this.f10839c = strArr;
        if (strArr != null) {
            Arrays.sort(strArr);
        }
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return this.f10837a - ((mv5) obj).f10837a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof mv5)) {
            return false;
        }
        mv5 mv5Var = (mv5) obj;
        return this.f10837a == mv5Var.f10837a && gk5.m4203R(this.f10840d, mv5Var.f10840d) && Arrays.equals(this.f10839c, mv5Var.f10839c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Configuration(");
        sb.append(this.f10837a);
        sb.append(", (");
        Iterator it = this.f10840d.values().iterator();
        while (it.hasNext()) {
            sb.append((xv5) it.next());
            sb.append(", ");
        }
        sb.append("), (");
        String[] strArr = this.f10839c;
        if (strArr != null) {
            for (String str : strArr) {
                sb.append(str);
                sb.append(", ");
            }
        } else {
            sb.append("null");
        }
        sb.append("))");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 2, 4);
        parcel.writeInt(this.f10837a);
        u30.m10281h0(parcel, 3, this.f10838b, i);
        String[] strArr = this.f10839c;
        if (strArr != null) {
            int iM10305v1 = u30.m10305v0(parcel, 4);
            parcel.writeStringArray(strArr);
            u30.m10313z0(parcel, iM10305v1);
        }
        u30.m10313z0(parcel, iM10305v0);
    }
}
