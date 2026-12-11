package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: mp */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2532mp extends AbstractC1554i2 {
    public static final Parcelable.Creator<C2532mp> CREATOR = new p55(3);

    /* JADX INFO: renamed from: a */
    public final boolean f10724a;

    /* JADX INFO: renamed from: b */
    public final byte[] f10725b;

    /* JADX INFO: renamed from: c */
    public final String f10726c;

    public C2532mp(boolean z, byte[] bArr, String str) {
        if (z) {
            lh0.m7228k(bArr);
            lh0.m7228k(str);
        }
        this.f10724a = z;
        this.f10725b = bArr;
        this.f10726c = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001c, code lost:
    
        r5 = r5.f10726c;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof p000.C2532mp
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            mp r5 = (p000.C2532mp) r5
            boolean r1 = r4.f10724a
            boolean r3 = r5.f10724a
            if (r1 != r3) goto L2b
            byte[] r1 = r4.f10725b
            byte[] r3 = r5.f10725b
            boolean r1 = java.util.Arrays.equals(r1, r3)
            if (r1 == 0) goto L2b
            java.lang.String r5 = r5.f10726c
            java.lang.String r4 = r4.f10726c
            if (r4 == r5) goto L2a
            if (r4 == 0) goto L2b
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L2b
        L2a:
            return r0
        L2b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C2532mp.equals(java.lang.Object):boolean");
    }

    public final int hashCode() {
        return Arrays.hashCode(this.f10725b) + (Arrays.hashCode(new Object[]{Boolean.valueOf(this.f10724a), this.f10726c}) * 31);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f10724a ? 1 : 0);
        u30.m10264Y(parcel, 2, this.f10725b);
        u30.m10277f0(parcel, 3, this.f10726c);
        u30.m10313z0(parcel, iM10305v0);
    }
}
