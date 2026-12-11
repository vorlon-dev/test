package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class wc6 implements InterfaceC2792sg {
    public static final Parcelable.Creator<wc6> CREATOR = new p55(14);

    /* JADX INFO: renamed from: a */
    public final i95 f18232a;

    /* JADX INFO: renamed from: b */
    public final t96 f18233b;

    /* JADX INFO: renamed from: c */
    public final wl5 f18234c;

    public wc6(i95 i95Var) {
        lh0.m7228k(i95Var);
        this.f18232a = i95Var;
        ArrayList arrayList = i95Var.f7082e;
        this.f18233b = null;
        for (int i = 0; i < arrayList.size(); i++) {
            if (!TextUtils.isEmpty(((jg6) arrayList.get(i)).f8452x)) {
                this.f18233b = new t96(((jg6) arrayList.get(i)).f8445b, ((jg6) arrayList.get(i)).f8452x, i95Var.f7087y);
            }
        }
        if (this.f18233b == null) {
            this.f18233b = new t96(i95Var.f7087y);
        }
        this.f18234c = i95Var.f7088z;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10275e0(parcel, 1, this.f18232a, i);
        u30.m10275e0(parcel, 2, this.f18233b, i);
        u30.m10275e0(parcel, 3, this.f18234c, i);
        u30.m10313z0(parcel, iM10305v0);
    }

    public wc6(i95 i95Var, t96 t96Var, wl5 wl5Var) {
        this.f18232a = i95Var;
        this.f18233b = t96Var;
        this.f18234c = wl5Var;
    }
}
