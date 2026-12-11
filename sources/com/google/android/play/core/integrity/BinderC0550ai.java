package com.google.android.play.core.integrity;

import android.os.Bundle;
import com.google.android.gms.tasks.TaskCompletionSource;
import io.flutter.plugins.firebase.auth.Constants;
import p000.C2865u9;
import p000.h25;
import p000.j25;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.ai */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class BinderC0550ai extends h25 {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ C0551aj f2523a;

    /* JADX INFO: renamed from: b */
    private final j25 f2524b;

    /* JADX INFO: renamed from: c */
    private final TaskCompletionSource f2525c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinderC0550ai(C0551aj c0551aj, TaskCompletionSource taskCompletionSource) {
        super("com.google.android.play.core.integrity.protocol.IIntegrityServiceCallback");
        this.f2523a = c0551aj;
        this.f2524b = new j25("OnRequestIntegrityTokenCallback");
        this.f2525c = taskCompletionSource;
    }

    @Override // p000.h25
    /* JADX INFO: renamed from: b */
    public final void mo2143b(Bundle bundle) {
        this.f2523a.f2526a.m8720d(this.f2525c);
        this.f2524b.m6233b("onRequestIntegrityToken", new Object[0]);
        C2865u9 c2865u9Mo2181a = this.f2523a.f2530e.mo2181a(bundle);
        if (c2865u9Mo2181a != null) {
            this.f2525c.trySetException(c2865u9Mo2181a);
            return;
        }
        String string = bundle.getString(Constants.TOKEN);
        if (string == null) {
            this.f2525c.trySetException(new IntegrityServiceException(-100, null));
            return;
        }
        C0549ah c0549ah = new C0549ah(this, this.f2523a.f2528c, bundle.getLong("request.token.sid"));
        TaskCompletionSource taskCompletionSource = this.f2525c;
        C0541a c0541a = new C0541a();
        c0541a.mo2135b(string);
        c0541a.mo2134a(c0549ah);
        taskCompletionSource.trySetResult(c0541a.mo2136c());
    }
}
