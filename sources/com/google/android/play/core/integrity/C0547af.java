package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import p000.e25;
import p000.g25;
import p000.k25;
import p000.q15;
import p000.w15;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.af */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0547af extends k25 {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ byte[] f2512a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Long f2513b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ TaskCompletionSource f2514c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ IntegrityTokenRequest f2515d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C0551aj f2516e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0547af(C0551aj c0551aj, TaskCompletionSource taskCompletionSource, byte[] bArr, Long l, Parcelable parcelable, TaskCompletionSource taskCompletionSource2, IntegrityTokenRequest integrityTokenRequest) {
        super(taskCompletionSource);
        this.f2516e = c0551aj;
        this.f2512a = bArr;
        this.f2513b = l;
        this.f2514c = taskCompletionSource2;
        this.f2515d = integrityTokenRequest;
    }

    @Override // p000.k25
    /* JADX INFO: renamed from: a */
    public final void mo2140a(Exception exc) {
        if (exc instanceof q15) {
            super.mo2140a(new IntegrityServiceException(-9, exc));
        } else {
            super.mo2140a(exc);
        }
    }

    @Override // p000.k25
    /* JADX INFO: renamed from: b */
    public final void mo2141b() {
        try {
            C0551aj c0551aj = this.f2516e;
            g25 g25Var = (g25) c0551aj.f2526a.f13084n;
            Bundle bundleM2144a = C0551aj.m2144a(c0551aj, this.f2512a, this.f2513b, null);
            BinderC0550ai binderC0550ai = new BinderC0550ai(this.f2516e, this.f2514c);
            e25 e25Var = (e25) g25Var;
            e25Var.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(e25Var.f9617c);
            int i = w15.f18025a;
            parcelObtain.writeInt(1);
            bundleM2144a.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(binderC0550ai);
            e25Var.m7048b(parcelObtain, 2);
        } catch (RemoteException e) {
            this.f2516e.f2527b.m6232a(e, "requestIntegrityToken(%s)", this.f2515d);
            this.f2514c.trySetException(new IntegrityServiceException(-100, e));
        }
    }
}
