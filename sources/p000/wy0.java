package p000;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class wy0 implements Application.ActivityLifecycleCallbacks, dj0 {

    /* JADX INFO: renamed from: a */
    public final Activity f18600a;

    public wy0(Activity activity) {
        this.f18600a = activity;
    }

    @Override // p000.dj0
    /* JADX INFO: renamed from: i */
    public final void mo3119i(f72 f72Var) {
        onActivityDestroyed(this.f18600a);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        if (this.f18600a != activity || activity.getApplicationContext() == null) {
            return;
        }
        Context applicationContext = activity.getApplicationContext();
        applicationContext.getClass();
        ((Application) applicationContext).unregisterActivityLifecycleCallbacks(this);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
    }

    @Override // p000.dj0
    /* JADX INFO: renamed from: L */
    public final void mo3116L(f72 f72Var) {
    }

    @Override // p000.dj0
    /* JADX INFO: renamed from: Q */
    public final void mo3117Q(f72 f72Var) {
    }

    @Override // p000.dj0
    /* JADX INFO: renamed from: b */
    public final void mo3118b(f72 f72Var) {
    }

    @Override // p000.dj0
    /* JADX INFO: renamed from: o */
    public final void mo3120o(f72 f72Var) {
    }

    @Override // p000.dj0
    /* JADX INFO: renamed from: p */
    public final void mo3121p(f72 f72Var) {
    }
}
