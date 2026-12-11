package com.onesignal.core.internal.application.impl;

import android.app.Application;
import android.content.Context;
import java.util.List;
import p000.b43;
import p000.mr0;
import p000.uw1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ActivityLifecycleInitializer implements uw1 {
    @Override // p000.uw1
    /* JADX INFO: renamed from: a */
    public final List mo527a() {
        return mr0.f10746a;
    }

    @Override // p000.uw1
    /* JADX INFO: renamed from: b */
    public final Object mo528b(Context context) {
        context.getClass();
        b43.f1297a.getClass();
        b43.m1329f(context);
        ViewTreeObserverOnGlobalLayoutListenerC1093a.a aVar = ViewTreeObserverOnGlobalLayoutListenerC1093a.Companion;
        aVar.getClass();
        ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a = ViewTreeObserverOnGlobalLayoutListenerC1093a.f3040B;
        if (viewTreeObserverOnGlobalLayoutListenerC1093a == null) {
            synchronized (aVar) {
                viewTreeObserverOnGlobalLayoutListenerC1093a = ViewTreeObserverOnGlobalLayoutListenerC1093a.f3040B;
                if (viewTreeObserverOnGlobalLayoutListenerC1093a == null) {
                    viewTreeObserverOnGlobalLayoutListenerC1093a = new ViewTreeObserverOnGlobalLayoutListenerC1093a();
                    ViewTreeObserverOnGlobalLayoutListenerC1093a.f3040B = viewTreeObserverOnGlobalLayoutListenerC1093a;
                }
            }
        }
        Context applicationContext = context.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null && !viewTreeObserverOnGlobalLayoutListenerC1093a.f3052z) {
            viewTreeObserverOnGlobalLayoutListenerC1093a.f3052z = true;
            if (viewTreeObserverOnGlobalLayoutListenerC1093a.f3046e == null) {
                viewTreeObserverOnGlobalLayoutListenerC1093a.f3046e = application;
            }
            application.registerActivityLifecycleCallbacks(viewTreeObserverOnGlobalLayoutListenerC1093a);
            application.registerComponentCallbacks(viewTreeObserverOnGlobalLayoutListenerC1093a.f3041A);
        }
        return viewTreeObserverOnGlobalLayoutListenerC1093a;
    }
}
