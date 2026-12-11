package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: renamed from: wg */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2957wg extends AbstractC1554i2 {
    public static final Parcelable.Creator<C2957wg> CREATOR = new gn5(20);

    /* JADX INFO: renamed from: a */
    public final EnumC2743rf f18295a;

    /* JADX INFO: renamed from: b */
    public final Boolean f18296b;

    /* JADX INFO: renamed from: c */
    public final vj5 f18297c;

    /* JADX INFO: renamed from: d */
    public final ro3 f18298d;

    public C2957wg(String str, Boolean bool, String str2, String str3) {
        EnumC2743rf enumC2743rfM9508a;
        ro3 ro3VarM9617a = null;
        if (str == null) {
            enumC2743rfM9508a = null;
        } else {
            try {
                enumC2743rfM9508a = EnumC2743rf.m9508a(str);
            } catch (C2701qf | qo3 | tj5 e) {
                throw new IllegalArgumentException(e);
            }
        }
        this.f18295a = enumC2743rfM9508a;
        this.f18296b = bool;
        this.f18297c = str2 == null ? null : vj5.m10693a(str2);
        if (str3 != null) {
            ro3VarM9617a = ro3.m9617a(str3);
        }
        this.f18298d = ro3VarM9617a;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2957wg)) {
            return false;
        }
        C2957wg c2957wg = (C2957wg) obj;
        return im4.m4992k(this.f18295a, c2957wg.f18295a) && im4.m4992k(this.f18296b, c2957wg.f18296b) && im4.m4992k(this.f18297c, c2957wg.f18297c) && im4.m4992k(m11013i(), c2957wg.m11013i());
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f18295a, this.f18296b, this.f18297c, m11013i()});
    }

    /* JADX INFO: renamed from: i */
    public final ro3 m11013i() {
        ro3 ro3Var = this.f18298d;
        if (ro3Var == null) {
            ro3Var = null;
            Boolean bool = this.f18296b;
            if (bool != null) {
                if (bool.booleanValue()) {
                    return ro3.RESIDENT_KEY_REQUIRED;
                }
                return null;
            }
        }
        return ro3Var;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        EnumC2743rf enumC2743rf = this.f18295a;
        u30.m10277f0(parcel, 2, enumC2743rf == null ? null : enumC2743rf.f14725a);
        u30.m10262W(parcel, 3, this.f18296b);
        vj5 vj5Var = this.f18297c;
        u30.m10277f0(parcel, 4, vj5Var == null ? null : vj5Var.f17730a);
        u30.m10277f0(parcel, 5, m11013i() != null ? m11013i().f14923a : null);
        u30.m10313z0(parcel, iM10305v0);
    }
}
