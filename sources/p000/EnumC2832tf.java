package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: renamed from: tf */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public enum EnumC2832tf implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    NONE("none"),
    /* JADX INFO: Fake field, exist only in values array */
    INDIRECT("indirect"),
    /* JADX INFO: Fake field, exist only in values array */
    DIRECT("direct");

    public static final Parcelable.Creator<EnumC2832tf> CREATOR = new wg5(25);

    /* JADX INFO: renamed from: a */
    public final String f16068a;

    EnumC2832tf(String str) {
        this.f16068a = str;
    }

    /* JADX INFO: renamed from: a */
    public static EnumC2832tf m10011a(String str) throws C2791sf {
        for (EnumC2832tf enumC2832tf : values()) {
            if (str.equals(enumC2832tf.f16068a)) {
                return enumC2832tf;
            }
        }
        throw new C2791sf(n32.m7633i("Attestation conveyance preference ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f16068a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f16068a);
    }
}
