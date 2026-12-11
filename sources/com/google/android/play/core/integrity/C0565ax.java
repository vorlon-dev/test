package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.ax */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0565ax {

    /* JADX INFO: renamed from: a */
    private static InterfaceC0564aw f2554a;

    /* JADX INFO: renamed from: a */
    public static synchronized InterfaceC0564aw m2157a(Context context) {
        try {
            if (f2554a == null) {
                C0611u c0611u = new C0611u(null);
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                c0611u.m2189a(context);
                f2554a = c0611u.mo2155b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2554a;
    }
}
