package p000;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.util.Log;

/* JADX INFO: renamed from: x5 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class C2988x5 implements Application.ActivityLifecycleCallbacks {

    /* JADX INFO: renamed from: a */
    public Object f18716a;

    /* JADX INFO: renamed from: b */
    public Activity f18717b;

    /* JADX INFO: renamed from: c */
    public final int f18718c;

    /* JADX INFO: renamed from: d */
    public boolean f18719d = false;

    /* JADX INFO: renamed from: e */
    public boolean f18720e = false;

    /* JADX INFO: renamed from: f */
    public boolean f18721f = false;

    public C2988x5(Activity activity) {
        this.f18717b = activity;
        this.f18718c = activity.hashCode();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        if (this.f18717b == activity) {
            this.f18717b = null;
            this.f18720e = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        if (!this.f18720e || this.f18721f || this.f18719d) {
            return;
        }
        Object obj = this.f18716a;
        try {
            Object obj2 = AbstractC3028y5.f19400c.get(activity);
            if (obj2 == obj && activity.hashCode() == this.f18718c) {
                AbstractC3028y5.f19404g.postAtFrontOfQueue(new t45(AbstractC3028y5.f19399b.get(activity), obj2, 4, false));
                this.f18721f = true;
                this.f18716a = null;
            }
        } catch (Throwable th) {
            Log.e("ActivityRecreator", "Exception while fetching field values", th);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        if (this.f18717b == activity) {
            this.f18719d = true;
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
