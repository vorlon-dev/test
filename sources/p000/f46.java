package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class f46 extends AbstractC1554i2 {
    public static final Parcelable.Creator<f46> CREATOR = new gn5(26);

    /* JADX INFO: renamed from: a */
    public final int f4815a;

    /* JADX INFO: renamed from: b */
    public final String f4816b;

    /* JADX INFO: renamed from: c */
    public final long f4817c;

    /* JADX INFO: renamed from: d */
    public final Long f4818d;

    /* JADX INFO: renamed from: e */
    public final String f4819e;

    /* JADX INFO: renamed from: f */
    public final String f4820f;

    /* JADX INFO: renamed from: v */
    public final Double f4821v;

    public f46(long j, Object obj, String str, String str2) {
        lh0.m7225h(str);
        this.f4815a = 2;
        this.f4816b = str;
        this.f4817c = j;
        this.f4820f = str2;
        if (obj == null) {
            this.f4818d = null;
            this.f4821v = null;
            this.f4819e = null;
            return;
        }
        if (obj instanceof Long) {
            this.f4818d = (Long) obj;
            this.f4821v = null;
            this.f4819e = null;
        } else if (obj instanceof String) {
            this.f4818d = null;
            this.f4821v = null;
            this.f4819e = (String) obj;
        } else {
            if (!(obj instanceof Double)) {
                C0522cg.m1952l("User attribute given of un-supported type");
                throw null;
            }
            this.f4818d = null;
            this.f4821v = (Double) obj;
            this.f4819e = null;
        }
    }

    /* JADX INFO: renamed from: i */
    public final Object m3542i() {
        Long l = this.f4818d;
        if (l != null) {
            return l;
        }
        Double d = this.f4821v;
        if (d != null) {
            return d;
        }
        String str = this.f4819e;
        if (str != null) {
            return str;
        }
        return null;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        gn5.m4238b(this, parcel);
    }

    public f46(int i, String str, long j, Long l, Float f, String str2, String str3, Double d) {
        this.f4815a = i;
        this.f4816b = str;
        this.f4817c = j;
        this.f4818d = l;
        this.f4821v = i == 1 ? f != null ? Double.valueOf(f.doubleValue()) : null : d;
        this.f4819e = str2;
        this.f4820f = str3;
    }

    public f46(h46 h46Var) {
        this(h46Var.f6352d, h46Var.f6353e, h46Var.f6351c, h46Var.f6350b);
    }
}
