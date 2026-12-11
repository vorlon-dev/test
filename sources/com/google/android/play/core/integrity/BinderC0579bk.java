package com.google.android.play.core.integrity;

import android.os.Bundle;
import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;
import io.flutter.plugins.firebase.auth.Constants;
import p000.C2865u9;
import p000.j25;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.bk */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class BinderC0579bk extends BinderC0577bi {

    /* JADX INFO: renamed from: c */
    final /* synthetic */ C0582bn f2583c;

    /* JADX INFO: renamed from: d */
    private final j25 f2584d;

    /* JADX INFO: renamed from: e */
    private final long f2585e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0579bk(C0582bn c0582bn, TaskCompletionSource taskCompletionSource, long j) {
        super(c0582bn, taskCompletionSource);
        this.f2583c = c0582bn;
        this.f2584d = new j25("OnRequestIntegrityTokenCallback");
        this.f2585e = j;
    }

    @Override // com.google.android.play.core.integrity.BinderC0577bi, p000.d25
    /* JADX INFO: renamed from: c */
    public final void mo2164c(Bundle bundle) throws RemoteException {
        super.mo2164c(bundle);
        this.f2584d.m6233b("onRequestExpressIntegrityToken", new Object[0]);
        C2865u9 c2865u9Mo2181a = this.f2583c.f2594f.mo2181a(bundle);
        if (c2865u9Mo2181a != null) {
            this.f2580a.trySetException(c2865u9Mo2181a);
            return;
        }
        C0578bj c0578bj = new C0578bj(this, this.f2583c.f2591c, bundle.getLong("request.token.sid"));
        TaskCompletionSource taskCompletionSource = this.f2580a;
        C0568b c0568b = new C0568b();
        c0568b.mo2160b(bundle.getString(Constants.TOKEN));
        c0568b.mo2159a(c0578bj);
        taskCompletionSource.trySetResult(c0568b.mo2161c());
    }
}
