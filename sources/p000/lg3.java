package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lg3 implements ut0 {

    /* JADX INFO: renamed from: B */
    public static final String f9896B = xc2.m11247j("Processor");

    /* JADX INFO: renamed from: b */
    public final Context f9899b;

    /* JADX INFO: renamed from: c */
    public final k04 f9900c;

    /* JADX INFO: renamed from: d */
    public final jf4 f9901d;

    /* JADX INFO: renamed from: e */
    public final WorkDatabase f9902e;

    /* JADX INFO: renamed from: x */
    public final List f9906x;

    /* JADX INFO: renamed from: v */
    public final HashMap f9904v = new HashMap();

    /* JADX INFO: renamed from: f */
    public final HashMap f9903f = new HashMap();

    /* JADX INFO: renamed from: y */
    public final HashSet f9907y = new HashSet();

    /* JADX INFO: renamed from: z */
    public final ArrayList f9908z = new ArrayList();

    /* JADX INFO: renamed from: a */
    public PowerManager.WakeLock f9898a = null;

    /* JADX INFO: renamed from: A */
    public final Object f9897A = new Object();

    /* JADX INFO: renamed from: w */
    public final HashMap f9905w = new HashMap();

    public lg3(Context context, k04 k04Var, jf4 jf4Var, WorkDatabase workDatabase, List list) {
        this.f9899b = context;
        this.f9900c = k04Var;
        this.f9901d = jf4Var;
        this.f9902e = workDatabase;
        this.f9906x = list;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m7193b(String str, by4 by4Var) {
        if (by4Var == null) {
            xc2.m11246h().m11249c(f9896B, "WorkerWrapper could not be found for " + str);
            return false;
        }
        by4Var.f1873F = true;
        by4Var.m1717h();
        by4Var.f1872E.cancel(true);
        if (by4Var.f1878e == null || !(by4Var.f1872E.f17384a instanceof C3068z)) {
            xc2.m11246h().m11249c(by4.f1867G, "WorkSpec " + by4Var.f1877d + " is already done. Not interrupting.");
        } else {
            by4Var.f1878e.m10617f();
        }
        xc2.m11246h().m11249c(f9896B, "WorkerWrapper interrupted for " + str);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m7194a(ut0 ut0Var) {
        synchronized (this.f9897A) {
            this.f9908z.add(ut0Var);
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m7195c(String str) {
        boolean z;
        synchronized (this.f9897A) {
            try {
                z = this.f9904v.containsKey(str) || this.f9903f.containsKey(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: d */
    public final void m7196d(ut0 ut0Var) {
        synchronized (this.f9897A) {
            this.f9908z.remove(ut0Var);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7197e(String str, s51 s51Var) {
        synchronized (this.f9897A) {
            try {
                xc2.m11246h().m11252i(f9896B, "Moving WorkSpec (" + str + ") to the foreground");
                by4 by4Var = (by4) this.f9904v.remove(str);
                if (by4Var != null) {
                    if (this.f9898a == null) {
                        PowerManager.WakeLock wakeLockM10130a = tt4.m10130a(this.f9899b, "ProcessorForegroundLck");
                        this.f9898a = wakeLockM10130a;
                        wakeLockM10130a.acquire();
                    }
                    this.f9903f.put(str, by4Var);
                    Intent intentM4115c = gb4.m4115c(this.f9899b, AbstractC2606oe.m8047B(by4Var.f1877d), s51Var);
                    Context context = this.f9899b;
                    if (Build.VERSION.SDK_INT >= 26) {
                        rx1.m9708u(context, intentM4115c);
                    } else {
                        context.startService(intentM4115c);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public final boolean m7198f(p54 p54Var, se3 se3Var) {
        gx4 gx4Var = p54Var.f13170a;
        String str = gx4Var.f6232a;
        ArrayList arrayList = new ArrayList();
        tx4 tx4Var = (tx4) this.f9902e.m1620l(new ol0(this, arrayList, str, 3));
        int i = 4;
        if (tx4Var == null) {
            xc2.m11246h().m11253k(f9896B, "Didn't find WorkSpec for id " + gx4Var);
            ((rf1) this.f9901d.f8405d).execute(new ul2(i, this, gx4Var));
            return false;
        }
        synchronized (this.f9897A) {
            try {
                if (m7195c(str)) {
                    Set set = (Set) this.f9905w.get(str);
                    if (((p54) set.iterator().next()).f13170a.f6233b == gx4Var.f6233b) {
                        set.add(p54Var);
                        xc2.m11246h().m11249c(f9896B, "Work " + gx4Var + " is already enqueued for processing");
                    } else {
                        ((rf1) this.f9901d.f8405d).execute(new ul2(i, this, gx4Var));
                    }
                    return false;
                }
                if (tx4Var.f16578t != gx4Var.f6233b) {
                    ((rf1) this.f9901d.f8405d).execute(new ul2(i, this, gx4Var));
                    return false;
                }
                Context context = this.f9899b;
                k04 k04Var = this.f9900c;
                jf4 jf4Var = this.f9901d;
                WorkDatabase workDatabase = this.f9902e;
                ay4 ay4Var = new ay4();
                new se3(16);
                ay4Var.f1204a = context.getApplicationContext();
                ay4Var.f1206c = jf4Var;
                ay4Var.f1205b = this;
                ay4Var.f1207d = k04Var;
                ay4Var.f1208e = workDatabase;
                ay4Var.f1209f = tx4Var;
                ay4Var.f1211h = arrayList;
                ay4Var.f1210g = this.f9906x;
                by4 by4Var = new by4(ay4Var);
                b04 b04Var = by4Var.f1871D;
                b04Var.mo2193a(new uk0(this, p54Var.f13170a, b04Var, 6, false), (rf1) this.f9901d.f8405d);
                this.f9904v.put(str, by4Var);
                HashSet hashSet = new HashSet();
                hashSet.add(p54Var);
                this.f9905w.put(str, hashSet);
                ((ExecutorC2514ma) this.f9901d.f8403b).execute(by4Var);
                xc2.m11246h().m11249c(f9896B, lg3.class.getSimpleName() + ": processing " + gx4Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m7199g() {
        synchronized (this.f9897A) {
            try {
                if (this.f9903f.isEmpty()) {
                    Context context = this.f9899b;
                    String str = gb4.f5748y;
                    Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                    intent.setAction("ACTION_STOP_FOREGROUND");
                    try {
                        this.f9899b.startService(intent);
                    } catch (Throwable th) {
                        xc2.m11246h().m11251f(f9896B, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.f9898a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.f9898a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // p000.ut0
    public final void onExecuted(gx4 gx4Var, boolean z) {
        synchronized (this.f9897A) {
            try {
                by4 by4Var = (by4) this.f9904v.get(gx4Var.f6232a);
                if (by4Var != null && gx4Var.equals(AbstractC2606oe.m8047B(by4Var.f1877d))) {
                    this.f9904v.remove(gx4Var.f6232a);
                }
                xc2.m11246h().m11249c(f9896B, lg3.class.getSimpleName() + ServerSentEventKt.SPACE + gx4Var.f6232a + " executed; reschedule = " + z);
                Iterator it = this.f9908z.iterator();
                while (it.hasNext()) {
                    ((ut0) it.next()).onExecuted(gx4Var, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
