package p000;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class uq5 extends l15 implements zq5 {
    public uq5(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.internal.IMeasurementService", 4);
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: A */
    public final void mo5755A(Bundle bundle, t56 t56Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, bundle);
        zk5.m12012b(parcelM7045S, t56Var);
        m7046T(parcelM7045S, 19);
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: B */
    public final void mo5756B(t56 t56Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, t56Var);
        m7046T(parcelM7045S, 25);
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: C */
    public final void mo5757C(rk5 rk5Var, t56 t56Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, rk5Var);
        zk5.m12012b(parcelM7045S, t56Var);
        m7046T(parcelM7045S, 1);
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: D */
    public final void mo5758D(t56 t56Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, t56Var);
        m7046T(parcelM7045S, 20);
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: E */
    public final ni5 mo5759E(t56 t56Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, t56Var);
        Parcel parcelM7044R = m7044R(parcelM7045S, 21);
        ni5 ni5Var = (ni5) zk5.m12011a(parcelM7044R, ni5.CREATOR);
        parcelM7044R.recycle();
        return ni5Var;
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: G */
    public final void mo5760G(t56 t56Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, t56Var);
        m7046T(parcelM7045S, 18);
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: M */
    public final void mo5761M(t56 t56Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, t56Var);
        m7046T(parcelM7045S, 27);
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: a */
    public final List mo5764a(String str, String str2, String str3, boolean z) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeString(null);
        parcelM7045S.writeString(str2);
        parcelM7045S.writeString(str3);
        ClassLoader classLoader = zk5.f20603a;
        parcelM7045S.writeInt(z ? 1 : 0);
        Parcel parcelM7044R = m7044R(parcelM7045S, 15);
        ArrayList arrayListCreateTypedArrayList = parcelM7044R.createTypedArrayList(f46.CREATOR);
        parcelM7044R.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: e */
    public final List mo5766e(String str, String str2, boolean z, t56 t56Var) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeString(str);
        parcelM7045S.writeString(str2);
        ClassLoader classLoader = zk5.f20603a;
        parcelM7045S.writeInt(z ? 1 : 0);
        zk5.m12012b(parcelM7045S, t56Var);
        Parcel parcelM7044R = m7044R(parcelM7045S, 14);
        ArrayList arrayListCreateTypedArrayList = parcelM7044R.createTypedArrayList(f46.CREATOR);
        parcelM7044R.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: f */
    public final List mo5767f(String str, String str2, String str3) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeString(null);
        parcelM7045S.writeString(str2);
        parcelM7045S.writeString(str3);
        Parcel parcelM7044R = m7044R(parcelM7045S, 17);
        ArrayList arrayListCreateTypedArrayList = parcelM7044R.createTypedArrayList(kd5.CREATOR);
        parcelM7044R.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: g */
    public final void mo5768g(t56 t56Var, gb5 gb5Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, t56Var);
        zk5.m12012b(parcelM7045S, gb5Var);
        m7046T(parcelM7045S, 30);
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: h */
    public final String mo5769h(t56 t56Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, t56Var);
        Parcel parcelM7044R = m7044R(parcelM7045S, 11);
        String string = parcelM7044R.readString();
        parcelM7044R.recycle();
        return string;
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: i */
    public final List mo5770i(String str, String str2, t56 t56Var) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeString(str);
        parcelM7045S.writeString(str2);
        zk5.m12012b(parcelM7045S, t56Var);
        Parcel parcelM7044R = m7044R(parcelM7045S, 16);
        ArrayList arrayListCreateTypedArrayList = parcelM7044R.createTypedArrayList(kd5.CREATOR);
        parcelM7044R.recycle();
        return arrayListCreateTypedArrayList;
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: j */
    public final void mo5771j(kd5 kd5Var, t56 t56Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, kd5Var);
        zk5.m12012b(parcelM7045S, t56Var);
        m7046T(parcelM7045S, 12);
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: k */
    public final byte[] mo5772k(String str, rk5 rk5Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, rk5Var);
        parcelM7045S.writeString(str);
        Parcel parcelM7044R = m7044R(parcelM7045S, 9);
        byte[] bArrCreateByteArray = parcelM7044R.createByteArray();
        parcelM7044R.recycle();
        return bArrCreateByteArray;
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: l */
    public final void mo5773l(t56 t56Var, c36 c36Var, hr5 hr5Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, t56Var);
        zk5.m12012b(parcelM7045S, c36Var);
        zk5.m12013c(parcelM7045S, hr5Var);
        m7046T(parcelM7045S, 29);
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: m */
    public final void mo5774m(t56 t56Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, t56Var);
        m7046T(parcelM7045S, 6);
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: o */
    public final void mo5775o(t56 t56Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, t56Var);
        m7046T(parcelM7045S, 26);
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: r */
    public final void mo5776r(String str, String str2, long j, String str3) {
        Parcel parcelM7045S = m7045S();
        parcelM7045S.writeLong(j);
        parcelM7045S.writeString(str);
        parcelM7045S.writeString(str2);
        parcelM7045S.writeString(str3);
        m7046T(parcelM7045S, 10);
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: s */
    public final void mo5777s(f46 f46Var, t56 t56Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, f46Var);
        zk5.m12012b(parcelM7045S, t56Var);
        m7046T(parcelM7045S, 2);
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: x */
    public final void mo5779x(t56 t56Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, t56Var);
        m7046T(parcelM7045S, 4);
    }

    @Override // p000.zq5
    /* JADX INFO: renamed from: z */
    public final void mo5780z(t56 t56Var, Bundle bundle, cr5 cr5Var) {
        Parcel parcelM7045S = m7045S();
        zk5.m12012b(parcelM7045S, t56Var);
        zk5.m12012b(parcelM7045S, bundle);
        zk5.m12013c(parcelM7045S, cr5Var);
        m7046T(parcelM7045S, 31);
    }
}
