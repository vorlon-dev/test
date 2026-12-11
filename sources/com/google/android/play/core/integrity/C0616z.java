package com.google.android.play.core.integrity;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.play.core.integrity.z */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
final class C0616z {

    /* JADX INFO: renamed from: a */
    private static C0609s f2638a;

    /* JADX INFO: renamed from: a */
    public static synchronized C0609s m2191a(Context context) {
        try {
            if (f2638a == null) {
                C0607q c0607q = new C0607q(null);
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                c0607q.m2186a(context);
                f2638a = c0607q.mo2187b();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f2638a;
    }
}
