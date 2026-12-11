package com.google.android.play.core.integrity;

import android.app.Activity;
import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import p000.a25;
import p000.c25;
import p000.p15;
import p000.w15;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bh */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0576bh extends AbstractC0581bm {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ Bundle f2575a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Activity f2576b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ TaskCompletionSource f2577c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ int f2578d;

    /* JADX INFO: renamed from: e */
    final /* synthetic */ C0582bn f2579e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0576bh(C0582bn c0582bn, TaskCompletionSource taskCompletionSource, Bundle bundle, Activity activity, TaskCompletionSource taskCompletionSource2, int i) {
        super(c0582bn, taskCompletionSource);
        this.f2579e = c0582bn;
        this.f2575a = bundle;
        this.f2576b = activity;
        this.f2577c = taskCompletionSource2;
        this.f2578d = i;
    }

    @Override // p000.k25
    /* JADX INFO: renamed from: b */
    public final void mo2141b() {
        if (C0582bn.m2175k(this.f2579e)) {
            mo2140a(new StandardIntegrityException(-2, null));
            return;
        }
        try {
            C0582bn c0582bn = this.f2579e;
            p15 p15Var = c0582bn.f2589a;
            c25 c25Var = (c25) p15Var.f13084n;
            Bundle bundle = this.f2575a;
            BinderC0560as binderC0560asM2153a = c0582bn.f2593e.m2153a(this.f2576b, this.f2577c, p15Var);
            a25 a25Var = (a25) c25Var;
            a25Var.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(a25Var.f9617c);
            int i = w15.f18025a;
            parcelObtain.writeInt(1);
            bundle.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(binderC0560asM2153a);
            a25Var.m7048b(parcelObtain, 6);
        } catch (RemoteException e) {
            this.f2579e.f2590b.m6232a(e, "requestAndShowDialog(%s)", Integer.valueOf(this.f2578d));
            this.f2577c.trySetException(new StandardIntegrityException(-100, e));
        }
    }
}
