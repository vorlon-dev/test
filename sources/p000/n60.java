package p000;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class n60 extends AbstractC1554i2 {

    /* JADX INFO: renamed from: a */
    public final int f10987a;

    /* JADX INFO: renamed from: b */
    public final int f10988b;

    /* JADX INFO: renamed from: c */
    public final PendingIntent f10989c;

    /* JADX INFO: renamed from: d */
    public final String f10990d;

    /* JADX INFO: renamed from: e */
    public final Integer f10991e;

    /* JADX INFO: renamed from: f */
    public static final n60 f10986f = new n60(0, null, null);
    public static final Parcelable.Creator<n60> CREATOR = new p55(12);

    public n60(int i, int i2, PendingIntent pendingIntent, String str, Integer num) {
        this.f10987a = i;
        this.f10988b = i2;
        this.f10989c = pendingIntent;
        this.f10990d = str;
        this.f10991e = num;
    }

    /* JADX INFO: renamed from: k */
    public static String m7670k(int i) {
        if (i == 99) {
            return "UNFINISHED";
        }
        if (i == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 20);
                        sb.append("UNKNOWN_ERROR_CODE(");
                        sb.append(i);
                        sb.append(")");
                        return sb.toString();
                }
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n60)) {
            return false;
        }
        n60 n60Var = (n60) obj;
        return this.f10988b == n60Var.f10988b && im4.m4992k(this.f10989c, n60Var.f10989c) && im4.m4992k(this.f10990d, n60Var.f10990d) && im4.m4992k(this.f10991e, n60Var.f10991e);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f10988b), this.f10989c, this.f10990d, this.f10991e});
    }

    /* JADX INFO: renamed from: i */
    public final boolean m7671i() {
        return (this.f10988b == 0 || this.f10989c == null) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public final boolean m7672j() {
        return this.f10988b == 0;
    }

    public final String toString() {
        se3 se3Var = new se3(this);
        se3Var.m9815d(m7670k(this.f10988b), "statusCode");
        se3Var.m9815d(this.f10989c, "resolution");
        se3Var.m9815d(this.f10990d, "message");
        se3Var.m9815d(this.f10991e, "clientMethodKey");
        return se3Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f10987a);
        u30.m10303u0(parcel, 2, 4);
        parcel.writeInt(this.f10988b);
        u30.m10275e0(parcel, 3, this.f10989c, i);
        u30.m10277f0(parcel, 4, this.f10990d);
        u30.m10271c0(parcel, 5, this.f10991e);
        u30.m10313z0(parcel, iM10305v0);
    }

    public n60(int i, PendingIntent pendingIntent, String str) {
        this(1, i, pendingIntent, str, null);
    }
}
