package com.google.android.gms.common.api;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import java.util.Arrays;
import p000.AbstractC1554i2;
import p000.gn5;
import p000.im4;
import p000.n60;
import p000.nz1;
import p000.op3;
import p000.se3;
import p000.u30;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class Status extends AbstractC1554i2 implements op3, ReflectedParcelable {

    /* JADX INFO: renamed from: a */
    public final int f2424a;

    /* JADX INFO: renamed from: b */
    public final String f2425b;

    /* JADX INFO: renamed from: c */
    public final PendingIntent f2426c;

    /* JADX INFO: renamed from: d */
    public final n60 f2427d;

    /* JADX INFO: renamed from: e */
    public static final Status f2419e = new Status(0, null, null, null);

    /* JADX INFO: renamed from: f */
    public static final Status f2420f = new Status(14, null, null, null);

    /* JADX INFO: renamed from: v */
    public static final Status f2421v = new Status(8, null, null, null);

    /* JADX INFO: renamed from: w */
    public static final Status f2422w = new Status(15, null, null, null);

    /* JADX INFO: renamed from: x */
    public static final Status f2423x = new Status(16, null, null, null);
    public static final Parcelable.Creator<Status> CREATOR = new gn5(6);

    public Status(int i, String str, PendingIntent pendingIntent, n60 n60Var) {
        this.f2424a = i;
        this.f2425b = str;
        this.f2426c = pendingIntent;
        this.f2427d = n60Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f2424a == status.f2424a && im4.m4992k(this.f2425b, status.f2425b) && im4.m4992k(this.f2426c, status.f2426c) && im4.m4992k(this.f2427d, status.f2427d);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f2424a), this.f2425b, this.f2426c, this.f2427d});
    }

    public final String toString() {
        se3 se3Var = new se3(this);
        String strM7918r = this.f2425b;
        if (strM7918r == null) {
            strM7918r = nz1.m7918r(this.f2424a);
        }
        se3Var.m9815d(strM7918r, "statusCode");
        se3Var.m9815d(this.f2426c, "resolution");
        return se3Var.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f2424a);
        u30.m10277f0(parcel, 2, this.f2425b);
        u30.m10275e0(parcel, 3, this.f2426c, i);
        u30.m10275e0(parcel, 4, this.f2427d, i);
        u30.m10313z0(parcel, iM10305v0);
    }

    @Override // p000.op3
    /* JADX INFO: renamed from: d */
    public final Status mo2034d() {
        return this;
    }
}
