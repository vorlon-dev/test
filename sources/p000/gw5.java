package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class gw5 extends AbstractC1554i2 implements Comparable {
    public static final Parcelable.Creator<gw5> CREATOR = new gn5(16);

    /* JADX INFO: renamed from: a */
    public final int f6219a;

    /* JADX INFO: renamed from: b */
    public final int f6220b;

    public gw5(int i, int i2) {
        this.f6219a = i;
        this.f6220b = i2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        gw5 gw5Var = (gw5) obj;
        int i = gw5Var.f6219a;
        int i2 = this.f6219a;
        if (i2 < i) {
            return -1;
        }
        if (i2 > i) {
            return 1;
        }
        int i3 = gw5Var.f6220b;
        int i4 = this.f6220b;
        if (i4 < i3) {
            return -1;
        }
        return i4 > i3 ? 1 : 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0004, code lost:
    
        r0 = (r3 = (p000.gw5) r3).f6219a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0010, code lost:
    
        r3 = r3.f6220b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof p000.gw5
            if (r0 == 0) goto L1c
            gw5 r3 = (p000.gw5) r3
            int r0 = r3.f6219a
            int r1 = r2.f6219a
            if (r1 >= r0) goto Ld
            goto L1c
        Ld:
            if (r1 <= r0) goto L10
            goto L1c
        L10:
            int r3 = r3.f6220b
            int r2 = r2.f6220b
            if (r2 >= r3) goto L17
            goto L1c
        L17:
            if (r2 <= r3) goto L1a
            goto L1c
        L1a:
            r2 = 1
            return r2
        L1c:
            r2 = 0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.gw5.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return (this.f6219a * 31) + this.f6220b;
    }

    public final String toString() {
        int i = this.f6219a;
        int length = String.valueOf(i).length();
        int i2 = this.f6220b;
        StringBuilder sb = new StringBuilder(length + 19 + String.valueOf(i2).length() + 1);
        sb.append("GenericDimension(");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(")");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f6219a);
        u30.m10303u0(parcel, 2, 4);
        parcel.writeInt(this.f6220b);
        u30.m10313z0(parcel, iM10305v0);
    }
}
