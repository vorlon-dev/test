package p000;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: ym */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ComponentCallbacks2C3052ym implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {

    /* JADX INFO: renamed from: e */
    public static final ComponentCallbacks2C3052ym f19833e = new ComponentCallbacks2C3052ym();

    /* JADX INFO: renamed from: a */
    public final AtomicBoolean f19834a = new AtomicBoolean();

    /* JADX INFO: renamed from: b */
    public final AtomicBoolean f19835b = new AtomicBoolean();

    /* JADX INFO: renamed from: c */
    public final ArrayList f19836c = new ArrayList();

    /* JADX INFO: renamed from: d */
    public boolean f19837d = false;

    /* JADX INFO: renamed from: b */
    public static void m11665b(Application application) {
        ComponentCallbacks2C3052ym componentCallbacks2C3052ym = f19833e;
        synchronized (componentCallbacks2C3052ym) {
            try {
                if (!componentCallbacks2C3052ym.f19837d) {
                    application.registerActivityLifecycleCallbacks(componentCallbacks2C3052ym);
                    application.registerComponentCallbacks(componentCallbacks2C3052ym);
                    componentCallbacks2C3052ym.f19837d = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m11666a(InterfaceC3008xm interfaceC3008xm) {
        synchronized (f19833e) {
            this.f19836c.add(interfaceC3008xm);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m11667c(boolean z) {
        synchronized (f19833e) {
            try {
                Iterator it = this.f19836c.iterator();
                while (it.hasNext()) {
                    ((InterfaceC3008xm) it.next()).mo2838a(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        boolean zCompareAndSet = this.f19834a.compareAndSet(true, false);
        this.f19835b.set(true);
        if (zCompareAndSet) {
            m11667c(false);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        boolean zCompareAndSet = this.f19834a.compareAndSet(true, false);
        this.f19835b.set(true);
        if (zCompareAndSet) {
            m11667c(false);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (i == 20 && this.f19834a.compareAndSet(false, true)) {
            this.f19835b.set(true);
            m11667c(true);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }
}
