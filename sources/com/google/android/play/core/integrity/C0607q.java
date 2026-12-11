package com.google.android.play.core.integrity;

import android.content.Context;
import p000.C0522cg;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.q */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0607q implements InterfaceC0614x {

    /* JADX INFO: renamed from: a */
    private Context f2618a;

    public /* synthetic */ C0607q(C0606p c0606p) {
    }

    /* JADX INFO: renamed from: a */
    public final C0607q m2186a(Context context) {
        context.getClass();
        this.f2618a = context;
        return this;
    }

    @Override // com.google.android.play.core.integrity.InterfaceC0614x
    /* JADX INFO: renamed from: b */
    public final C0609s mo2187b() {
        Context context = this.f2618a;
        if (context != null) {
            return new C0609s(context, null);
        }
        C0522cg.m1953m(String.valueOf(Context.class.getCanonicalName()).concat(" must be set"));
        return null;
    }

    private C0607q() {
    }
}
