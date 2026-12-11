package p000;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.PowerManager;
import android.os.SystemClock;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qt4 {

    /* JADX INFO: renamed from: n */
    public static volatile ScheduledExecutorService f14386n;

    /* JADX INFO: renamed from: o */
    public static final Object f14387o = new Object();

    /* JADX INFO: renamed from: a */
    public final Object f14388a;

    /* JADX INFO: renamed from: b */
    public final PowerManager.WakeLock f14389b;

    /* JADX INFO: renamed from: c */
    public int f14390c;

    /* JADX INFO: renamed from: d */
    public ScheduledFuture f14391d;

    /* JADX INFO: renamed from: e */
    public long f14392e;

    /* JADX INFO: renamed from: f */
    public final HashSet f14393f;

    /* JADX INFO: renamed from: g */
    public boolean f14394g;

    /* JADX INFO: renamed from: h */
    public ak5 f14395h;

    /* JADX INFO: renamed from: i */
    public final jc4 f14396i;

    /* JADX INFO: renamed from: j */
    public final String f14397j;

    /* JADX INFO: renamed from: k */
    public final HashMap f14398k;

    /* JADX INFO: renamed from: l */
    public final AtomicInteger f14399l;

    /* JADX INFO: renamed from: m */
    public final ScheduledExecutorService f14400m;

    public qt4(Context context) {
        boolean zBooleanValue;
        String packageName = context.getPackageName();
        this.f14388a = new Object();
        this.f14390c = 0;
        this.f14393f = new HashSet();
        this.f14394g = true;
        this.f14396i = jc4.f8332b;
        this.f14398k = new HashMap();
        this.f14399l = new AtomicInteger(0);
        lh0.m7226i("wake:com.google.firebase.iid.WakeLockHolder", "WakeLock: wakeLockName must not be empty");
        context.getApplicationContext();
        WorkSource workSource = null;
        this.f14395h = null;
        if ("com.google.android.gms".equals(context.getPackageName())) {
            this.f14397j = "wake:com.google.firebase.iid.WakeLockHolder";
        } else {
            this.f14397j = "wake:com.google.firebase.iid.WakeLockHolder".length() != 0 ? "*gcore*:".concat("wake:com.google.firebase.iid.WakeLockHolder") : new String("*gcore*:");
        }
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        if (powerManager == null) {
            StringBuilder sb = new StringBuilder(29);
            sb.append((CharSequence) "expected a non-null reference", 0, 29);
            throw new j40(sb.toString(), 12);
        }
        this.f14389b = powerManager.newWakeLock(1, "wake:com.google.firebase.iid.WakeLockHolder");
        Method method = qx4.f14445a;
        synchronized (qx4.class) {
            Boolean bool = qx4.f14447c;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = ym4.m11690e(context, "android.permission.UPDATE_DEVICE_STATS") == 0;
                qx4.f14447c = Boolean.valueOf(zBooleanValue);
            }
        }
        if (zBooleanValue) {
            int i = n74.f11013a;
            packageName = packageName == null || packageName.trim().isEmpty() ? context.getPackageName() : packageName;
            if (context.getPackageManager() != null && packageName != null) {
                try {
                    ApplicationInfo applicationInfoM11531a = cy4.m2831a(context).m11531a(0, packageName);
                    if (applicationInfoM11531a == null) {
                        Log.e("WorkSourceUtil", "Could not get applicationInfo from package: ".concat(packageName));
                    } else {
                        int i2 = applicationInfoM11531a.uid;
                        workSource = new WorkSource();
                        Method method2 = qx4.f14446b;
                        if (method2 != null) {
                            try {
                                method2.invoke(workSource, Integer.valueOf(i2), packageName);
                            } catch (Exception e) {
                                Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e);
                            }
                        } else {
                            Method method3 = qx4.f14445a;
                            if (method3 != null) {
                                try {
                                    method3.invoke(workSource, Integer.valueOf(i2));
                                } catch (Exception e2) {
                                    Log.wtf("WorkSourceUtil", "Unable to assign blame through WorkSource", e2);
                                }
                            }
                        }
                    }
                } catch (PackageManager.NameNotFoundException unused) {
                    Log.e("WorkSourceUtil", "Could not find package: ".concat(packageName));
                }
            }
            if (workSource != null) {
                try {
                    this.f14389b.setWorkSource(workSource);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e3) {
                    Log.wtf("WakeLock", e3.toString());
                }
            }
        }
        ScheduledExecutorService scheduledExecutorServiceUnconfigurableScheduledExecutorService = f14386n;
        if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
            synchronized (f14387o) {
                try {
                    scheduledExecutorServiceUnconfigurableScheduledExecutorService = f14386n;
                    if (scheduledExecutorServiceUnconfigurableScheduledExecutorService == null) {
                        scheduledExecutorServiceUnconfigurableScheduledExecutorService = Executors.unconfigurableScheduledExecutorService(Executors.newScheduledThreadPool(1));
                        f14386n = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f14400m = scheduledExecutorServiceUnconfigurableScheduledExecutorService;
    }

    /* JADX INFO: renamed from: a */
    public final void m9402a() {
        this.f14399l.incrementAndGet();
        long jMin = Math.min(60000L, Math.max(Math.min(Long.MAX_VALUE, 31622400000L), 1L));
        synchronized (this.f14388a) {
            try {
                if (!m9403b()) {
                    this.f14395h = ak5.f413a;
                    this.f14389b.acquire();
                    this.f14396i.getClass();
                    SystemClock.elapsedRealtime();
                }
                this.f14390c++;
                if (this.f14394g) {
                    TextUtils.isEmpty(null);
                }
                ul5 ul5Var = (ul5) this.f14398k.get(null);
                if (ul5Var == null) {
                    ul5Var = new ul5();
                    this.f14398k.put(null, ul5Var);
                }
                ul5Var.f17073a++;
                this.f14396i.getClass();
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = Long.MAX_VALUE - jElapsedRealtime > jMin ? jElapsedRealtime + jMin : Long.MAX_VALUE;
                if (j > this.f14392e) {
                    this.f14392e = j;
                    ScheduledFuture scheduledFuture = this.f14391d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                    }
                    this.f14391d = this.f14400m.schedule(new k35(this, 3), jMin, TimeUnit.MILLISECONDS);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m9403b() {
        boolean z;
        synchronized (this.f14388a) {
            z = this.f14390c > 0;
        }
        return z;
    }

    /* JADX INFO: renamed from: c */
    public final void m9404c() {
        if (this.f14399l.decrementAndGet() < 0) {
            Log.e("WakeLock", String.valueOf(this.f14397j).concat(" release without a matched acquire!"));
        }
        synchronized (this.f14388a) {
            try {
                if (this.f14394g) {
                    TextUtils.isEmpty(null);
                }
                if (this.f14398k.containsKey(null)) {
                    ul5 ul5Var = (ul5) this.f14398k.get(null);
                    if (ul5Var != null) {
                        int i = ul5Var.f17073a - 1;
                        ul5Var.f17073a = i;
                        if (i == 0) {
                            this.f14398k.remove(null);
                        }
                    }
                } else {
                    Log.w("WakeLock", String.valueOf(this.f14397j).concat(" counter does not exist"));
                }
                m9406e();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m9405d() {
        HashSet hashSet = this.f14393f;
        if (hashSet.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(hashSet);
        hashSet.clear();
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        xh2.m11303i();
    }

    /* JADX INFO: renamed from: e */
    public final void m9406e() {
        synchronized (this.f14388a) {
            try {
                if (m9403b()) {
                    if (this.f14394g) {
                        int i = this.f14390c - 1;
                        this.f14390c = i;
                        if (i > 0) {
                            return;
                        }
                    } else {
                        this.f14390c = 0;
                    }
                    m9405d();
                    Iterator it = this.f14398k.values().iterator();
                    while (it.hasNext()) {
                        ((ul5) it.next()).f17073a = 0;
                    }
                    this.f14398k.clear();
                    ScheduledFuture scheduledFuture = this.f14391d;
                    if (scheduledFuture != null) {
                        scheduledFuture.cancel(false);
                        this.f14391d = null;
                        this.f14392e = 0L;
                    }
                    if (this.f14389b.isHeld()) {
                        try {
                            try {
                                this.f14389b.release();
                                if (this.f14395h != null) {
                                    this.f14395h = null;
                                }
                            } catch (RuntimeException e) {
                                if (!e.getClass().equals(RuntimeException.class)) {
                                    throw e;
                                }
                                Log.e("WakeLock", String.valueOf(this.f14397j).concat(" failed to release!"), e);
                                if (this.f14395h != null) {
                                    this.f14395h = null;
                                }
                            }
                        } catch (Throwable th) {
                            if (this.f14395h != null) {
                                this.f14395h = null;
                            }
                            throw th;
                        }
                    } else {
                        Log.e("WakeLock", String.valueOf(this.f14397j).concat(" should be held!"));
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
