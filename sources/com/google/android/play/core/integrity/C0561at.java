package com.google.android.play.core.integrity;

import android.app.Activity;
import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;
import p000.p15;
import p000.u15;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.at */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0561at {

    /* JADX INFO: renamed from: a */
    private final u15 f2550a;

    /* JADX INFO: renamed from: b */
    private final u15 f2551b;

    public C0561at(u15 u15Var, u15 u15Var2) {
        this.f2550a = u15Var;
        this.f2551b = u15Var2;
    }

    /* JADX INFO: renamed from: a */
    public final BinderC0560as m2153a(Activity activity, TaskCompletionSource taskCompletionSource, p15 p15Var) {
        Object objMo2137a = this.f2550a.mo2137a();
        objMo2137a.getClass();
        InterfaceC0599k interfaceC0599k = (InterfaceC0599k) this.f2551b.mo2137a();
        interfaceC0599k.getClass();
        activity.getClass();
        p15Var.getClass();
        return new BinderC0560as((Context) objMo2137a, interfaceC0599k, activity, taskCompletionSource, p15Var);
    }
}
