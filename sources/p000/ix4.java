package p000;

import android.app.ActivityManager;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemjob.SystemJobService;
import com.zen.music.zenmusic.C1261R;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ix4 {

    /* JADX INFO: renamed from: k */
    public static ix4 f7586k;

    /* JADX INFO: renamed from: l */
    public static ix4 f7587l;

    /* JADX INFO: renamed from: m */
    public static final Object f7588m;

    /* JADX INFO: renamed from: a */
    public final Context f7589a;

    /* JADX INFO: renamed from: b */
    public final k04 f7590b;

    /* JADX INFO: renamed from: c */
    public final WorkDatabase f7591c;

    /* JADX INFO: renamed from: d */
    public final jf4 f7592d;

    /* JADX INFO: renamed from: e */
    public final List f7593e;

    /* JADX INFO: renamed from: f */
    public final lg3 f7594f;

    /* JADX INFO: renamed from: g */
    public final kd1 f7595g;

    /* JADX INFO: renamed from: h */
    public boolean f7596h;

    /* JADX INFO: renamed from: i */
    public BroadcastReceiver.PendingResult f7597i;

    /* JADX INFO: renamed from: j */
    public final by3 f7598j;

    static {
        xc2.m11247j("WorkManagerImpl");
        f7586k = null;
        f7587l = null;
        f7588m = new Object();
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0270 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0268 A[LOOP:1: B:63:0x022f->B:76:0x0268, LOOP_END] */
    public ix4(Context context, k04 k04Var, jf4 jf4Var) {
        zq3 zq3Var;
        boolean zContainsKey;
        int i;
        int i2;
        boolean z = context.getResources().getBoolean(C1261R.bool.workmanager_test_configuration);
        Context applicationContext = context.getApplicationContext();
        ExecutorC2514ma executorC2514ma = (ExecutorC2514ma) jf4Var.f8403b;
        WorkDatabase.Companion.getClass();
        applicationContext.getClass();
        executorC2514ma.getClass();
        if (z) {
            zq3Var = new zq3(applicationContext, null);
            zq3Var.f20688i = true;
        } else {
            if (o74.m7986g1("androidx.work.workdb")) {
                C0522cg.m1952l("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
                throw null;
            }
            zq3 zq3Var2 = new zq3(applicationContext, "androidx.work.workdb");
            zq3Var2.f20687h = new qh2(applicationContext);
            zq3Var = zq3Var2;
        }
        ArrayList arrayList = zq3Var.f20682c;
        zq3Var.f20685f = executorC2514ma;
        arrayList.add(C2441kz.f9543a);
        zq3Var.m12031a(zl2.f20610g);
        zq3Var.m12031a(new no3(applicationContext, 2, 3));
        zq3Var.m12031a(zl2.f20611h);
        zq3Var.m12031a(zl2.f20612i);
        zq3Var.m12031a(new no3(applicationContext, 5, 6));
        zq3Var.m12031a(zl2.f20613j);
        zq3Var.m12031a(zl2.f20614k);
        zq3Var.m12031a(zl2.f20615l);
        zq3Var.m12031a(new no3(applicationContext));
        zq3Var.m12031a(new no3(applicationContext, 10, 11));
        zq3Var.m12031a(zl2.f20607d);
        zq3Var.m12031a(zl2.f20608e);
        zq3Var.m12031a(zl2.f20609f);
        zq3Var.f20690k = false;
        zq3Var.f20691l = true;
        LinkedHashSet linkedHashSet = zq3Var.f20694o;
        Executor executor = zq3Var.f20685f;
        if (executor == null && zq3Var.f20686g == null) {
            ExecutorC2605od executorC2605od = C2652pd.f13339q;
            zq3Var.f20686g = executorC2605od;
            zq3Var.f20685f = executorC2605od;
        } else if (executor != null && zq3Var.f20686g == null) {
            zq3Var.f20686g = executor;
        } else if (executor == null) {
            zq3Var.f20685f = zq3Var.f20686g;
        }
        HashSet hashSet = zq3Var.f20695p;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                if (linkedHashSet.contains(Integer.valueOf(iIntValue))) {
                    C0522cg.m1951k(n32.m7629e(iIntValue, "Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: "));
                    throw null;
                }
            }
        }
        la4 xp0Var = zq3Var.f20687h;
        xp0Var = xp0Var == null ? new xp0(17) : xp0Var;
        if (zq3Var.f20692m > 0) {
            if (zq3Var.f20681b != null) {
                C0522cg.m1952l("Required value was null.");
                throw null;
            }
            C0522cg.m1952l("Cannot create auto-closing database for an in-memory database.");
            throw null;
        }
        Context context2 = zq3Var.f20680a;
        String str = zq3Var.f20681b;
        r55 r55Var = zq3Var.f20693n;
        boolean z2 = zq3Var.f20688i;
        int i3 = zq3Var.f20689j;
        if (i3 == 0) {
            throw null;
        }
        if (i3 == 1) {
            Object systemService = context2.getSystemService("activity");
            systemService.getClass();
            i3 = !((ActivityManager) systemService).isLowRamDevice() ? 3 : 2;
        }
        Executor executor2 = zq3Var.f20685f;
        if (executor2 == null) {
            C0522cg.m1952l("Required value was null.");
            throw null;
        }
        Executor executor3 = zq3Var.f20686g;
        if (executor3 == null) {
            C0522cg.m1952l("Required value was null.");
            throw null;
        }
        boolean z3 = zq3Var.f20690k;
        boolean z4 = zq3Var.f20691l;
        ArrayList arrayList2 = zq3Var.f20683d;
        ArrayList arrayList3 = zq3Var.f20684e;
        int i4 = i3;
        int i5 = 0;
        ah0 ah0Var = new ah0(context2, str, xp0Var, r55Var, arrayList, z2, i4, executor2, executor3, z3, z4, linkedHashSet, arrayList2, arrayList3);
        Package r14 = WorkDatabase.class.getPackage();
        r14.getClass();
        String name = r14.getName();
        String canonicalName = WorkDatabase.class.getCanonicalName();
        canonicalName.getClass();
        name.getClass();
        String strReplace = (name.length() != 0 ? canonicalName.substring(name.length() + 1) : canonicalName).replace('.', '_');
        strReplace.getClass();
        String strConcat = strReplace.concat("_Impl");
        try {
            Class<?> cls = Class.forName(name.length() == 0 ? strConcat : name + '.' + strConcat, true, WorkDatabase.class.getClassLoader());
            cls.getClass();
            br3 br3Var = (br3) cls.newInstance();
            e02 e02Var = br3Var.f1691d;
            LinkedHashMap linkedHashMap = br3Var.f1694g;
            br3Var.f1690c = br3Var.mo1180e(ah0Var);
            Set setMo1182h = br3Var.mo1182h();
            BitSet bitSet = new BitSet();
            Iterator it2 = setMo1182h.iterator();
            while (true) {
                int i6 = -1;
                if (!it2.hasNext()) {
                    int size = arrayList3.size() - 1;
                    if (size >= 0) {
                        while (true) {
                            int i7 = size - 1;
                            if (!bitSet.get(size)) {
                                C0522cg.m1952l("Unexpected auto migration specs found. Annotate AutoMigrationSpec implementation with @ProvidedAutoMigrationSpec annotation or remove this spec from the builder.");
                                throw null;
                            }
                            if (i7 < 0) {
                                break;
                            } else {
                                size = i7;
                            }
                        }
                    }
                    for (xl2 xl2Var : br3Var.mo1181f(linkedHashMap)) {
                        int i8 = xl2Var.f19049a;
                        int i9 = xl2Var.f19050b;
                        LinkedHashMap linkedHashMap2 = (LinkedHashMap) r55Var.f14600b;
                        if (linkedHashMap2.containsKey(Integer.valueOf(i8))) {
                            Map map = (Map) linkedHashMap2.get(Integer.valueOf(i8));
                            zContainsKey = (map == null ? nr0.f11321a : map).containsKey(Integer.valueOf(i9));
                        } else {
                            zContainsKey = false;
                        }
                        if (!zContainsKey) {
                            r55Var.m9457e(xl2Var);
                        }
                    }
                    br3Var.m1617g().setWriteAheadLoggingEnabled(ah0Var.f313g == 3);
                    br3Var.f1693f = ah0Var.f311e;
                    br3Var.f1689b = ah0Var.f314h;
                    ah0Var.f315i.getClass();
                    new ArrayDeque();
                    br3Var.f1692e = ah0Var.f312f;
                    Map mapMo1183i = br3Var.mo1183i();
                    BitSet bitSet2 = new BitSet();
                    for (Map.Entry entry : mapMo1183i.entrySet()) {
                        Class cls2 = (Class) entry.getKey();
                        for (Class cls3 : (List) entry.getValue()) {
                            int size2 = arrayList2.size() - 1;
                            if (size2 < 0) {
                                size2 = -1;
                                break;
                            }
                            while (true) {
                                int i10 = size2 - 1;
                                if (cls3.isAssignableFrom(arrayList2.get(size2).getClass())) {
                                    bitSet2.set(size2);
                                    break;
                                } else {
                                    if (i10 < 0) {
                                        size2 = -1;
                                        break;
                                    }
                                    size2 = i10;
                                }
                            }
                            if (!(size2 >= 0)) {
                                StringBuilder sb = new StringBuilder("A required type converter (");
                                sb.append(cls3);
                                String canonicalName2 = cls2.getCanonicalName();
                                sb.append(") for ");
                                sb.append(canonicalName2);
                                sb.append(" is missing in the database configuration.");
                                throw new IllegalArgumentException(sb.toString().toString());
                            }
                            br3Var.f1697j.put(cls3, arrayList2.get(size2));
                        }
                    }
                    int size3 = arrayList2.size() - 1;
                    if (size3 >= 0) {
                        while (true) {
                            int i11 = size3 - 1;
                            if (!bitSet2.get(size3)) {
                                a34.m142o(arrayList2.get(size3), ". Annotate TypeConverter class with @ProvidedTypeConverter annotation or remove this converter from the builder.", "Unexpected type converter ");
                                throw null;
                            }
                            if (i11 < 0) {
                                break;
                            } else {
                                size3 = i11;
                            }
                        }
                    }
                    WorkDatabase workDatabase = (WorkDatabase) br3Var;
                    Context applicationContext2 = context.getApplicationContext();
                    xc2 xc2Var = new xc2(k04Var.f8830a, i5);
                    synchronized (xc2.f18890c) {
                        xc2.f18891d = xc2Var;
                    }
                    applicationContext2.getClass();
                    Context applicationContext3 = applicationContext2.getApplicationContext();
                    applicationContext3.getClass();
                    C2531mo c2531mo = new C2531mo(applicationContext3, jf4Var, i5);
                    Context applicationContext4 = applicationContext2.getApplicationContext();
                    applicationContext4.getClass();
                    C2531mo c2531mo2 = new C2531mo(applicationContext4, jf4Var, 1);
                    Context applicationContext5 = applicationContext2.getApplicationContext();
                    applicationContext5.getClass();
                    String str2 = rs2.f14987a;
                    qs2 qs2Var = new qs2(applicationContext5, jf4Var);
                    Context applicationContext6 = applicationContext2.getApplicationContext();
                    applicationContext6.getClass();
                    C2531mo c2531mo3 = new C2531mo(applicationContext6, jf4Var, 2);
                    by3 by3Var = new by3();
                    by3Var.f1863a = c2531mo;
                    by3Var.f1864b = c2531mo2;
                    by3Var.f1865c = qs2Var;
                    by3Var.f1866d = c2531mo3;
                    this.f7598j = by3Var;
                    String str3 = vt3.f17858a;
                    nb4 nb4Var = new nb4(applicationContext2, this);
                    x83.m11186a(applicationContext2, SystemJobService.class, true);
                    xc2.m11246h().m11249c(vt3.f17858a, "Created SystemJobScheduler and enabled SystemJobService");
                    List listAsList = Arrays.asList(nb4Var, new we1(applicationContext2, k04Var, by3Var, this));
                    lg3 lg3Var = new lg3(context, k04Var, jf4Var, workDatabase, listAsList);
                    Context applicationContext7 = context.getApplicationContext();
                    this.f7589a = applicationContext7;
                    this.f7590b = k04Var;
                    this.f7592d = jf4Var;
                    this.f7591c = workDatabase;
                    this.f7593e = listAsList;
                    this.f7594f = lg3Var;
                    this.f7595g = new kd1(workDatabase, 17);
                    this.f7596h = false;
                    if (hx4.m4745a(applicationContext7)) {
                        C0522cg.m1953m("Cannot initialize WorkManager in direct boot mode");
                        throw null;
                    }
                    this.f7592d.m6477d(new r51(applicationContext7, this));
                    return;
                }
                Class cls4 = (Class) it2.next();
                int size4 = arrayList3.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int i12 = size4 - 1;
                        i = i6;
                        if (cls4.isAssignableFrom(arrayList3.get(size4).getClass())) {
                            bitSet.set(size4);
                            i2 = size4;
                            break;
                        } else if (i12 >= 0) {
                            size4 = i12;
                            i6 = i;
                        }
                    }
                    if (i2 >= 0) {
                        a34.m136i(cls4.getCanonicalName(), ") is missing in the database configuration.", "A required auto migration spec (");
                        throw null;
                    }
                    linkedHashMap.put(cls4, arrayList3.get(i2));
                } else {
                    i = -1;
                }
                i2 = i;
                if (i2 >= 0) {
                    a34.m136i(cls4.getCanonicalName(), ") is missing in the database configuration.", "A required auto migration spec (");
                    throw null;
                }
                linkedHashMap.put(cls4, arrayList3.get(i2));
            }
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + WorkDatabase.class.getCanonicalName() + ". " + strConcat + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + WorkDatabase.class + ".canonicalName");
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + WorkDatabase.class + ".canonicalName");
        }
    }

    /* JADX INFO: renamed from: b */
    public static ix4 m5792b(Context context) {
        ix4 ix4Var;
        Object obj = f7588m;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    try {
                        ix4Var = f7586k;
                        if (ix4Var == null) {
                            ix4Var = f7587l;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return ix4Var;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        if (ix4Var != null) {
            return ix4Var;
        }
        context.getApplicationContext();
        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
    }

    /* JADX INFO: renamed from: c */
    public static void m5793c(Context context, k04 k04Var) {
        synchronized (f7588m) {
            try {
                ix4 ix4Var = f7586k;
                if (ix4Var != null && f7587l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (ix4Var == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f7587l == null) {
                        f7587l = new ix4(applicationContext, k04Var, new jf4((ExecutorService) k04Var.f8834e));
                    }
                    f7586k = f7587l;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final w53 m5794a(String str, int i, r53 r53Var) {
        return new bx4(this, str, i, Collections.singletonList(r53Var)).m1677a();
    }

    /* JADX INFO: renamed from: d */
    public final void m5795d() {
        synchronized (f7588m) {
            try {
                this.f7596h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f7597i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f7597i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m5796e() {
        ArrayList arrayListM7710e;
        String str = nb4.f11086e;
        Context context = this.f7589a;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (arrayListM7710e = nb4.m7710e(context, jobScheduler)) != null && !arrayListM7710e.isEmpty()) {
            Iterator it = arrayListM7710e.iterator();
            while (it.hasNext()) {
                nb4.m7709b(jobScheduler, ((JobInfo) it.next()).getId());
            }
        }
        WorkDatabase workDatabase = this.f7591c;
        ux4 ux4VarMo1177t = workDatabase.mo1177t();
        WorkDatabase_Impl workDatabase_Impl = ux4VarMo1177t.f17334a;
        workDatabase_Impl.m1615b();
        kb4 kb4Var = ux4VarMo1177t.f17344k;
        j91 j91VarM9714a = kb4Var.m9714a();
        workDatabase_Impl.m1616c();
        try {
            j91VarM9714a.m6365b();
            workDatabase_Impl.m1621m();
            workDatabase_Impl.m1618j();
            kb4Var.m9715c(j91VarM9714a);
            vt3.m10736a(this.f7590b, workDatabase, this.f7593e);
        } catch (Throwable th) {
            workDatabase_Impl.m1618j();
            kb4Var.m9715c(j91VarM9714a);
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m5797f(p54 p54Var, se3 se3Var) {
        uk0 uk0Var = new uk0(9);
        uk0Var.f17054c = this;
        uk0Var.f17053b = p54Var;
        uk0Var.f17055d = se3Var;
        this.f7592d.m6477d(uk0Var);
    }
}
