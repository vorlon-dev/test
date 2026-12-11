package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import p000.a25;
import p000.c25;
import p000.w15;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bg */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0575bg extends AbstractC0581bm {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ String f2570a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ long f2571b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ long f2572c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ TaskCompletionSource f2573d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C0582bn f2574e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0575bg(C0582bn c0582bn, TaskCompletionSource taskCompletionSource, int i, String str, long j, long j2, TaskCompletionSource taskCompletionSource2) {
        super(c0582bn, taskCompletionSource);
        this.f2574e = c0582bn;
        this.f2570a = str;
        this.f2571b = j;
        this.f2572c = j2;
        this.f2573d = taskCompletionSource2;
    }

    @Override // p000.k25
    /* JADX INFO: renamed from: b */
    public final void mo2141b() {
        if (C0582bn.m2175k(this.f2574e)) {
            mo2140a(new StandardIntegrityException(-2, null));
            return;
        }
        try {
            C0582bn c0582bn = this.f2574e;
            c25 c25Var = (c25) c0582bn.f2589a.f13084n;
            Bundle bundleM2168a = C0582bn.m2168a(c0582bn, this.f2570a, this.f2571b, this.f2572c, 0);
            BinderC0579bk binderC0579bk = new BinderC0579bk(this.f2574e, this.f2573d, this.f2571b);
            a25 a25Var = (a25) c25Var;
            a25Var.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(a25Var.f9617c);
            int i = w15.f18025a;
            parcelObtain.writeInt(1);
            bundleM2168a.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(binderC0579bk);
            a25Var.m7048b(parcelObtain, 3);
        } catch (RemoteException e) {
            this.f2574e.f2590b.m6232a(e, "requestExpressIntegrityToken(%s, %s)", this.f2570a, Long.valueOf(this.f2571b));
            this.f2573d.trySetException(new StandardIntegrityException(-100, e));
        }
    }
}
