package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: rf */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC2743rf implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    PLATFORM("platform"),
    /* JADX INFO: Fake field, exist only in values array */
    CROSS_PLATFORM("cross-platform");

    public static final Parcelable.Creator<EnumC2743rf> CREATOR = new p55(10);

    /* JADX INFO: renamed from: a */
    public final String f14725a;

    EnumC2743rf(String str) {
        this.f14725a = str;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC2743rf m9508a(String str) {
        for (EnumC2743rf enumC2743rf : values()) {
            if (str.equals(enumC2743rf.f14725a)) {
                return enumC2743rf;
            }
        }
        throw new C2701qf(n32.m7633i("Attachment ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f14725a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f14725a);
    }
}
