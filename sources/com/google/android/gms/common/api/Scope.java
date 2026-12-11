package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import p000.AbstractC1554i2;
import p000.gn5;
import p000.lh0;
import p000.u30;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class Scope extends AbstractC1554i2 implements ReflectedParcelable {
    public static final Parcelable.Creator<Scope> CREATOR = new gn5(1);

    /* JADX INFO: renamed from: a */
    public final int f2417a;

    /* JADX INFO: renamed from: b */
    public final String f2418b;

    public Scope(int i, String str) {
        lh0.m7226i(str, "scopeUri must not be null or empty");
        this.f2417a = i;
        this.f2418b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Scope)) {
            return false;
        }
        return this.f2418b.equals(((Scope) obj).f2418b);
    }

    public final int hashCode() {
        return this.f2418b.hashCode();
    }

    public final String toString() {
        return this.f2418b;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10303u0(parcel, 1, 4);
        parcel.writeInt(this.f2417a);
        u30.m10277f0(parcel, 2, this.f2418b);
        u30.m10313z0(parcel, iM10305v0);
    }
}
