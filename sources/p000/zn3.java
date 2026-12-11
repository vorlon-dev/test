package p000;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.os.Build;
import android.os.Bundle;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class zn3 extends Fragment {
    public static final xn3 Companion = new xn3();

    /* JADX INFO: renamed from: a */
    public r55 f20649a;

    /* JADX INFO: renamed from: zn3$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3099a implements Application.ActivityLifecycleCallbacks {
        public static final yn3 Companion = new yn3();

        public static final void registerIn(Activity activity) {
            Companion.getClass();
            yn3.m11722a(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostCreated(Activity activity, Bundle bundle) {
            activity.getClass();
            xn3 xn3Var = zn3.Companion;
            u62 u62Var = u62.ON_CREATE;
            xn3Var.getClass();
            xn3.m11354a(activity, u62Var);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostResumed(Activity activity) {
            activity.getClass();
            xn3 xn3Var = zn3.Companion;
            u62 u62Var = u62.ON_RESUME;
            xn3Var.getClass();
            xn3.m11354a(activity, u62Var);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostStarted(Activity activity) {
            activity.getClass();
            xn3 xn3Var = zn3.Companion;
            u62 u62Var = u62.ON_START;
            xn3Var.getClass();
            xn3.m11354a(activity, u62Var);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreDestroyed(Activity activity) {
            activity.getClass();
            xn3 xn3Var = zn3.Companion;
            u62 u62Var = u62.ON_DESTROY;
            xn3Var.getClass();
            xn3.m11354a(activity, u62Var);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPrePaused(Activity activity) {
            activity.getClass();
            xn3 xn3Var = zn3.Companion;
            u62 u62Var = u62.ON_PAUSE;
            xn3Var.getClass();
            xn3.m11354a(activity, u62Var);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreStopped(Activity activity) {
            activity.getClass();
            xn3 xn3Var = zn3.Companion;
            u62 u62Var = u62.ON_STOP;
            xn3Var.getClass();
            xn3.m11354a(activity, u62Var);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            activity.getClass();
            bundle.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            activity.getClass();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            activity.getClass();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m12016a(u62 u62Var) {
        if (Build.VERSION.SDK_INT < 29) {
            xn3 xn3Var = Companion;
            Activity activity = getActivity();
            activity.getClass();
            xn3Var.getClass();
            xn3.m11354a(activity, u62Var);
        }
    }

    @Override // android.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        m12016a(u62.ON_CREATE);
    }

    @Override // android.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        m12016a(u62.ON_DESTROY);
        this.f20649a = null;
    }

    @Override // android.app.Fragment
    public final void onPause() {
        super.onPause();
        m12016a(u62.ON_PAUSE);
    }

    @Override // android.app.Fragment
    public final void onResume() {
        super.onResume();
        r55 r55Var = this.f20649a;
        if (r55Var != null) {
            ((gg3) r55Var.f14600b).m4158a();
        }
        m12016a(u62.ON_RESUME);
    }

    @Override // android.app.Fragment
    public final void onStart() {
        super.onStart();
        r55 r55Var = this.f20649a;
        if (r55Var != null) {
            gg3 gg3Var = (gg3) r55Var.f14600b;
            int i = gg3Var.f5867a + 1;
            gg3Var.f5867a = i;
            if (i == 1 && gg3Var.f5870d) {
                gg3Var.f5872f.m4832e(u62.ON_START);
                gg3Var.f5870d = false;
            }
        }
        m12016a(u62.ON_START);
    }

    @Override // android.app.Fragment
    public final void onStop() {
        super.onStop();
        m12016a(u62.ON_STOP);
    }
}
