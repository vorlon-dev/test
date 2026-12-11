package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import p000.e25;
import p000.g25;
import p000.k25;
import p000.w15;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.ag */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0548ag extends k25 {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Bundle f2517a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Activity f2518b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ TaskCompletionSource f2519c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ int f2520d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C0551aj f2521e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0548ag(C0551aj c0551aj, TaskCompletionSource taskCompletionSource, Bundle bundle, Activity activity, TaskCompletionSource taskCompletionSource2, int i) {
        super(taskCompletionSource);
        this.f2521e = c0551aj;
        this.f2517a = bundle;
        this.f2518b = activity;
        this.f2519c = taskCompletionSource2;
        this.f2520d = i;
    }

    @Override // p000.k25
    /* JADX INFO: renamed from: b */
    public final void mo2141b() {
        try {
            C0551aj c0551aj = this.f2521e;
            g25 g25Var = (g25) c0551aj.f2526a.f13084n;
            Bundle bundle = this.f2517a;
            BinderC0560as binderC0560asM2153a = c0551aj.f2529d.m2153a(this.f2518b, this.f2519c, c0551aj.f2526a);
            e25 e25Var = (e25) g25Var;
            e25Var.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(e25Var.f9617c);
            int i = w15.f18025a;
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(binderC0560asM2153a);
            e25Var.m7048b(parcelObtain, 3);
        } catch (RemoteException e) {
            this.f2521e.f2527b.m6232a(e, "requestAndShowDialog(%s)", Integer.valueOf(this.f2520d));
            this.f2519c.trySetException(new IntegrityServiceException(-100, e));
        }
    }
}
