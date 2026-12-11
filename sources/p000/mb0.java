package p000;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import android.os.ProfilingTrigger;
import android.os.StatFs;
import android.system.OsConstants;
import android.text.TextUtils;
import android.util.Base64;
import android.util.JsonReader;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStreamWriter;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableSet;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class mb0 {

    /* JADX INFO: renamed from: t */
    public static final fb0 f10437t = new fb0(1);

    /* JADX INFO: renamed from: u */
    public static final Charset f10438u = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a */
    public final Context f10439a;

    /* JADX INFO: renamed from: b */
    public final C1466g5 f10440b;

    /* JADX INFO: renamed from: c */
    public final se3 f10441c;

    /* JADX INFO: renamed from: d */
    public final mj4 f10442d;

    /* JADX INFO: renamed from: e */
    public final gd0 f10443e;

    /* JADX INFO: renamed from: f */
    public final fq1 f10444f;

    /* JADX INFO: renamed from: g */
    public final kz0 f10445g;

    /* JADX INFO: renamed from: h */
    public final C2868uc f10446h;

    /* JADX INFO: renamed from: i */
    public final kx4 f10447i;

    /* JADX INFO: renamed from: j */
    public final vb0 f10448j;

    /* JADX INFO: renamed from: k */
    public final InterfaceC2356j8 f10449k;

    /* JADX INFO: renamed from: l */
    public final gb0 f10450l;

    /* JADX INFO: renamed from: m */
    public final ez3 f10451m;

    /* JADX INFO: renamed from: n */
    public cd0 f10452n;

    /* JADX INFO: renamed from: o */
    public C2527ml f10453o = null;

    /* JADX INFO: renamed from: p */
    public final TaskCompletionSource f10454p = new TaskCompletionSource();

    /* JADX INFO: renamed from: q */
    public final TaskCompletionSource f10455q = new TaskCompletionSource();

    /* JADX INFO: renamed from: r */
    public final TaskCompletionSource f10456r = new TaskCompletionSource();

    /* JADX INFO: renamed from: s */
    public final AtomicBoolean f10457s = new AtomicBoolean(false);

    public mb0(Context context, fq1 fq1Var, C1466g5 c1466g5, kz0 kz0Var, se3 se3Var, C2868uc c2868uc, mj4 mj4Var, kx4 kx4Var, ez3 ez3Var, vb0 vb0Var, InterfaceC2356j8 interfaceC2356j8, gb0 gb0Var, gd0 gd0Var) {
        this.f10439a = context;
        this.f10444f = fq1Var;
        this.f10440b = c1466g5;
        this.f10445g = kz0Var;
        this.f10441c = se3Var;
        this.f10446h = c2868uc;
        this.f10442d = mj4Var;
        this.f10447i = kx4Var;
        this.f10448j = vb0Var;
        this.f10449k = interfaceC2356j8;
        this.f10450l = gb0Var;
        this.f10451m = ez3Var;
        this.f10443e = gd0Var;
    }

    /* JADX INFO: renamed from: a */
    public static void m7436a(mb0 mb0Var, String str, ProfilingResult profilingResult) {
        String str2;
        int triggerType = profilingResult.getTriggerType();
        if (triggerType == 8) {
            str2 = "trigger-type-anomaly";
        } else {
            str2 = triggerType == 7 ? "trigger-type-oom" : "trigger-type-unknown";
        }
        try {
            if (mb0Var.f10445g.m7010d(str, str2).createNewFile()) {
                return;
            }
            String str3 = "Trigger file " + str2 + " exists for session: " + str;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
        } catch (IOException unused) {
            Log.e("FirebaseCrashlytics", "Unable to touch trigger file ".concat(str2), null);
        }
    }

    /* JADX INFO: renamed from: b */
    public static Task m7437b(mb0 mb0Var) {
        Task taskCall;
        ArrayList arrayList = new ArrayList();
        for (File file : kz0.m7008h(((File) mb0Var.f10445g.f9546c).listFiles(f10437t))) {
            try {
                long j = Long.parseLong(file.getName().substring(3));
                try {
                    Class.forName("com.google.firebase.crash.FirebaseCrash");
                    Log.w("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, FirebaseCrash exists", null);
                    taskCall = Tasks.forResult(null);
                } catch (ClassNotFoundException unused) {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        Log.d("FirebaseCrashlytics", "Logging app exception event to Firebase Analytics", null);
                    }
                    taskCall = Tasks.call(new ScheduledThreadPoolExecutor(1), new lb0(mb0Var, j));
                }
                arrayList.add(taskCall);
            } catch (NumberFormatException unused2) {
                Log.w("FirebaseCrashlytics", "Could not parse app exception timestamp from file " + file.getName(), null);
            }
            file.delete();
        }
        return Tasks.whenAll(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:200:0x063e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v24 */
    /* JADX WARN: Type inference failed for: r10v25, types: [int] */
    /* JADX WARN: Type inference failed for: r10v42 */
    /* JADX WARN: Type inference failed for: r32v0, types: [boolean] */
    /* JADX INFO: renamed from: c */
    public final void m7438c(boolean z, C2527ml c2527ml, boolean z2) throws Throwable {
        ArrayList arrayList;
        int i;
        int i2;
        boolean z3;
        String str;
        String strSubstring;
        boolean z4;
        String[] list;
        Throwable th;
        List listM12002b;
        String strM3488c;
        int i3;
        List listUnmodifiableList;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2;
        gd0.m4141a();
        ArrayList arrayList2 = new ArrayList(this.f10451m.f4700b.m331d());
        if (arrayList2.size() <= z) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No open sessions to be closed.", null);
                return;
            }
            return;
        }
        final String str2 = (String) arrayList2.get(z == true ? 1 : 0);
        if (z2 && c2527ml.m7523b().f3352b.f1931b) {
            int i4 = Build.VERSION.SDK_INT;
            if (i4 >= 30) {
                List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) this.f10439a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons.size() != 0) {
                    kz0 kz0Var = this.f10445g;
                    kx4 kx4Var = new kx4(kz0Var);
                    kx4Var.f9528b = kx4.f9525c;
                    if (str2 != null) {
                        kx4Var.f9528b = new xj3(kz0Var.m7010d(str2, "userlog"));
                    }
                    kz0 kz0Var2 = this.f10445g;
                    gd0 gd0Var = this.f10443e;
                    zk2 zk2Var = new zk2(kz0Var2);
                    i = 4;
                    mj4 mj4Var = new mj4(str2, kz0Var2, gd0Var);
                    i2 = 8;
                    ((f52) ((AtomicMarkableReference) ((u11) mj4Var.f10654d).f16667c).getReference()).m3547c(zk2Var.m12006c(str2, false));
                    ((f52) ((AtomicMarkableReference) ((u11) mj4Var.f10655e).f16667c).getReference()).m3547c(zk2Var.m12006c(str2, true));
                    ((AtomicMarkableReference) mj4Var.f10657v).set(zk2Var.m12007d(str2), false);
                    C2990x7 c2990x7 = (C2990x7) mj4Var.f10656f;
                    File fileM7010d = kz0Var2.m7010d(str2, "rollouts-state");
                    if (!fileM7010d.exists() || fileM7010d.length() == 0) {
                        zk2.m12005g(fileM7010d, "The file has a length of zero for session: " + str2);
                        listM12002b = Collections.EMPTY_LIST;
                    } else {
                        try {
                            fileInputStream2 = new FileInputStream(fileM7010d);
                            try {
                                try {
                                    listM12002b = zk2.m12002b(u30.m10258S(fileInputStream2));
                                    String str3 = "Loaded rollouts state:\n" + listM12002b + "\nfor session " + str2;
                                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                        Log.d("FirebaseCrashlytics", str3, null);
                                    }
                                    u30.m10294o(fileInputStream2, "Failed to close rollouts state file.");
                                } catch (Exception e) {
                                    e = e;
                                    Log.w("FirebaseCrashlytics", "Error deserializing rollouts state.", e);
                                    zk2.m12004f(fileM7010d);
                                    u30.m10294o(fileInputStream2, "Failed to close rollouts state file.");
                                    listM12002b = Collections.EMPTY_LIST;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                fileInputStream = fileInputStream2;
                                u30.m10294o(fileInputStream, "Failed to close rollouts state file.");
                                throw th;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            fileInputStream2 = null;
                        } catch (Throwable th3) {
                            th = th3;
                            fileInputStream = null;
                            u30.m10294o(fileInputStream, "Failed to close rollouts state file.");
                            throw th;
                        }
                    }
                    synchronized (c2990x7) {
                        ((ArrayList) c2990x7.f18755c).clear();
                        if (listM12002b.size() > c2990x7.f18754b) {
                            Log.w("FirebaseCrashlytics", "Ignored 0 entries when adding rollout assignments. Maximum allowable: " + c2990x7.f18754b, null);
                            ((ArrayList) c2990x7.f18755c).addAll(listM12002b.subList(0, c2990x7.f18754b));
                        } else {
                            ((ArrayList) c2990x7.f18755c).addAll(listM12002b);
                        }
                    }
                    ez3 ez3Var = this.f10451m;
                    final int i5 = 0;
                    ApplicationExitInfo applicationExitInfoM3491e = ez3Var.m3491e(str2, historicalProcessExitReasons, new Predicate() { // from class: cz3
                        @Override // java.util.function.Predicate
                        public final boolean test(Object obj) {
                            ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) obj;
                            switch (i5) {
                                case 0:
                                    return applicationExitInfo.getReason() == 6;
                                default:
                                    return (applicationExitInfo.getReason() == 3 && applicationExitInfo.getDescription() != null && applicationExitInfo.getDescription().contains("OOM")) || (applicationExitInfo.getReason() == 2 && applicationExitInfo.getStatus() == OsConstants.SIGKILL);
                            }
                        }
                    });
                    if (applicationExitInfoM3491e == null) {
                        String strM7632h = n32.m7632h("No relevant ApplicationExitInfo occurred during session: ", str2);
                        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                            Log.v("FirebaseCrashlytics", strM7632h, null);
                        }
                        arrayList = arrayList2;
                    } else {
                        yc0 yc0Var = ez3Var.f4699a;
                        try {
                            InputStream traceInputStream = applicationExitInfoM3491e.getTraceInputStream();
                            strM3488c = traceInputStream != null ? ez3.m3488c(traceInputStream) : null;
                        } catch (IOException e3) {
                            Log.w("FirebaseCrashlytics", "Could not get input trace in application exit info: " + applicationExitInfoM3491e.toString() + " Error: " + e3, null);
                        }
                        C2611oj c2611oj = new C2611oj();
                        c2611oj.f11856d = applicationExitInfoM3491e.getImportance();
                        c2611oj.f11862j = (byte) (c2611oj.f11862j | 4);
                        String processName = applicationExitInfoM3491e.getProcessName();
                        if (processName == null) {
                            C0522cg.m1954n("Null processName");
                            return;
                        }
                        c2611oj.f11854b = processName;
                        c2611oj.f11855c = applicationExitInfoM3491e.getReason();
                        c2611oj.f11862j = (byte) (c2611oj.f11862j | 2);
                        c2611oj.f11859g = applicationExitInfoM3491e.getTimestamp();
                        c2611oj.f11862j = (byte) (c2611oj.f11862j | 32);
                        c2611oj.f11853a = applicationExitInfoM3491e.getPid();
                        c2611oj.f11862j = (byte) (c2611oj.f11862j | 1);
                        c2611oj.f11857e = applicationExitInfoM3491e.getPss();
                        c2611oj.f11862j = (byte) (c2611oj.f11862j | 8);
                        c2611oj.f11858f = applicationExitInfoM3491e.getRss();
                        c2611oj.f11862j = (byte) (c2611oj.f11862j | 16);
                        c2611oj.f11860h = strM3488c;
                        C2662pj c2662pjM8149a = c2611oj.m8149a();
                        int i6 = yc0Var.f19577a.getResources().getConfiguration().orientation;
                        C0526ck c0526ck = new C0526ck();
                        c0526ck.f2313b = "anr";
                        long j = c2662pjM8149a.f13484g;
                        c0526ck.f2312a = j;
                        c0526ck.f2318g = (byte) (c0526ck.f2318g | 1);
                        C2868uc c2868uc = yc0Var.f19579c;
                        if (!yc0Var.f19581e.m7523b().f3352b.f1932c || c2868uc.f16884c.size() <= 0) {
                            arrayList = arrayList2;
                            i3 = i6;
                            listUnmodifiableList = null;
                        } else {
                            ArrayList arrayList3 = new ArrayList();
                            Iterator it = c2868uc.f16884c.iterator();
                            while (it.hasNext()) {
                                C1329dt c1329dt = (C1329dt) it.next();
                                int i7 = i6;
                                String str4 = c1329dt.f3888a;
                                if (str4 == null) {
                                    C0522cg.m1954n("Null libraryName");
                                    return;
                                }
                                Iterator it2 = it;
                                String str5 = c1329dt.f3889b;
                                if (str5 == null) {
                                    C0522cg.m1954n("Null arch");
                                    return;
                                }
                                String str6 = c1329dt.f3890c;
                                if (str6 == null) {
                                    C0522cg.m1954n("Null buildId");
                                    return;
                                }
                                arrayList3.add(new C2705qj(str5, str4, str6));
                                it = it2;
                                i6 = i7;
                                arrayList2 = arrayList2;
                            }
                            arrayList = arrayList2;
                            i3 = i6;
                            listUnmodifiableList = Collections.unmodifiableList(arrayList3);
                        }
                        C2611oj c2611oj2 = new C2611oj();
                        c2611oj2.f11856d = c2662pjM8149a.f13481d;
                        byte b = (byte) (c2611oj2.f11862j | 4);
                        c2611oj2.f11862j = b;
                        String str7 = c2662pjM8149a.f13479b;
                        if (str7 == null) {
                            C0522cg.m1954n("Null processName");
                            return;
                        }
                        c2611oj2.f11854b = str7;
                        c2611oj2.f11855c = c2662pjM8149a.f13480c;
                        c2611oj2.f11859g = j;
                        c2611oj2.f11853a = c2662pjM8149a.f13478a;
                        c2611oj2.f11857e = c2662pjM8149a.f13482e;
                        c2611oj2.f11858f = c2662pjM8149a.f13483f;
                        c2611oj2.f11862j = (byte) (((byte) (((byte) (((byte) (((byte) (b | 2)) | 32)) | 1)) | 8)) | 16);
                        c2611oj2.f11860h = c2662pjM8149a.f13485h;
                        c2611oj2.f11861i = listUnmodifiableList;
                        C2662pj c2662pjM8149a2 = c2611oj2.m8149a();
                        int i8 = c2662pjM8149a2.f13481d;
                        Boolean boolValueOf = Boolean.valueOf(i8 != 100);
                        String str8 = c2662pjM8149a2.f13479b;
                        int i9 = c2662pjM8149a2.f13478a;
                        str8.getClass();
                        C2567nk c2567nk = new C2567nk();
                        c2567nk.f11204a = str8;
                        c2567nk.f11205b = i9;
                        byte b2 = (byte) (c2567nk.f11208e | 1);
                        c2567nk.f11206c = i8;
                        c2567nk.f11207d = false;
                        c2567nk.f11208e = (byte) (((byte) (b2 | 2)) | 4);
                        C2612ok c2612okM7761a = c2567nk.m7761a();
                        C2369jk c2369jkM11584e = yc0.m11584e();
                        List listM11585a = yc0Var.m11585a();
                        if (listM11585a == null) {
                            C0522cg.m1954n("Null binaries");
                            return;
                        }
                        c0526ck.f2314c = new C1444fk(new C1484gk(null, null, c2662pjM8149a2, null, c2369jkM11584e, listM11585a), null, null, boolValueOf, c2612okM7761a, null, i3);
                        c0526ck.f2315d = yc0Var.m11586b(i3);
                        C1318dk c1318dkM1985a = c0526ck.m1985a();
                        String strM7632h2 = n32.m7632h("Persisting anr for session ", str2);
                        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                            Log.d("FirebaseCrashlytics", strM7632h2, null);
                        }
                        ez3Var.f4700b.m332e(ez3.m3487b(ez3.m3486a(c1318dkM1985a, kx4Var, mj4Var, Collections.EMPTY_MAP), mj4Var), str2, true);
                    }
                } else {
                    arrayList = arrayList2;
                    i = 4;
                    i2 = 8;
                    String strM7632h3 = n32.m7632h("No ApplicationExitInfo available. Session: ", str2);
                    if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                        Log.v("FirebaseCrashlytics", strM7632h3, null);
                    }
                }
            } else {
                arrayList = arrayList2;
                i = 4;
                i2 = 8;
                String strM7629e = n32.m7629e(i4, "ANR feature enabled, but device is API ");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", strM7629e, null);
                }
            }
        } else {
            arrayList = arrayList2;
            i = 4;
            i2 = 8;
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "ANR feature disabled.", null);
            }
        }
        if (z2 && this.f10448j.m10634c()) {
            String strM7632h4 = n32.m7632h("Finalizing native report for session ", str2);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                th = null;
                Log.v("FirebaseCrashlytics", strM7632h4, null);
            } else {
                th = null;
            }
            this.f10448j.m10632a().getClass();
            Log.w("FirebaseCrashlytics", "No minidump data found for session " + str2, th);
            Log.i("FirebaseCrashlytics", "No Tombstones data found for session " + str2, th);
            Log.w("FirebaseCrashlytics", "No native core present", th);
        }
        if (Build.VERSION.SDK_INT >= 37) {
            ActivityManager activityManager = (ActivityManager) this.f10439a.getSystemService("activity");
            kz0 kz0Var3 = this.f10445g;
            fb0 fb0Var = new fb0(2);
            kz0Var3.getClass();
            File file = new File((File) kz0Var3.f9547d, str2);
            file.mkdirs();
            List list2 = (List) kz0.m7008h(file.listFiles(fb0Var)).stream().map(new ib0(0)).filter(new jb0(0)).collect(Collectors.toList());
            List<ApplicationExitInfo> historicalProcessExitReasons2 = activityManager.getHistoricalProcessExitReasons(null, 0, 0);
            final ez3 ez3Var2 = this.f10451m;
            ez3Var2.getClass();
            Optional optionalFindFirst = list2.stream().findFirst();
            if (!optionalFindFirst.isPresent()) {
                final int i10 = 1;
                optionalFindFirst = ez3Var2.m3491e(str2, historicalProcessExitReasons2, new Predicate() { // from class: cz3
                    @Override // java.util.function.Predicate
                    public final boolean test(Object obj) {
                        ApplicationExitInfo applicationExitInfo = (ApplicationExitInfo) obj;
                        switch (i10) {
                            case 0:
                                return applicationExitInfo.getReason() == 6;
                            default:
                                return (applicationExitInfo.getReason() == 3 && applicationExitInfo.getDescription() != null && applicationExitInfo.getDescription().contains("OOM")) || (applicationExitInfo.getReason() == 2 && applicationExitInfo.getStatus() == OsConstants.SIGKILL);
                        }
                    }
                }) != null ? Optional.of(7) : Optional.empty();
                Objects.requireNonNull(optionalFindFirst);
            }
            optionalFindFirst.ifPresent(new Consumer() { // from class: dz3
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    String str9 = str2;
                    ad0 ad0Var = ez3Var2.f4700b;
                    C2875uj c2875uj = new C2875uj(new C2921vj(((Integer) obj).intValue()));
                    try {
                        ad0.f204g.getClass();
                        ad0.m328g(ad0Var.f208b.m7010d(str9, "profiling-manager-info"), zc0.f20426a.m6875u(c2875uj));
                    } catch (IOException e4) {
                        Log.w("FirebaseCrashlytics", "Could not persist Profiling Manager info " + str9, e4);
                    }
                }
            });
        }
        if (z != 0) {
            z3 = false;
            str = (String) arrayList.get(0);
        } else {
            z3 = false;
            this.f10450l.m4108a(null);
            str = null;
        }
        ez3 ez3Var3 = this.f10451m;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        ad0 ad0Var = ez3Var3.f4700b;
        kz0 kz0Var4 = ad0Var.f208b;
        kz0Var4.m7009b(".com.google.firebase.crashlytics");
        kz0Var4.m7009b(".com.google.firebase.crashlytics-ndk");
        if (!((String) kz0Var4.f9544a).isEmpty()) {
            kz0Var4.m7009b(".com.google.firebase.crashlytics.files.v1");
            final String str9 = ".com.google.firebase.crashlytics.files.v2" + File.pathSeparator;
            File file2 = (File) kz0Var4.f9545b;
            if (file2.exists() && (list = file2.list(new FilenameFilter() { // from class: jz0
                @Override // java.io.FilenameFilter
                public final boolean accept(File file3, String str10) {
                    return str10.startsWith(str9);
                }
            })) != null) {
                int length = list.length;
                for (?? r10 = z3; r10 < length; r10++) {
                    kz0Var4.m7009b(list[r10]);
                }
            }
        }
        NavigableSet<String> navigableSetM331d = ad0Var.m331d();
        if (str != null) {
            navigableSetM331d.remove(str);
        }
        int i11 = i2;
        if (navigableSetM331d.size() > i11) {
            while (navigableSetM331d.size() > i11) {
                String str10 = (String) navigableSetM331d.last();
                String strM7632h5 = n32.m7632h("Removing session over cap: ", str10);
                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                    Log.d("FirebaseCrashlytics", strM7632h5, null);
                }
                kz0.m7007g(new File((File) kz0Var4.f9547d, str10));
                navigableSetM331d.remove(str10);
            }
        }
        for (String str11 : navigableSetM331d) {
            String strM7632h6 = n32.m7632h("Finalizing report for session ", str11);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", strM7632h6, null);
            }
            zc0 zc0Var = ad0.f204g;
            fb0 fb0Var2 = ad0.f206i;
            File file3 = new File((File) kz0Var4.f9547d, str11);
            file3.mkdirs();
            List<File> listM7008h = kz0.m7008h(file3.listFiles(fb0Var2));
            if (listM7008h.isEmpty()) {
                String strM7633i = n32.m7633i("Session ", str11, " has no events.");
                if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                    Log.v("FirebaseCrashlytics", strM7633i, null);
                }
            } else {
                Collections.sort(listM7008h);
                ArrayList arrayList4 = new ArrayList();
                boolean z5 = z3;
                for (File file4 : listM7008h) {
                    try {
                        String strM327f = ad0.m327f(file4);
                        zc0Var.getClass();
                        try {
                            JsonReader jsonReader = new JsonReader(new StringReader(strM327f));
                            try {
                                C1318dk c1318dkM11943e = zc0.m11943e(jsonReader);
                                jsonReader.close();
                                arrayList4.add(ad0Var.m329a(str11, c1318dkM11943e));
                                if (z5) {
                                    z4 = true;
                                } else {
                                    String name = file4.getName();
                                    if (name.startsWith("event") && name.endsWith("_")) {
                                        z4 = true;
                                    } else {
                                        z4 = z3;
                                    }
                                }
                                z5 = z4;
                            } catch (Throwable th4) {
                                try {
                                    jsonReader.close();
                                } catch (Throwable th5) {
                                    th4.addSuppressed(th5);
                                }
                                throw th4;
                            }
                        } catch (IllegalStateException e4) {
                            throw new IOException(e4);
                        }
                    } catch (IOException e5) {
                        Log.w("FirebaseCrashlytics", "Could not add event to report for " + file4, e5);
                    }
                }
                if (arrayList4.isEmpty()) {
                    Log.w("FirebaseCrashlytics", "Could not parse event files for session " + str11, null);
                } else {
                    String strM12007d = new zk2(kz0Var4).m12007d(str11);
                    lx4 lx4Var = ad0Var.f210d.f5734b;
                    synchronized (lx4Var) {
                        if (Objects.equals((String) lx4Var.f10256c, str11)) {
                            strSubstring = (String) lx4Var.f10257d;
                        } else {
                            kz0 kz0Var5 = (kz0) lx4Var.f10255b;
                            fb0 fb0Var3 = lx4.f10251v;
                            File file5 = new File((File) kz0Var5.f9547d, str11);
                            file5.mkdirs();
                            List listM7008h2 = kz0.m7008h(file5.listFiles(fb0Var3));
                            if (listM7008h2.isEmpty()) {
                                Log.w("FirebaseCrashlytics", "Unable to read App Quality Sessions session id.", null);
                                strSubstring = null;
                            } else {
                                strSubstring = ((File) Collections.min(listM7008h2, lx4.f10252w)).getName().substring(i);
                            }
                        }
                    }
                    File fileM7010d2 = kz0Var4.m7010d(str11, "report");
                    try {
                        String strM327f2 = ad0.m327f(fileM7010d2);
                        zc0Var.getClass();
                        C2525mj c2525mjM11948j = zc0.m11948j(strM327f2);
                        C2471lj c2471ljM7510a = c2525mjM11948j.m7510a();
                        wc0 wc0Var = c2525mjM11948j.f10643k;
                        if (wc0Var != null) {
                            try {
                                C2962wj c2962wjMo10977a = wc0Var.mo10977a();
                                c2962wjMo10977a.f18378e = Long.valueOf(jCurrentTimeMillis);
                                c2962wjMo10977a.f18379f = z5;
                                try {
                                    c2962wjMo10977a.f18386m = (byte) (c2962wjMo10977a.f18386m | 2);
                                    if (strM12007d != null) {
                                        c2962wjMo10977a.f18381h = new C3050yk(strM12007d);
                                    }
                                    c2471ljM7510a.f9970j = c2962wjMo10977a.m11026a();
                                } catch (IOException e6) {
                                    e = e6;
                                    Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + fileM7010d2, e);
                                    kz0.m7007g(new File((File) kz0Var4.f9547d, str11));
                                    z3 = false;
                                    i = 4;
                                }
                            } catch (IOException e7) {
                                e = e7;
                            }
                        }
                        C2525mj c2525mjM7247a = c2471ljM7510a.m7247a();
                        C2471lj c2471ljM7510a2 = c2525mjM7247a.m7510a();
                        c2471ljM7510a2.f9967g = strSubstring;
                        wc0 wc0Var2 = c2525mjM7247a.f10643k;
                        if (wc0Var2 != null) {
                            C2962wj c2962wjMo10977a2 = wc0Var2.mo10977a();
                            c2962wjMo10977a2.f18376c = strSubstring;
                            c2471ljM7510a2.f9970j = c2962wjMo10977a2.m11026a();
                        }
                        C2525mj c2525mjM7247a2 = c2471ljM7510a2.m7247a();
                        wc0 wc0Var3 = c2525mjM7247a2.f10643k;
                        if (wc0Var3 == null) {
                            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
                        }
                        C2471lj c2471ljM7510a3 = c2525mjM7247a2.m7510a();
                        C2962wj c2962wjMo10977a3 = wc0Var3.mo10977a();
                        c2962wjMo10977a3.f18384k = arrayList4;
                        c2471ljM7510a3.f9970j = c2962wjMo10977a3.m11026a();
                        C2525mj c2525mjM7247a3 = c2471ljM7510a3.m7247a();
                        wc0 wc0Var4 = c2525mjM7247a3.f10643k;
                        if (wc0Var4 != null) {
                            String str12 = "appQualitySessionId: " + strSubstring;
                            try {
                                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                    try {
                                        Log.d("FirebaseCrashlytics", str12, null);
                                    } catch (IOException e8) {
                                        e = e8;
                                        Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + fileM7010d2, e);
                                    }
                                }
                                ad0.m328g(z5 ? new File((File) kz0Var4.f9549f, ((C3005xj) wc0Var4).f19010b) : new File((File) kz0Var4.f9548e, ((C3005xj) wc0Var4).f19010b), zc0.f20426a.m6875u(c2525mjM7247a3));
                            } catch (IOException e9) {
                                e = e9;
                                Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + fileM7010d2, e);
                            }
                        }
                        e = e8;
                    } catch (IOException e10) {
                        e = e10;
                    }
                    Log.w("FirebaseCrashlytics", "Could not synthesize final report file for " + fileM7010d2, e);
                }
                kz0.m7007g(new File((File) kz0Var4.f9547d, str11));
                z3 = false;
                i = 4;
            }
            kz0.m7007g(new File((File) kz0Var4.f9547d, str11));
            z3 = false;
            i = 4;
        }
        xc2 xc2Var = ad0Var.f209c.m7523b().f3351a;
        ArrayList arrayListM330c = ad0Var.m330c();
        int size = arrayListM330c.size();
        if (size <= 4) {
            return;
        }
        Iterator it3 = arrayListM330c.subList(4, size).iterator();
        while (it3.hasNext()) {
            ((File) it3.next()).delete();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m7439d(String str, Boolean bool) {
        String str2;
        String str3;
        String str4;
        int i;
        Integer num;
        Map mapUnmodifiableMap;
        List listUnmodifiableList;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        String strM7632h = n32.m7632h("Opening a new session with ID ", str);
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", strM7632h, null);
        }
        Locale locale = Locale.US;
        fq1 fq1Var = this.f10444f;
        C2868uc c2868uc = this.f10446h;
        C0039am c0039am = new C0039am(fq1Var.f5327c, c2868uc.f16887f, c2868uc.f16888g, fq1Var.m3839c().f7287a, ba0.m1365d(c2868uc.f16885d != null ? 4 : 1), c2868uc.f16889h);
        String str5 = Build.VERSION.RELEASE;
        String str6 = Build.VERSION.CODENAME;
        C0528cm c0528cm = new C0528cm(u30.m10251I());
        Context context = this.f10439a;
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        t30 t30Var = t30.f15822a;
        String str7 = Build.CPU_ABI;
        if (!TextUtils.isEmpty(str7)) {
            t30 t30Var2 = (t30) t30.f15823b.get(str7.toLowerCase(locale));
            if (t30Var2 != null) {
                t30Var = t30Var2;
            }
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Architecture#getValue()::Build.CPU_ABI returned null or empty", null);
        }
        int iOrdinal = t30Var.ordinal();
        String str8 = Build.MODEL;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jM10282i = u30.m10282i(context);
        boolean zM10250H = u30.m10250H();
        int iM10312z = u30.m10312z();
        String str9 = Build.MANUFACTURER;
        String str10 = Build.PRODUCT;
        this.f10448j.m10635d(str, jCurrentTimeMillis, new C3096zl(c0039am, c0528cm, new C0484bm(iOrdinal, iAvailableProcessors, jM10282i, blockCount, zM10250H, iM10312z)));
        if (!bool.booleanValue() || str == null) {
            str2 = str6;
            str3 = str9;
            str4 = str10;
            i = 4;
        } else {
            mj4 mj4Var = this.f10442d;
            synchronized (((String) mj4Var.f10653c)) {
                mj4Var.f10653c = str;
                f52 f52Var = (f52) ((AtomicMarkableReference) ((u11) mj4Var.f10654d).f16667c).getReference();
                synchronized (f52Var) {
                    mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(f52Var.f4832a));
                }
                C2990x7 c2990x7 = (C2990x7) mj4Var.f10656f;
                synchronized (c2990x7) {
                    listUnmodifiableList = Collections.unmodifiableList(new ArrayList((ArrayList) c2990x7.f18755c));
                }
                str3 = str9;
                str2 = str6;
                str4 = str10;
                i = 4;
                ((gd0) mj4Var.f10652b).f5783b.m3047d(new RunnableC1395eo(mj4Var, str, mapUnmodifiableMap, listUnmodifiableList, 13));
            }
        }
        kx4 kx4Var = this.f10447i;
        ((ry0) kx4Var.f9528b).mo6380a();
        kx4Var.f9528b = kx4.f9525c;
        if (str != null) {
            kx4Var.f9528b = new xj3(((kz0) kx4Var.f9527a).m7010d(str, "userlog"));
        }
        this.f10450l.m4108a(str);
        ez3 ez3Var = this.f10451m;
        yc0 yc0Var = ez3Var.f4699a;
        Charset charset = xc0.f18886a;
        C2471lj c2471lj = new C2471lj();
        c2471lj.f9961a = "20.1.1";
        C2868uc c2868uc2 = yc0Var.f19579c;
        String str11 = c2868uc2.f16882a;
        if (str11 == null) {
            C0522cg.m1954n("Null gmpAppId");
            return;
        }
        c2471lj.f9962b = str11;
        fq1 fq1Var2 = yc0Var.f19578b;
        String str12 = fq1Var2.m3839c().f7287a;
        if (str12 == null) {
            C0522cg.m1954n("Null installationUuid");
            return;
        }
        c2471lj.f9964d = str12;
        c2471lj.f9965e = fq1Var2.m3839c().f7288b;
        c2471lj.f9966f = fq1Var2.m3839c().f7289c;
        String str13 = c2868uc2.f16887f;
        if (str13 == null) {
            C0522cg.m1954n("Null buildVersion");
            return;
        }
        c2471lj.f9968h = str13;
        String str14 = c2868uc2.f16888g;
        if (str14 == null) {
            C0522cg.m1954n("Null displayVersion");
            return;
        }
        c2471lj.f9969i = str14;
        c2471lj.f9963c = i;
        c2471lj.f9973m = (byte) (c2471lj.f9973m | 1);
        C2962wj c2962wj = new C2962wj();
        c2962wj.f18379f = false;
        byte b = (byte) (c2962wj.f18386m | 2);
        c2962wj.f18377d = jCurrentTimeMillis;
        c2962wj.f18386m = (byte) (b | 1);
        if (str == null) {
            C0522cg.m1954n("Null identifier");
            return;
        }
        c2962wj.f18375b = str;
        String str15 = yc0.f19576g;
        if (str15 == null) {
            C0522cg.m1954n("Null generator");
            return;
        }
        c2962wj.f18374a = str15;
        String str16 = fq1Var2.f5327c;
        if (str16 == null) {
            C0522cg.m1954n("Null identifier");
            return;
        }
        String str17 = fq1Var2.m3839c().f7287a;
        bm0 bm0Var = c2868uc2.f16889h;
        if (((cm0) bm0Var.f1637c) == null) {
            bm0Var.f1637c = new cm0(bm0Var);
        }
        cm0 cm0Var = (cm0) bm0Var.f1637c;
        String str18 = cm0Var.f2356a;
        if (cm0Var == null) {
            bm0Var.f1637c = new cm0(bm0Var);
        }
        c2962wj.f18380g = new C3049yj(str16, str13, str14, str17, str18, ((cm0) bm0Var.f1637c).f2357b);
        C2964wk c2964wk = new C2964wk();
        c2964wk.f18412a = 3;
        c2964wk.f18416e = (byte) (c2964wk.f18416e | 1);
        if (str5 == null) {
            C0522cg.m1954n("Null version");
            return;
        }
        c2964wk.f18413b = str5;
        if (str2 == null) {
            C0522cg.m1954n("Null buildVersion");
            return;
        }
        c2964wk.f18414c = str2;
        c2964wk.f18415d = u30.m10251I();
        c2964wk.f18416e = (byte) (c2964wk.f18416e | 2);
        c2962wj.f18382i = c2964wk.m11047a();
        StatFs statFs2 = new StatFs(Environment.getDataDirectory().getPath());
        int iIntValue = 7;
        if (!TextUtils.isEmpty(str7) && (num = (Integer) yc0.f19575f.get(str7.toLowerCase(locale))) != null) {
            iIntValue = num.intValue();
        }
        int iAvailableProcessors2 = Runtime.getRuntime().availableProcessors();
        long jM10282i2 = u30.m10282i(yc0Var.f19577a);
        long blockCount2 = ((long) statFs2.getBlockCount()) * ((long) statFs2.getBlockSize());
        boolean zM10250H2 = u30.m10250H();
        int iM10312z2 = u30.m10312z();
        C0037ak c0037ak = new C0037ak();
        c0037ak.f398a = iIntValue;
        byte b2 = (byte) (c0037ak.f407j | 1);
        c0037ak.f407j = b2;
        if (str8 == 0) {
            C0522cg.m1954n("Null model");
            return;
        }
        c0037ak.f399b = str8;
        c0037ak.f400c = iAvailableProcessors2;
        c0037ak.f401d = jM10282i2;
        c0037ak.f402e = blockCount2;
        c0037ak.f403f = zM10250H2;
        c0037ak.f404g = iM10312z2;
        c0037ak.f407j = (byte) (((byte) (((byte) (((byte) (((byte) (b2 | 2)) | 4)) | 8)) | 16)) | 32);
        String str19 = str3;
        if (str19 == null) {
            C0522cg.m1954n("Null manufacturer");
            return;
        }
        c0037ak.f405h = str19;
        String str20 = str4;
        if (str20 == null) {
            C0522cg.m1954n("Null modelClass");
            return;
        }
        c0037ak.f406i = str20;
        c2962wj.f18383j = c0037ak.m393a();
        c2962wj.f18385l = 3;
        c2962wj.f18386m = (byte) (c2962wj.f18386m | 4);
        c2471lj.f9970j = c2962wj.m11026a();
        C2525mj c2525mjM7247a = c2471lj.m7247a();
        kz0 kz0Var = ez3Var.f4700b.f208b;
        wc0 wc0Var = c2525mjM7247a.f10643k;
        if (wc0Var == null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Could not get session for report", null);
                return;
            }
            return;
        }
        String str21 = ((C3005xj) wc0Var).f19010b;
        try {
            ad0.f204g.getClass();
            ad0.m328g(kz0Var.m7010d(str21, "report"), zc0.f20426a.m6875u(c2525mjM7247a));
            File fileM7010d = kz0Var.m7010d(str21, "start-time");
            long j = ((C3005xj) wc0Var).f19012d;
            OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(fileM7010d), ad0.f202e);
            try {
                outputStreamWriter.write("");
                fileM7010d.setLastModified(j * 1000);
                outputStreamWriter.close();
            } catch (Throwable th) {
                try {
                    outputStreamWriter.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        } catch (IOException e) {
            String strM7632h2 = n32.m7632h("Could not persist report for session ", str21);
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", strM7632h2, e);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m7440e(final String str) {
        ExecutorService executorService = (ExecutorService) this.f10443e.f5783b.f3595b;
        ProfilingManager profilingManager = (ProfilingManager) this.f10439a.getSystemService(ProfilingManager.class);
        Object[] objArr = {new ProfilingTrigger.Builder(7).build(), new ProfilingTrigger.Builder(8).build()};
        ArrayList arrayList = new ArrayList(2);
        for (int i = 0; i < 2; i++) {
            Object obj = objArr[i];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        profilingManager.addProfilingTriggers(Collections.unmodifiableList(arrayList));
        profilingManager.registerForAllProfilingResults(executorService, new Consumer() { // from class: hb0
            @Override // java.util.function.Consumer
            public final void accept(Object obj2) {
                mb0.m7436a(this.f6476a, str, (ProfilingResult) obj2);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public final boolean m7441f(C2527ml c2527ml) throws Throwable {
        gd0.m4141a();
        cd0 cd0Var = this.f10452n;
        if (cd0Var != null && cd0Var.f2182e.get()) {
            Log.w("FirebaseCrashlytics", "Skipping session finalization because a crash has already occurred.", null);
            return false;
        }
        if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "Finalizing previously open sessions.", null);
        }
        try {
            m7438c(true, c2527ml, true);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "Closed all previously open sessions.", null);
            }
            return true;
        } catch (Exception e) {
            Log.e("FirebaseCrashlytics", "Unable to finalize previously open sessions.", e);
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public final String m7442g() {
        NavigableSet navigableSetM331d = this.f10451m.f4700b.m331d();
        if (navigableSetM331d.isEmpty()) {
            return null;
        }
        return (String) navigableSetM331d.first();
    }

    /* JADX INFO: renamed from: h */
    public final String m7443h() throws IOException {
        InputStream resourceAsStream;
        Context context = this.f10439a;
        int iM10244A = u30.m10244A(context, "com.google.firebase.crashlytics.version_control_info", "string");
        String string = iM10244A == 0 ? null : context.getResources().getString(iM10244A);
        if (string != null) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from string resource", null);
            }
            return Base64.encodeToString(string.getBytes(f10438u), 0);
        }
        ClassLoader classLoader = mb0.class.getClassLoader();
        if (classLoader == null) {
            Log.w("FirebaseCrashlytics", "Couldn't get Class Loader", null);
            resourceAsStream = null;
        } else {
            resourceAsStream = classLoader.getResourceAsStream("META-INF/version-control-info.textproto");
        }
        if (resourceAsStream == null) {
            if (resourceAsStream != null) {
                resourceAsStream.close();
            }
            Log.i("FirebaseCrashlytics", "No version control information found", null);
            return null;
        }
        try {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Read version control info from file", null);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i = resourceAsStream.read(bArr);
                    if (i == -1) {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        byteArrayOutputStream.close();
                        String strEncodeToString = Base64.encodeToString(byteArray, 0);
                        resourceAsStream.close();
                        return strEncodeToString;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                    try {
                        resourceAsStream.close();
                    } catch (Throwable th) {
                        th.addSuppressed(th);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
                throw th2;
            }
        } catch (Throwable th4) {
            resourceAsStream.close();
            throw th4;
        }
    }

    /* JADX INFO: renamed from: i */
    public final synchronized void m7444i(C2527ml c2527ml, Thread thread, Throwable th, boolean z) {
        mb0 mb0Var;
        Throwable th2;
        try {
            try {
                String str = "Handling uncaught exception \"" + th + "\" from thread " + thread.getName();
                try {
                    if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                        try {
                            Log.d("FirebaseCrashlytics", str, null);
                        } catch (Throwable th3) {
                            th2 = th3;
                            mb0Var = this;
                            throw th2;
                        }
                    }
                    if (!z) {
                        AbstractC2606oe.m8062Q();
                    }
                    mb0Var = this;
                    Task taskM3048e = this.f10443e.f5782a.m3048e(new kb0(mb0Var, System.currentTimeMillis(), th, thread, c2527ml, z));
                    try {
                        if (!z) {
                            try {
                                hq4.m4536a(taskM3048e);
                            } catch (TimeoutException unused) {
                                Log.e("FirebaseCrashlytics", "Cannot send reports. Timed out while fetching settings.", null);
                            } catch (Exception e) {
                                Log.e("FirebaseCrashlytics", "Error handling uncaught exception", e);
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        th2 = th;
                        throw th2;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    mb0Var = this;
                }
            } catch (Throwable th6) {
                th = th6;
                th2 = th;
                throw th2;
            }
        } catch (Throwable th7) {
            th = th7;
            mb0Var = this;
            th2 = th;
            throw th2;
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m7445j() {
        try {
            String strM7443h = m7443h();
            if (strM7443h != null) {
                m7446k("com.crashlytics.version-control-info", strM7443h);
                Log.i("FirebaseCrashlytics", "Saved version control info", null);
            }
        } catch (IOException e) {
            Log.w("FirebaseCrashlytics", "Unable to save version control info", e);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m7446k(String str, String str2) {
        try {
            ((u11) this.f10442d.f10655e).m10236h(str, str2);
        } catch (IllegalArgumentException e) {
            Context context = this.f10439a;
            if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                throw e;
            }
            Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m7447l(Task task) {
        Task task2;
        Task taskM11710y;
        TaskCompletionSource taskCompletionSource = this.f10454p;
        kz0 kz0Var = this.f10451m.f4700b.f208b;
        if (kz0.m7008h(((File) kz0Var.f9548e).listFiles()).isEmpty() && kz0.m7008h(((File) kz0Var.f9549f).listFiles()).isEmpty() && kz0.m7008h(((File) kz0Var.f9550v).listFiles()).isEmpty()) {
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", "No crash reports are available to be sent.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            return;
        }
        sn5 sn5Var = sn5.f15607d;
        sn5Var.m9890q("Crash reports are available to be sent.");
        C1466g5 c1466g5 = this.f10440b;
        if (c1466g5.m4045a()) {
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", "Automatic data collection is enabled. Allowing upload.", null);
            }
            taskCompletionSource.trySetResult(Boolean.FALSE);
            taskM11710y = Tasks.forResult(Boolean.TRUE);
        } else {
            sn5Var.m9889j("Automatic data collection is disabled.");
            sn5Var.m9890q("Notifying that unsent reports are available.");
            taskCompletionSource.trySetResult(Boolean.TRUE);
            synchronized (c1466g5.f5616f) {
                task2 = ((TaskCompletionSource) c1466g5.f5617g).getTask();
            }
            Task taskOnSuccessTask = task2.onSuccessTask(new jc4(12));
            sn5Var.m9889j("Waiting for send/deleteUnsentReports to be called.");
            taskM11710y = ym4.m11710y(taskOnSuccessTask, this.f10455q.getTask());
        }
        taskM11710y.onSuccessTask(this.f10443e.f5782a, new bm0(6, this, task));
    }
}
