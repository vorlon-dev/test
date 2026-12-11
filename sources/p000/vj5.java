package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public enum vj5 implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    USER_VERIFICATION_REQUIRED("required"),
    /* JADX INFO: Fake field, exist only in values array */
    USER_VERIFICATION_PREFERRED("preferred"),
    /* JADX INFO: Fake field, exist only in values array */
    USER_VERIFICATION_DISCOURAGED("discouraged");

    public static final Parcelable.Creator<vj5> CREATOR = new wg5(21);

    /* JADX INFO: renamed from: a */
    public final String f17730a;

    vj5(String str) {
        this.f17730a = str;
    }

    /* JADX INFO: renamed from: a */
    public static vj5 m10693a(String str) throws tj5 {
        for (vj5 vj5Var : values()) {
            if (str.equals(vj5Var.f17730a)) {
                return vj5Var;
            }
        }
        throw new tj5(n32.m7633i("User verification requirement ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f17730a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f17730a);
    }
}
