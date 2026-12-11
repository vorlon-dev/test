package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public enum bg4 implements Parcelable {
    /* JADX INFO: Fake field, exist only in values array */
    PRESENT("present"),
    /* JADX INFO: Fake field, exist only in values array */
    SUPPORTED("supported"),
    /* JADX INFO: Fake field, exist only in values array */
    NOT_SUPPORTED("not-supported");

    public static final Parcelable.Creator<bg4> CREATOR = new wg5(15);

    /* JADX INFO: renamed from: a */
    public final String f1527a;

    bg4(String str) {
        this.f1527a = str;
    }

    /* JADX INFO: renamed from: a */
    public static bg4 m1459a(String str) throws cg4 {
        for (bg4 bg4Var : values()) {
            if (str.equals(bg4Var.f1527a)) {
                return bg4Var;
            }
        }
        throw new cg4(n32.m7633i("TokenBindingStatus ", str, " not supported"));
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f1527a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f1527a);
    }
}
