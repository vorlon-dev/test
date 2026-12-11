package p000;

import android.app.Activity;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class fg3 extends ir0 {
    final /* synthetic */ gg3 this$0;

    /* JADX INFO: renamed from: fg3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1439a extends ir0 {
        final /* synthetic */ gg3 this$0;

        public C1439a(gg3 gg3Var) {
            this.this$0 = gg3Var;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            this.this$0.m4158a();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            gg3 gg3Var = this.this$0;
            int i = gg3Var.f5867a + 1;
            gg3Var.f5867a = i;
            if (i == 1 && gg3Var.f5870d) {
                gg3Var.f5872f.m4832e(u62.ON_START);
                gg3Var.f5870d = false;
            }
        }
    }

    public fg3(gg3 gg3Var) {
        this.this$0 = gg3Var;
    }

    @Override // p000.ir0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        if (Build.VERSION.SDK_INT < 29) {
            zn3.Companion.getClass();
            Fragment fragmentFindFragmentByTag = activity.getFragmentManager().findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag");
            fragmentFindFragmentByTag.getClass();
            ((zn3) fragmentFindFragmentByTag).f20649a = this.this$0.f5874w;
        }
    }

    @Override // p000.ir0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        activity.getClass();
        gg3 gg3Var = this.this$0;
        int i = gg3Var.f5868b - 1;
        gg3Var.f5868b = i;
        if (i == 0) {
            Handler handler = gg3Var.f5871e;
            handler.getClass();
            handler.postDelayed(gg3Var.f5873v, 700L);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        AbstractC3041yc.m11577f(activity, new C1439a(this.this$0));
    }

    @Override // p000.ir0, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        activity.getClass();
        gg3 gg3Var = this.this$0;
        int i = gg3Var.f5867a - 1;
        gg3Var.f5867a = i;
        if (i == 0 && gg3Var.f5869c) {
            gg3Var.f5872f.m4832e(u62.ON_STOP);
            gg3Var.f5870d = true;
        }
    }
}
