package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import p000.a25;
import p000.c25;
import p000.w15;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bf */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0574bf extends AbstractC0581bm {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ long f2567a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ TaskCompletionSource f2568b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C0582bn f2569c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0574bf(C0582bn c0582bn, TaskCompletionSource taskCompletionSource, int i, long j, TaskCompletionSource taskCompletionSource2) {
        super(c0582bn, taskCompletionSource);
        this.f2569c = c0582bn;
        this.f2567a = j;
        this.f2568b = taskCompletionSource2;
    }

    @Override // p000.k25
    /* JADX INFO: renamed from: b */
    public final void mo2141b() {
        if (C0582bn.m2175k(this.f2569c)) {
            mo2140a(new StandardIntegrityException(-2, null));
            return;
        }
        try {
            C0582bn c0582bn = this.f2569c;
            c25 c25Var = (c25) c0582bn.f2589a.f13084n;
            Bundle bundleM2169b = C0582bn.m2169b(c0582bn, this.f2567a, 0);
            BinderC0580bl binderC0580bl = new BinderC0580bl(this.f2569c, this.f2568b);
            a25 a25Var = (a25) c25Var;
            a25Var.getClass();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(a25Var.f9617c);
            int i = w15.f18025a;
            parcelObtain.writeInt(1);
            bundleM2169b.writeToParcel(parcelObtain, 0);
            parcelObtain.writeStrongBinder(binderC0580bl);
            a25Var.m7048b(parcelObtain, 2);
        } catch (RemoteException e) {
            this.f2569c.f2590b.m6232a(e, "warmUpIntegrityToken(%s)", Long.valueOf(this.f2567a));
            this.f2568b.trySetException(new StandardIntegrityException(-100, e));
        }
    }
}
