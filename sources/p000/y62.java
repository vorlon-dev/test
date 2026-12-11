package p000;

import android.app.Activity;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y62 {
    protected final d72 mLifecycleFragment;

    public y62(d72 d72Var) {
        this.mLifecycleFragment = d72Var;
    }

    public static d72 getFragment(x62 x62Var) {
        e65 e65Var;
        in5 in5Var;
        Activity activity = x62Var.f18740a;
        if (!(activity instanceof y61)) {
            if (activity == null) {
                C0522cg.m1952l("Can't get fragment for unexpected activity.");
                return null;
            }
            WeakHashMap weakHashMap = e65.f4126b;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (e65Var = (e65) weakReference.get()) != null) {
                return e65Var;
            }
            try {
                e65 e65Var2 = (e65) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (e65Var2 == null || e65Var2.isRemoving()) {
                    e65Var2 = new e65();
                    activity.getFragmentManager().beginTransaction().add(e65Var2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(e65Var2));
                return e65Var2;
            } catch (ClassCastException e) {
                qg1.m9203k("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e);
                return null;
            }
        }
        y61 y61Var = (y61) activity;
        WeakHashMap weakHashMap2 = in5.f7328b;
        q71 supportFragmentManager = y61Var.getSupportFragmentManager();
        WeakHashMap weakHashMap3 = in5.f7328b;
        WeakReference weakReference2 = (WeakReference) weakHashMap3.get(y61Var);
        if (weakReference2 != null && (in5Var = (in5) weakReference2.get()) != null) {
            return in5Var;
        }
        try {
            in5 in5Var2 = (in5) supportFragmentManager.m9107C("SLifecycleFragmentImpl");
            if (in5Var2 == null || in5Var2.isRemoving()) {
                in5Var2 = new in5();
                C2799sm c2799sm = new C2799sm(supportFragmentManager);
                c2799sm.m9872e(0, in5Var2, "SLifecycleFragmentImpl");
                c2799sm.m9871d(true);
            }
            weakHashMap3.put(y61Var, new WeakReference(in5Var2));
            return in5Var2;
        } catch (ClassCastException e2) {
            qg1.m9203k("Fragment with tag SLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e2);
            return null;
        }
    }

    public Activity getActivity() {
        Activity activityMo2918c = this.mLifecycleFragment.mo2918c();
        lh0.m7228k(activityMo2918c);
        return activityMo2918c;
    }

    public abstract void onStop();

    public void onDestroy() {
    }

    public void onResume() {
    }

    public void onStart() {
    }

    public void onCreate(Bundle bundle) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    public void onActivityResult(int i, int i2, Intent intent) {
    }

    public static d72 getFragment(Activity activity) {
        return getFragment(new x62(activity));
    }

    public static d72 getFragment(ContextWrapper contextWrapper) {
        throw new UnsupportedOperationException();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }
}
