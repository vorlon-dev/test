package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public enum ro3 implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    RESIDENT_KEY_DISCOURAGED("discouraged"),
    /* JADX INFO: Fake field, exist only in values array */
    RESIDENT_KEY_PREFERRED("preferred"),
    RESIDENT_KEY_REQUIRED("required");

    public static final Parcelable.Creator<ro3> CREATOR = new wg5(14);

    /* JADX INFO: renamed from: a */
    public final String f14923a;

    ro3(String str) {
        this.f14923a = str;
    }

    /* JADX INFO: renamed from: a */
    public static ro3 m9617a(String str) {
        for (ro3 ro3Var : values()) {
            if (str.equals(ro3Var.f14923a)) {
                return ro3Var;
            }
        }
        throw new qo3(n32.m7633i("Resident key requirement ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f14923a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f14923a);
    }
}
