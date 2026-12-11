package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class pk5 extends AbstractC1554i2 implements Iterable {
    public static final Parcelable.Creator<pk5> CREATOR = new wg5(26);

    /* JADX INFO: renamed from: a */
    public final Bundle f13517a;

    public pk5(Bundle bundle) {
        this.f13517a = bundle;
    }

    /* JADX INFO: renamed from: i */
    public final Object m8911i(String str) {
        return this.f13517a.get(str);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new as1(this);
    }

    /* JADX INFO: renamed from: j */
    public final Double m8912j() {
        return Double.valueOf(this.f13517a.getDouble("value"));
    }

    /* JADX INFO: renamed from: k */
    public final String m8913k() {
        return this.f13517a.getString("currency");
    }

    /* JADX INFO: renamed from: l */
    public final Bundle m8914l() {
        return new Bundle(this.f13517a);
    }

    public final String toString() {
        return this.f13517a.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM10305v0 = u30.m10305v0(parcel, 20293);
        u30.m10263X(parcel, 2, m8914l());
        u30.m10313z0(parcel, iM10305v0);
    }
}
