package com.google.firebase;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.Bundle;
import android.os.Trace;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.firebase.components.ComponentDiscoveryService;
import com.google.firebase.concurrent.ExecutorsRegistrar;
import com.google.firebase.provider.FirebaseInitProvider;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import p000.C1436fe;
import p000.C1478ge;
import p000.C3051yl;
import p000.ComponentCallbacks2C3052ym;
import p000.aj0;
import p000.bt0;
import p000.c01;
import p000.d01;
import p000.f01;
import p000.g50;
import p000.j50;
import p000.jc4;
import p000.jf0;
import p000.k50;
import p000.kf0;
import p000.lh0;
import p000.p40;
import p000.p80;
import p000.se3;
import p000.uh3;
import p000.x11;
import p000.x52;
import p000.xn4;

/* JADX INFO: renamed from: com.google.firebase.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class C0618a {

    /* JADX INFO: renamed from: k */
    public static final Object f2639k = new Object();

    /* JADX INFO: renamed from: l */
    public static final C1478ge f2640l = new C1478ge(0);

    /* JADX INFO: renamed from: a */
    public final Context f2641a;

    /* JADX INFO: renamed from: b */
    public final String f2642b;

    /* JADX INFO: renamed from: c */
    public final x11 f2643c;

    /* JADX INFO: renamed from: d */
    public final k50 f2644d;

    /* JADX INFO: renamed from: g */
    public final x52 f2647g;

    /* JADX INFO: renamed from: h */
    public final uh3 f2648h;

    /* JADX INFO: renamed from: e */
    public final AtomicBoolean f2645e = new AtomicBoolean(false);

    /* JADX INFO: renamed from: f */
    public final AtomicBoolean f2646f = new AtomicBoolean();

    /* JADX INFO: renamed from: i */
    public final CopyOnWriteArrayList f2649i = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: j */
    public final CopyOnWriteArrayList f2650j = new CopyOnWriteArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.List] */
    public C0618a(x11 x11Var, Context context, String str) {
        ?? arrayList;
        int i = 0;
        this.f2641a = context;
        lh0.m7225h(str);
        this.f2642b = str;
        this.f2643c = x11Var;
        C3051yl c3051yl = FirebaseInitProvider.f2914a;
        Trace.beginSection("Firebase");
        Trace.beginSection("ComponentDiscovery");
        ArrayList arrayList2 = new ArrayList();
        Bundle bundle = null;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Log.w("ComponentDiscovery", "Context has no PackageManager.");
            } else {
                ServiceInfo serviceInfo = packageManager.getServiceInfo(new ComponentName(context, (Class<?>) ComponentDiscoveryService.class), 128);
                if (serviceInfo == null) {
                    Log.w("ComponentDiscovery", ComponentDiscoveryService.class + " has no service info.");
                } else {
                    bundle = serviceInfo.metaData;
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
            Log.w("ComponentDiscovery", "Application info not found.");
        }
        if (bundle == null) {
            Log.w("ComponentDiscovery", "Could not retrieve metadata, returning empty list of registrars.");
            arrayList = Collections.EMPTY_LIST;
        } else {
            arrayList = new ArrayList();
            for (String str2 : bundle.keySet()) {
                if ("com.google.firebase.components.ComponentRegistrar".equals(bundle.get(str2)) && str2.startsWith("com.google.firebase.components:")) {
                    arrayList.add(str2.substring(31));
                }
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new g50((String) it.next(), i));
        }
        Trace.endSection();
        Trace.beginSection("Runtime");
        xn4 xn4Var = xn4.f19083a;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        arrayList3.addAll(arrayList2);
        int i2 = 1;
        arrayList3.add(new g50(new FirebaseCommonRegistrar(), i2));
        arrayList3.add(new g50(new ExecutorsRegistrar(), i2));
        arrayList4.add(p40.m8735c(context, Context.class, new Class[0]));
        arrayList4.add(p40.m8735c(this, C0618a.class, new Class[0]));
        arrayList4.add(p40.m8735c(x11Var, x11.class, new Class[0]));
        jc4 jc4Var = new jc4(10);
        if (((UserManager) context.getSystemService(UserManager.class)).isUserUnlocked() && FirebaseInitProvider.f2915b.get()) {
            arrayList4.add(p40.m8735c(c3051yl, C3051yl.class, new Class[0]));
        }
        k50 k50Var = new k50(arrayList3, arrayList4, jc4Var);
        this.f2644d = k50Var;
        Trace.endSection();
        this.f2647g = new x52(new j50(2, this, context));
        this.f2648h = k50Var.mo3312e(aj0.class);
        c01 c01Var = new c01(this);
        m2200a();
        if (this.f2645e.get()) {
            ComponentCallbacks2C3052ym.f19833e.f19834a.get();
        }
        this.f2649i.add(c01Var);
        Trace.endSection();
    }

    /* JADX INFO: renamed from: d */
    public static ArrayList m2195d() {
        ArrayList arrayList = new ArrayList();
        synchronized (f2639k) {
            try {
                Iterator it = ((C1436fe) f2640l.values()).iterator();
                while (it.hasNext()) {
                    arrayList.add(((C0618a) it.next()).getName());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static C0618a m2196e() {
        C0618a c0618a;
        synchronized (f2639k) {
            try {
                c0618a = (C0618a) f2640l.get("[DEFAULT]");
                if (c0618a == null) {
                    throw new IllegalStateException("Default FirebaseApp is not initialized in this process " + p80.m8772h() + ". Make sure to call FirebaseApp.initializeApp(Context) first.");
                }
                ((aj0) c0618a.f2648h.get()).m388b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0618a;
    }

    /* JADX INFO: renamed from: f */
    public static C0618a m2197f(String str) {
        C0618a c0618a;
        String str2;
        synchronized (f2639k) {
            try {
                c0618a = (C0618a) f2640l.get(str.trim());
                if (c0618a == null) {
                    ArrayList arrayListM2195d = m2195d();
                    if (arrayListM2195d.isEmpty()) {
                        str2 = "";
                    } else {
                        str2 = "Available app names: " + TextUtils.join(", ", arrayListM2195d);
                    }
                    throw new IllegalStateException("FirebaseApp with name " + str + " doesn't exist. " + str2);
                }
                ((aj0) c0618a.f2648h.get()).m388b();
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0618a;
    }

    public static List<C0618a> getApps(Context context) {
        ArrayList arrayList;
        synchronized (f2639k) {
            arrayList = new ArrayList(f2640l.values());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: i */
    public static C0618a m2198i(x11 x11Var, Context context, String str) {
        C0618a c0618a;
        AtomicReference atomicReference = d01.f3346a;
        if (context.getApplicationContext() instanceof Application) {
            Application application = (Application) context.getApplicationContext();
            AtomicReference atomicReference2 = d01.f3346a;
            if (atomicReference2.get() == null) {
                d01 d01Var = new d01();
                do {
                    if (atomicReference2.compareAndSet(null, d01Var)) {
                        ComponentCallbacks2C3052ym.m11665b(application);
                        ComponentCallbacks2C3052ym.f19833e.m11666a(d01Var);
                        break;
                    }
                } while (atomicReference2.get() == null);
            }
        }
        String strTrim = str.trim();
        if (context.getApplicationContext() != null) {
            context = context.getApplicationContext();
        }
        synchronized (f2639k) {
            C1478ge c1478ge = f2640l;
            lh0.m7231n(!c1478ge.containsKey(strTrim), "FirebaseApp name " + strTrim + " already exists!");
            lh0.m7229l(context, "Application context cannot be null.");
            c0618a = new C0618a(x11Var, context, strTrim);
            c1478ge.put(strTrim, c0618a);
        }
        c0618a.m2204h();
        return c0618a;
    }

    /* JADX INFO: renamed from: j */
    public static C0618a m2199j(Context context) {
        synchronized (f2639k) {
            try {
                if (f2640l.containsKey("[DEFAULT]")) {
                    return m2196e();
                }
                x11 x11VarM11153a = x11.m11153a(context);
                if (x11VarM11153a == null) {
                    Log.w("FirebaseApp", "Default FirebaseApp failed to initialize because no default options were found. This usually means that com.google.gms:google-services was not applied to your gradle project.");
                    return null;
                }
                return m2198i(x11VarM11153a, context, "[DEFAULT]");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m2200a() {
        lh0.m7231n(!this.f2646f.get(), "FirebaseApp was deleted");
    }

    /* JADX INFO: renamed from: b */
    public final void m2201b() {
        if (this.f2646f.compareAndSet(false, true)) {
            synchronized (f2639k) {
                f2640l.remove(this.f2642b);
            }
            Iterator it = this.f2650j.iterator();
            while (it.hasNext()) {
                ((f01) it.next()).onDeleted(this.f2642b, this.f2643c);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final Object m2202c(Class cls) {
        m2200a();
        return this.f2644d.get(cls);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0618a)) {
            return false;
        }
        return this.f2642b.equals(((C0618a) obj).getName());
    }

    /* JADX INFO: renamed from: g */
    public final String m2203g() {
        StringBuilder sb = new StringBuilder();
        byte[] bytes = getName().getBytes(Charset.defaultCharset());
        sb.append(bytes == null ? null : Base64.encodeToString(bytes, 11));
        sb.append("+");
        m2200a();
        byte[] bytes2 = this.f2643c.f18661b.getBytes(Charset.defaultCharset());
        sb.append(bytes2 != null ? Base64.encodeToString(bytes2, 11) : null);
        return sb.toString();
    }

    public String getName() {
        m2200a();
        return this.f2642b;
    }

    /* JADX INFO: renamed from: h */
    public final void m2204h() {
        HashMap map;
        if (!((UserManager) this.f2641a.getSystemService(UserManager.class)).isUserUnlocked()) {
            Log.i("FirebaseApp", "Device in Direct Boot Mode: postponing initialization of Firebase APIs for app " + getName());
            FirebaseApp$UserUnlockReceiver.ensureReceiverRegistered(this.f2641a);
            return;
        }
        Log.i("FirebaseApp", "Device unlocked: initializing all Firebase APIs for app " + getName());
        k50 k50Var = this.f2644d;
        boolean zEquals = "[DEFAULT]".equals(getName());
        AtomicReference atomicReference = k50Var.f8956f;
        Boolean boolValueOf = Boolean.valueOf(zEquals);
        while (!atomicReference.compareAndSet(null, boolValueOf)) {
            if (atomicReference.get() != null) {
                ((aj0) this.f2648h.get()).m388b();
            }
        }
        synchronized (k50Var) {
            map = new HashMap(k50Var.f8951a);
        }
        k50Var.m6679h(map, zEquals);
        ((aj0) this.f2648h.get()).m388b();
    }

    public final int hashCode() {
        return this.f2642b.hashCode();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m2205k() {
        boolean z;
        m2200a();
        jf0 jf0Var = (jf0) this.f2647g.get();
        synchronized (jf0Var) {
            z = jf0Var.f8386c;
        }
        return z;
    }

    /* JADX INFO: renamed from: l */
    public final void m2206l(boolean z) {
        Log.d("FirebaseApp", "Notifying background state change listeners.");
        Iterator it = this.f2649i.iterator();
        while (it.hasNext()) {
            C0618a c0618a = ((c01) it.next()).f1924a;
            if (!z) {
                ((aj0) c0618a.f2648h.get()).m388b();
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m2207m(boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        m2200a();
        jf0 jf0Var = (jf0) this.f2647g.get();
        synchronized (jf0Var) {
            boolean zEquals = Boolean.TRUE.equals(boolValueOf);
            jf0Var.f8384a.edit().putBoolean("firebase_data_collection_default_enabled", zEquals).apply();
            synchronized (jf0Var) {
                if (jf0Var.f8386c != zEquals) {
                    jf0Var.f8386c = zEquals;
                    jf0Var.f8385b.mo2787a(new bt0(new kf0(zEquals)));
                }
            }
        }
    }

    public final String toString() {
        se3 se3Var = new se3(this);
        se3Var.m9815d(this.f2642b, "name");
        se3Var.m9815d(this.f2643c, "options");
        return se3Var.toString();
    }
}
