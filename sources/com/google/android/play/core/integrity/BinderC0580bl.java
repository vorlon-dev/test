package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import p000.C2865u9;
import p000.j25;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bl */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class BinderC0580bl extends BinderC0577bi {

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C0582bn f2586c;

    /* JADX INFO: renamed from: d */
    private final j25 f2587d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0580bl(C0582bn c0582bn, TaskCompletionSource taskCompletionSource) {
        super(c0582bn, taskCompletionSource);
        this.f2586c = c0582bn;
        this.f2587d = new j25("OnWarmUpIntegrityTokenCallback");
    }

    @Override // com.google.android.play.core.integrity.BinderC0577bi, p000.d25
    /* JADX INFO: renamed from: e */
    public final void mo2166e(Bundle bundle) throws RemoteException {
        super.mo2166e(bundle);
        this.f2587d.m6233b("onWarmUpExpressIntegrityToken", new Object[0]);
        C2865u9 c2865u9Mo2181a = this.f2586c.f2594f.mo2181a(bundle);
        TaskCompletionSource taskCompletionSource = this.f2580a;
        if (c2865u9Mo2181a != null) {
            taskCompletionSource.trySetException(c2865u9Mo2181a);
        } else {
            taskCompletionSource.trySetResult(Long.valueOf(bundle.getLong("warm.up.sid")));
        }
    }
}
