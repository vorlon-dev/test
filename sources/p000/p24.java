package p000;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.os.IBinder;
import android.util.Log;
import androidx.window.layout.adapter.sidecar.DistinctElementSidecarCallback;
import androidx.window.sidecar.SidecarDeviceState;
import androidx.window.sidecar.SidecarDisplayFeature;
import androidx.window.sidecar.SidecarInterface;
import androidx.window.sidecar.SidecarWindowLayoutInfo;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import p000.lw4;
import p000.lx4;
import p000.n24;
import p000.o24;
import p000.p24;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class p24 implements bv0 {
    public static final o24 Companion = new o24();

    /* JADX INFO: renamed from: a */
    public final SidecarInterface f13093a;

    /* JADX INFO: renamed from: b */
    public final n24 f13094b;

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f13095c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f13096d;

    /* JADX INFO: renamed from: e */
    public lx4 f13097e;

    public p24(Context context) {
        context.getClass();
        Companion.getClass();
        SidecarInterface sidecarInterfaceM7947b = o24.m7947b(context);
        n24 n24Var = new n24();
        this.f13093a = sidecarInterfaceM7947b;
        this.f13094b = n24Var;
        this.f13095c = new LinkedHashMap();
        this.f13096d = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: a */
    public final lw4 m8726a(Activity activity) {
        SidecarDeviceState sidecarDeviceState;
        Companion.getClass();
        IBinder iBinderM7946a = o24.m7946a(activity);
        if (iBinderM7946a == null) {
            return new lw4(mr0.f10746a);
        }
        SidecarInterface sidecarInterface = this.f13093a;
        SidecarWindowLayoutInfo windowLayoutInfo = sidecarInterface != null ? sidecarInterface.getWindowLayoutInfo(iBinderM7946a) : null;
        SidecarInterface sidecarInterface2 = this.f13093a;
        if (sidecarInterface2 == null || (sidecarDeviceState = sidecarInterface2.getDeviceState()) == null) {
            sidecarDeviceState = new SidecarDeviceState();
        }
        return this.f13094b.m7622c(windowLayoutInfo, sidecarDeviceState);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public final void m8727b(Activity activity) {
        SidecarInterface sidecarInterface;
        Companion.getClass();
        IBinder iBinderM7946a = o24.m7946a(activity);
        if (iBinderM7946a == null) {
            return;
        }
        SidecarInterface sidecarInterface2 = this.f13093a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerRemoved(iBinderM7946a);
        }
        LinkedHashMap linkedHashMap = this.f13096d;
        n70 n70Var = (n70) linkedHashMap.get(activity);
        if (n70Var != null) {
            if (activity instanceof e33) {
                ((e33) activity).removeOnConfigurationChangedListener(n70Var);
            }
            linkedHashMap.remove(activity);
        }
        lx4 lx4Var = this.f13097e;
        if (lx4Var != null) {
            ReentrantLock reentrantLock = (ReentrantLock) lx4Var.f10256c;
            reentrantLock.lock();
            try {
                ((WeakHashMap) lx4Var.f10257d).put(activity, null);
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        LinkedHashMap linkedHashMap2 = this.f13095c;
        boolean z = linkedHashMap2.size() == 1;
        linkedHashMap2.remove(iBinderM7946a);
        if (!z || (sidecarInterface = this.f13093a) == null) {
            return;
        }
        sidecarInterface.onDeviceStateListenersChanged(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    public final void m8728c(IBinder iBinder, Activity activity) {
        SidecarInterface sidecarInterface;
        LinkedHashMap linkedHashMap = this.f13095c;
        linkedHashMap.put(iBinder, activity);
        SidecarInterface sidecarInterface2 = this.f13093a;
        if (sidecarInterface2 != null) {
            sidecarInterface2.onWindowLayoutChangeListenerAdded(iBinder);
        }
        int size = linkedHashMap.size();
        int i = 1;
        if (size == 1 && (sidecarInterface = this.f13093a) != null) {
            sidecarInterface.onDeviceStateListenersChanged(false);
        }
        lx4 lx4Var = this.f13097e;
        if (lx4Var != null) {
            lx4Var.m7332J(activity, m8726a(activity));
        }
        LinkedHashMap linkedHashMap2 = this.f13096d;
        if (linkedHashMap2.get(activity) == null && (activity instanceof e33)) {
            c11 c11Var = new c11(i, this, activity);
            linkedHashMap2.put(activity, c11Var);
            ((e33) activity).addOnConfigurationChangedListener(c11Var);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m8729d(r55 r55Var) {
        this.f13097e = new lx4(r55Var, (byte) 0);
        SidecarInterface sidecarInterface = this.f13093a;
        if (sidecarInterface != null) {
            sidecarInterface.setSidecarCallback(new DistinctElementSidecarCallback(this.f13094b, new SidecarInterface.SidecarCallback() { // from class: androidx.window.layout.adapter.sidecar.SidecarCompat$TranslatingCallback
                public void onDeviceStateChanged(SidecarDeviceState sidecarDeviceState) {
                    SidecarInterface sidecarInterface2;
                    sidecarDeviceState.getClass();
                    Collection<Activity> collectionValues = this.f985a.f13095c.values();
                    p24 p24Var = this.f985a;
                    for (Activity activity : collectionValues) {
                        p24.Companion.getClass();
                        IBinder iBinderM7946a = o24.m7946a(activity);
                        SidecarWindowLayoutInfo windowLayoutInfo = null;
                        if (iBinderM7946a != null && (sidecarInterface2 = p24Var.f13093a) != null) {
                            windowLayoutInfo = sidecarInterface2.getWindowLayoutInfo(iBinderM7946a);
                        }
                        lx4 lx4Var = p24Var.f13097e;
                        if (lx4Var != null) {
                            lx4Var.m7332J(activity, p24Var.f13094b.m7622c(windowLayoutInfo, sidecarDeviceState));
                        }
                    }
                }

                public void onWindowLayoutChanged(IBinder iBinder, SidecarWindowLayoutInfo sidecarWindowLayoutInfo) {
                    SidecarDeviceState sidecarDeviceState;
                    iBinder.getClass();
                    sidecarWindowLayoutInfo.getClass();
                    Activity activity = (Activity) this.f985a.f13095c.get(iBinder);
                    if (activity == null) {
                        Log.w("SidecarCompat", "Unable to resolve activity from window token. Missing a call to #onWindowLayoutChangeListenerAdded()?");
                        return;
                    }
                    p24 p24Var = this.f985a;
                    n24 n24Var = p24Var.f13094b;
                    SidecarInterface sidecarInterface2 = p24Var.f13093a;
                    if (sidecarInterface2 == null || (sidecarDeviceState = sidecarInterface2.getDeviceState()) == null) {
                        sidecarDeviceState = new SidecarDeviceState();
                    }
                    lw4 lw4VarM7622c = n24Var.m7622c(sidecarWindowLayoutInfo, sidecarDeviceState);
                    lx4 lx4Var = this.f985a.f13097e;
                    if (lx4Var != null) {
                        lx4Var.m7332J(activity, lw4VarM7622c);
                    }
                }
            }));
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m8730e() {
        Class<?> cls;
        Class<?> cls2;
        Class<?> cls3;
        Class<?> cls4;
        try {
            SidecarInterface sidecarInterface = this.f13093a;
            Method method = (sidecarInterface == null || (cls4 = sidecarInterface.getClass()) == null) ? null : cls4.getMethod("setSidecarCallback", SidecarInterface.SidecarCallback.class);
            Class<?> returnType = method != null ? method.getReturnType() : null;
            Class cls5 = Void.TYPE;
            if (!nz1.m7903b(returnType, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'setSidecarCallback': " + returnType);
            }
            SidecarInterface sidecarInterface2 = this.f13093a;
            if (sidecarInterface2 != null) {
                sidecarInterface2.getDeviceState();
            }
            SidecarInterface sidecarInterface3 = this.f13093a;
            if (sidecarInterface3 != null) {
                sidecarInterface3.onDeviceStateListenersChanged(true);
            }
            SidecarInterface sidecarInterface4 = this.f13093a;
            Method method2 = (sidecarInterface4 == null || (cls3 = sidecarInterface4.getClass()) == null) ? null : cls3.getMethod("getWindowLayoutInfo", IBinder.class);
            Class<?> returnType2 = method2 != null ? method2.getReturnType() : null;
            if (!nz1.m7903b(returnType2, SidecarWindowLayoutInfo.class)) {
                throw new NoSuchMethodException("Illegal return type for 'getWindowLayoutInfo': " + returnType2);
            }
            SidecarInterface sidecarInterface5 = this.f13093a;
            Method method3 = (sidecarInterface5 == null || (cls2 = sidecarInterface5.getClass()) == null) ? null : cls2.getMethod("onWindowLayoutChangeListenerAdded", IBinder.class);
            Class<?> returnType3 = method3 != null ? method3.getReturnType() : null;
            if (!nz1.m7903b(returnType3, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerAdded': " + returnType3);
            }
            SidecarInterface sidecarInterface6 = this.f13093a;
            Method method4 = (sidecarInterface6 == null || (cls = sidecarInterface6.getClass()) == null) ? null : cls.getMethod("onWindowLayoutChangeListenerRemoved", IBinder.class);
            Class<?> returnType4 = method4 != null ? method4.getReturnType() : null;
            if (!nz1.m7903b(returnType4, cls5)) {
                throw new NoSuchMethodException("Illegal return type for 'onWindowLayoutChangeListenerRemoved': " + returnType4);
            }
            SidecarDeviceState sidecarDeviceState = new SidecarDeviceState();
            try {
                sidecarDeviceState.posture = 3;
            } catch (NoSuchFieldError unused) {
                SidecarDeviceState.class.getMethod("setPosture", Integer.TYPE).invoke(sidecarDeviceState, 3);
                Object objInvoke = SidecarDeviceState.class.getMethod("getPosture", null).invoke(sidecarDeviceState, null);
                objInvoke.getClass();
                if (((Integer) objInvoke).intValue() != 3) {
                    throw new Exception("Invalid device posture getter/setter");
                }
            }
            SidecarDisplayFeature sidecarDisplayFeature = new SidecarDisplayFeature();
            Rect rect = sidecarDisplayFeature.getRect();
            rect.getClass();
            sidecarDisplayFeature.setRect(rect);
            sidecarDisplayFeature.getType();
            sidecarDisplayFeature.setType(1);
            SidecarWindowLayoutInfo sidecarWindowLayoutInfo = new SidecarWindowLayoutInfo();
            try {
                List list = sidecarWindowLayoutInfo.displayFeatures;
                return true;
            } catch (NoSuchFieldError unused2) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(sidecarDisplayFeature);
                SidecarWindowLayoutInfo.class.getMethod("setDisplayFeatures", List.class).invoke(sidecarWindowLayoutInfo, arrayList);
                Object objInvoke2 = SidecarWindowLayoutInfo.class.getMethod("getDisplayFeatures", null).invoke(sidecarWindowLayoutInfo, null);
                objInvoke2.getClass();
                if (arrayList.equals((List) objInvoke2)) {
                    return true;
                }
                throw new Exception("Invalid display feature getter/setter");
            }
        } catch (Throwable unused3) {
            return false;
        }
    }
}
