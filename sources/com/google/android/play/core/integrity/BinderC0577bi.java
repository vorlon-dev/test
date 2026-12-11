package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import p000.d25;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bi */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
class BinderC0577bi extends d25 {

    /* JADX INFO: renamed from: a */
    final TaskCompletionSource f2580a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C0582bn f2581b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0577bi(C0582bn c0582bn, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IExpressIntegrityServiceCallback");
        this.f2581b = c0582bn;
        this.f2580a = taskCompletionSource;
    }

    @Override // p000.d25
    /* JADX INFO: renamed from: b */
    public final void mo2163b(Bundle bundle) throws RemoteException {
        this.f2581b.f2589a.m8720d(this.f2580a);
    }

    @Override // p000.d25
    /* JADX INFO: renamed from: c */
    public void mo2164c(Bundle bundle) throws RemoteException {
        this.f2581b.f2589a.m8720d(this.f2580a);
    }

    @Override // p000.d25
    /* JADX INFO: renamed from: d */
    public final void mo2165d(Bundle bundle) throws RemoteException {
        this.f2581b.f2589a.m8720d(this.f2580a);
    }

    @Override // p000.d25
    /* JADX INFO: renamed from: e */
    public void mo2166e(Bundle bundle) throws RemoteException {
        this.f2581b.f2589a.m8720d(this.f2580a);
    }
}
