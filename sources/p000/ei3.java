package p000;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ei3 implements Parcelable {

    /* JADX INFO: Fake field, exist only in values array */
    ei3 EF5;

    /* JADX INFO: renamed from: a */
    public static final /* synthetic */ ei3[] f4420a = {new ei3("PUBLIC_KEY", 0)};
    public static final Parcelable.Creator<ei3> CREATOR = new wg5(10);

    /* JADX INFO: renamed from: a */
    public static ei3 m3413a(String str) throws di3 {
        for (ei3 ei3Var : values()) {
            ei3Var.getClass();
            if (str.equals("public-key")) {
                return ei3Var;
            }
        }
        throw new di3(n32.m7633i("PublicKeyCredentialType ", str, " not supported"));
    }

    public static ei3 valueOf(String str) {
        return (ei3) Enum.valueOf(ei3.class, str);
    }

    public static ei3[] values() {
        return (ei3[]) f4420a.clone();
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "public-key";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString("public-key");
    }
}
