package p000;

import android.app.SharedElementCallback;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.MenuItem;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y61 extends d50 {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    boolean mResumed;
    final c71 mFragments = new c71(new x61(this));
    final i72 mFragmentLifecycleRegistry = new i72(this);
    boolean mStopped = true;

    public y61() {
        getSavedStateRegistry().m6923c(LIFECYCLE_TAG, new u61(this, 0));
        final int i = 0;
        addOnConfigurationChangedListener(new n70(this) { // from class: v61

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ y61 f17488b;

            {
                this.f17488b = this;
            }

            @Override // p000.n70
            public final void accept(Object obj) {
                int i2 = i;
                y61 y61Var = this.f17488b;
                switch (i2) {
                    case 0:
                        y61Var.mFragments.m1852a();
                        break;
                    default:
                        y61Var.mFragments.m1852a();
                        break;
                }
            }
        });
        final int i2 = 1;
        addOnNewIntentListener(new n70(this) { // from class: v61

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ y61 f17488b;

            {
                this.f17488b = this;
            }

            @Override // p000.n70
            public final void accept(Object obj) {
                int i3 = i2;
                y61 y61Var = this.f17488b;
                switch (i3) {
                    case 0:
                        y61Var.mFragments.m1852a();
                        break;
                    default:
                        y61Var.mFragments.m1852a();
                        break;
                }
            }
        });
        addOnContextAvailableListener(new w61(this, 0));
    }

    /* JADX INFO: renamed from: h */
    public static boolean m11494h(q71 q71Var) {
        boolean zM11494h = false;
        for (t61 t61Var : q71Var.f13930c.m1695j()) {
            if (t61Var != null) {
                if (t61Var.getHost() != null) {
                    zM11494h |= m11494h(t61Var.getChildFragmentManager());
                }
                q81 q81Var = t61Var.mViewLifecycleOwner;
                v62 v62Var = v62.f17491c;
                v62 v62Var2 = v62.f17492d;
                if (q81Var != null) {
                    q81Var.m9160b();
                    if (q81Var.f13965d.f7024d.compareTo(v62Var2) >= 0) {
                        i72 i72Var = t61Var.mViewLifecycleOwner.f13965d;
                        i72Var.m4831d("setCurrentState");
                        i72Var.m4833f(v62Var);
                        zM11494h = true;
                    }
                }
                if (t61Var.mLifecycleRegistry.f7024d.compareTo(v62Var2) >= 0) {
                    i72 i72Var2 = t61Var.mLifecycleRegistry;
                    i72Var2.m4831d("setCurrentState");
                    i72Var2.m4833f(v62Var);
                    zM11494h = true;
                }
            }
        }
        return zM11494h;
    }

    public final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.f2084a.f3496d.f13933f.onCreateView(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                r92.m9480a(this).m10337b(str2, printWriter);
            }
            this.mFragments.f2084a.f3496d.m9150v(str, fileDescriptor, printWriter, strArr);
        }
    }

    public q71 getSupportFragmentManager() {
        return this.mFragments.f2084a.f3496d;
    }

    @Deprecated
    public r92 getSupportLoaderManager() {
        return r92.m9480a(this);
    }

    public void markFragmentsCreated() {
        while (m11494h(getSupportFragmentManager())) {
        }
    }

    @Override // p000.d50, android.app.Activity
    public void onActivityResult(int i, int i2, Intent intent) {
        this.mFragments.m1852a();
        super.onActivityResult(i, i2, intent);
    }

    @Override // p000.d50, p000.c50, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.m4832e(u62.ON_CREATE);
        r71 r71Var = this.mFragments.f2084a.f3496d;
        r71Var.f13919G = false;
        r71Var.f13920H = false;
        r71Var.f13926N.f16807g = false;
        r71Var.m9149u(1);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.mFragments.f2084a.f3496d.m9140l();
        this.mFragmentLifecycleRegistry.m4832e(u62.ON_DESTROY);
    }

    @Override // p000.d50, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return this.mFragments.f2084a.f3496d.m9138j(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.f2084a.f3496d.m9149u(5);
        this.mFragmentLifecycleRegistry.m4832e(u62.ON_PAUSE);
    }

    @Override // android.app.Activity
    public void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // p000.d50, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.mFragments.m1852a();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public void onResume() {
        this.mFragments.m1852a();
        super.onResume();
        this.mResumed = true;
        this.mFragments.f2084a.f3496d.m9154z(true);
    }

    public void onResumeFragments() {
        this.mFragmentLifecycleRegistry.m4832e(u62.ON_RESUME);
        r71 r71Var = this.mFragments.f2084a.f3496d;
        r71Var.f13919G = false;
        r71Var.f13920H = false;
        r71Var.f13926N.f16807g = false;
        r71Var.m9149u(7);
    }

    @Override // android.app.Activity
    public void onStart() {
        this.mFragments.m1852a();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            r71 r71Var = this.mFragments.f2084a.f3496d;
            r71Var.f13919G = false;
            r71Var.f13920H = false;
            r71Var.f13926N.f16807g = false;
            r71Var.m9149u(4);
        }
        this.mFragments.f2084a.f3496d.m9154z(true);
        this.mFragmentLifecycleRegistry.m4832e(u62.ON_START);
        r71 r71Var2 = this.mFragments.f2084a.f3496d;
        r71Var2.f13919G = false;
        r71Var2.f13920H = false;
        r71Var2.f13926N.f16807g = false;
        r71Var2.m9149u(5);
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.m1852a();
    }

    @Override // android.app.Activity
    public void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        r71 r71Var = this.mFragments.f2084a.f3496d;
        r71Var.f13920H = true;
        r71Var.f13926N.f16807g = true;
        r71Var.m9149u(4);
        this.mFragmentLifecycleRegistry.m4832e(u62.ON_STOP);
    }

    public void setEnterSharedElementCallback(i14 i14Var) {
        setEnterSharedElementCallback((SharedElementCallback) null);
    }

    public void setExitSharedElementCallback(i14 i14Var) {
        setExitSharedElementCallback((SharedElementCallback) null);
    }

    public void startActivityFromFragment(t61 t61Var, Intent intent, int i, Bundle bundle) {
        if (i == -1) {
            startActivityForResult(intent, -1, bundle);
        } else {
            t61Var.startActivityForResult(intent, i, bundle);
        }
    }

    @Deprecated
    public void startIntentSenderFromFragment(t61 t61Var, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (i == -1) {
            startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        } else {
            t61Var.startIntentSenderForResult(intentSender, i, intent, i2, i3, i4, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        finishAfterTransition();
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateMenu();
    }

    public void supportPostponeEnterTransition() {
        postponeEnterTransition();
    }

    public void supportStartPostponedEnterTransition() {
        startPostponedEnterTransition();
    }

    public void startActivityFromFragment(t61 t61Var, Intent intent, int i) {
        startActivityFromFragment(t61Var, intent, i, (Bundle) null);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Deprecated
    public void onAttachFragment(t61 t61Var) {
    }

    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i) {
    }
}
