package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class zh3 extends AbstractC1554i2 {
    public static final Parcelable.Creator<zh3> CREATOR = new wg5(0);

    /* JADX INFO: renamed from: a */
    public final ci3 f20527a;

    /* JADX INFO: renamed from: b */
    public final fi3 f20528b;

    /* JADX INFO: renamed from: c */
    public final byte[] f20529c;

    /* JADX INFO: renamed from: d */
    public final List f20530d;

    /* JADX INFO: renamed from: e */
    public final Double f20531e;

    /* JADX INFO: renamed from: f */
    public final List f20532f;

    /* JADX INFO: renamed from: v */
    public final C2957wg f20533v;

    /* JADX INFO: renamed from: w */
    public final Integer f20534w;

    /* JADX INFO: renamed from: x */
    public final dg4 f20535x;

    /* JADX INFO: renamed from: y */
    public final EnumC2832tf f20536y;

    /* JADX INFO: renamed from: z */
    public final C2917vg f20537z;

    public zh3(ci3 ci3Var, fi3 fi3Var, byte[] bArr, ArrayList arrayList, Double d, ArrayList arrayList2, C2957wg c2957wg, Integer num, dg4 dg4Var, String str, C2917vg c2917vg) {
        lh0.m7228k(ci3Var);
        this.f20527a = ci3Var;
        lh0.m7228k(fi3Var);
        this.f20528b = fi3Var;
        lh0.m7228k(bArr);
        this.f20529c = bArr;
        lh0.m7228k(arrayList);
        this.f20530d = arrayList;
        this.f20531e = d;
        this.f20532f = arrayList2;
        this.f20533v = c2957wg;
        this.f20534w = num;
        this.f20535x = dg4Var;
        if (str != null) {
            try {
                this.f20536y = EnumC2832tf.m10011a(str);
            } catch (C2791sf e) {
                throw new IllegalArgumentException(e);
            }
        } else {
            this.f20536y = null;
        }
        this.f20537z = c2917vg;
    }

    public final boolean equals(Object obj) {
        List list;
        if (!(obj instanceof zh3)) {
            return false;
        }
        zh3 zh3Var = (zh3) obj;
        List list2 = zh3Var.f20530d;
        List list3 = zh3Var.f20532f;
        if (im4.m4992k(this.f20527a, zh3Var.f20527a) && im4.m4992k(this.f20528b, zh3Var.f20528b) && Arrays.equals(this.f20529c, zh3Var.f20529c) && im4.m4992k(this.f20531e, zh3Var.f20531e)) {
            List list4 = this.f20530d;
            if (list4.containsAll(list2) && list2.containsAll(list4) && ((((list = this.f20532f) == null && list3 == null) || (list != null && list3 != null && list.containsAll(list3) && list3.containsAll(list))) && im4.m4992k(this.f20533v, zh3Var.f20533v) && im4.m4992k(this.f20534w, zh3Var.f20534w) && im4.m4992k(this.f20535x, zh3Var.f20535x) && im4.m4992k(this.f20536y, zh3Var.f20536y) && im4.m4992k(this.f20537z, zh3Var.f20537z))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f20527a, this.f20528b, Integer.valueOf(Arrays.hashCode(this.f20529c)), this.f20530d, this.f20531e, this.f20532f, this.f20533v, this.f20534w, this.f20535x, this.f20536y, this.f20537z});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10275e0(parcel, 2, this.f20527a, i);
        u30.m10275e0(parcel, 3, this.f20528b, i);
        u30.m10264Y(parcel, 4, this.f20529c);
        u30.m10283i0(parcel, this.f20530d, 5);
        Double d = this.f20531e;
        if (d != null) {
            u30.m10303u0(parcel, 6, 8);
            parcel.writeDouble(d.doubleValue());
        }
        u30.m10283i0(parcel, this.f20532f, 7);
        u30.m10275e0(parcel, 8, this.f20533v, i);
        u30.m10271c0(parcel, 9, this.f20534w);
        u30.m10275e0(parcel, 10, this.f20535x, i);
        EnumC2832tf enumC2832tf = this.f20536y;
        u30.m10277f0(parcel, 11, enumC2832tf == null ? null : enumC2832tf.f16068a);
        u30.m10275e0(parcel, 12, this.f20537z, i);
        u30.m10313z0(parcel, iM10305v0);
    }
}
