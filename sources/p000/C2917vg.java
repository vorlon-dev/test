package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: vg */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2917vg extends AbstractC1554i2 {
    public static final Parcelable.Creator<C2917vg> CREATOR = new gn5(2);

    /* JADX INFO: renamed from: a */
    public final cy0 f17655a;

    /* JADX INFO: renamed from: b */
    public final o66 f17656b;

    /* JADX INFO: renamed from: c */
    public final zp4 f17657c;

    /* JADX INFO: renamed from: d */
    public final gg6 f17658d;

    /* JADX INFO: renamed from: e */
    public final j75 f17659e;

    /* JADX INFO: renamed from: f */
    public final f95 f17660f;

    /* JADX INFO: renamed from: v */
    public final p86 f17661v;

    /* JADX INFO: renamed from: w */
    public final ec5 f17662w;

    /* JADX INFO: renamed from: x */
    public final se1 f17663x;

    /* JADX INFO: renamed from: y */
    public final te5 f17664y;

    public C2917vg(cy0 cy0Var, o66 o66Var, zp4 zp4Var, gg6 gg6Var, j75 j75Var, f95 f95Var, p86 p86Var, ec5 ec5Var, se1 se1Var, te5 te5Var) {
        this.f17655a = cy0Var;
        this.f17657c = zp4Var;
        this.f17656b = o66Var;
        this.f17658d = gg6Var;
        this.f17659e = j75Var;
        this.f17660f = f95Var;
        this.f17661v = p86Var;
        this.f17662w = ec5Var;
        this.f17663x = se1Var;
        this.f17664y = te5Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2917vg)) {
            return false;
        }
        C2917vg c2917vg = (C2917vg) obj;
        return im4.m4992k(this.f17655a, c2917vg.f17655a) && im4.m4992k(this.f17656b, c2917vg.f17656b) && im4.m4992k(this.f17657c, c2917vg.f17657c) && im4.m4992k(this.f17658d, c2917vg.f17658d) && im4.m4992k(this.f17659e, c2917vg.f17659e) && im4.m4992k(this.f17660f, c2917vg.f17660f) && im4.m4992k(this.f17661v, c2917vg.f17661v) && im4.m4992k(this.f17662w, c2917vg.f17662w) && im4.m4992k(this.f17663x, c2917vg.f17663x) && im4.m4992k(this.f17664y, c2917vg.f17664y);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f17655a, this.f17656b, this.f17657c, this.f17658d, this.f17659e, this.f17660f, this.f17661v, this.f17662w, this.f17663x, this.f17664y});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10275e0(parcel, 2, this.f17655a, i);
        u30.m10275e0(parcel, 3, this.f17656b, i);
        u30.m10275e0(parcel, 4, this.f17657c, i);
        u30.m10275e0(parcel, 5, this.f17658d, i);
        u30.m10275e0(parcel, 6, this.f17659e, i);
        u30.m10275e0(parcel, 7, this.f17660f, i);
        u30.m10275e0(parcel, 8, this.f17661v, i);
        u30.m10275e0(parcel, 9, this.f17662w, i);
        u30.m10275e0(parcel, 10, this.f17663x, i);
        u30.m10275e0(parcel, 11, this.f17664y, i);
        u30.m10313z0(parcel, iM10305v0);
    }
}
