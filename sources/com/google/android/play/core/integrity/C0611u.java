package com.google.android.play.core.integrity;

import android.content.Context;
import p000.C0522cg;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.u */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0611u implements InterfaceC0563av {

    /* JADX INFO: renamed from: a */
    private Context f2625a;

    public /* synthetic */ C0611u(C0610t c0610t) {
    }

    /* JADX INFO: renamed from: a */
    public final C0611u m2189a(Context context) {
        context.getClass();
        this.f2625a = context;
        return this;
    }

    @Override // com.google.android.play.core.integrity.InterfaceC0563av
    /* JADX INFO: renamed from: b */
    public final InterfaceC0564aw mo2155b() {
        Context context = this.f2625a;
        if (context != null) {
            return new C0613w(context, null);
        }
        C0522cg.m1953m(String.valueOf(Context.class.getCanonicalName()).concat(" must be set"));
        return null;
    }

    private C0611u() {
    }
}
