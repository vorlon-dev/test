package p000;

import android.app.ApplicationExitInfo;
import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicMarkableReference;
import java.util.function.Predicate;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ez3 {

    /* JADX INFO: renamed from: a */
    public final yc0 f4699a;

    /* JADX INFO: renamed from: b */
    public final ad0 f4700b;

    /* JADX INFO: renamed from: c */
    public final ug0 f4701c;

    /* JADX INFO: renamed from: d */
    public final kx4 f4702d;

    /* JADX INFO: renamed from: e */
    public final mj4 f4703e;

    /* JADX INFO: renamed from: f */
    public final fq1 f4704f;

    /* JADX INFO: renamed from: g */
    public final gd0 f4705g;

    public ez3(yc0 yc0Var, ad0 ad0Var, ug0 ug0Var, kx4 kx4Var, mj4 mj4Var, fq1 fq1Var, gd0 gd0Var) {
        this.f4699a = yc0Var;
        this.f4700b = ad0Var;
        this.f4701c = ug0Var;
        this.f4702d = kx4Var;
        this.f4703e = mj4Var;
        this.f4704f = fq1Var;
        this.f4705g = gd0Var;
    }

    /* JADX INFO: renamed from: a */
    public static C1318dk m3486a(C1318dk c1318dk, kx4 kx4Var, mj4 mj4Var, Map map) {
        Map mapUnmodifiableMap;
        Map mapUnmodifiableMap2;
        Map mapUnmodifiableMap3;
        C0526ck c0526ckM3126a = c1318dk.m3126a();
        String strMo6388i = ((ry0) kx4Var.f9528b).mo6388i();
        if (strMo6388i != null) {
            c0526ckM3126a.f2316e = new C2749rk(strMo6388i);
        } else if (Log.isLoggable("FirebaseCrashlytics", 2)) {
            Log.v("FirebaseCrashlytics", "No log data to include with this event.", null);
        }
        boolean zIsEmpty = map.isEmpty();
        u11 u11Var = (u11) mj4Var.f10654d;
        if (zIsEmpty) {
            f52 f52Var = (f52) ((AtomicMarkableReference) u11Var.f16667c).getReference();
            synchronized (f52Var) {
                mapUnmodifiableMap2 = Collections.unmodifiableMap(new HashMap(f52Var.f4832a));
            }
        } else {
            f52 f52Var2 = (f52) ((AtomicMarkableReference) u11Var.f16667c).getReference();
            synchronized (f52Var2) {
                mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(f52Var2.f4832a));
            }
            HashMap map2 = new HashMap(mapUnmodifiableMap);
            int i = 0;
            for (Map.Entry entry : map.entrySet()) {
                String strM3545a = f52.m3545a(1024, (String) entry.getKey());
                if (map2.size() < 64 || map2.containsKey(strM3545a)) {
                    map2.put(strM3545a, f52.m3545a(1024, (String) entry.getValue()));
                } else {
                    i++;
                }
            }
            if (i > 0) {
                Log.w("FirebaseCrashlytics", "Ignored " + i + " keys when adding event specific keys. Maximum allowable: 1024", null);
            }
            mapUnmodifiableMap2 = Collections.unmodifiableMap(map2);
        }
        List listM3490f = m3490f(mapUnmodifiableMap2);
        f52 f52Var3 = (f52) ((AtomicMarkableReference) ((u11) mj4Var.f10655e).f16667c).getReference();
        synchronized (f52Var3) {
            mapUnmodifiableMap3 = Collections.unmodifiableMap(new HashMap(f52Var3.f4832a));
        }
        List listM3490f2 = m3490f(mapUnmodifiableMap3);
        if (!listM3490f.isEmpty() || !listM3490f2.isEmpty()) {
            C1391ek c1391ekMo3659a = c1318dk.f3747c.mo3659a();
            c1391ekMo3659a.f4443b = listM3490f;
            c1391ekMo3659a.f4444c = listM3490f2;
            c0526ckM3126a.f2314c = c1391ekMo3659a.m3419a();
        }
        return c0526ckM3126a.m1985a();
    }

    /* JADX INFO: renamed from: b */
    public static tc0 m3487b(C1318dk c1318dk, mj4 mj4Var) {
        List listUnmodifiableList;
        C2990x7 c2990x7 = (C2990x7) mj4Var.f10656f;
        synchronized (c2990x7) {
            listUnmodifiableList = Collections.unmodifiableList(new ArrayList((ArrayList) c2990x7.f18755c));
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < listUnmodifiableList.size(); i++) {
            yq3 yq3Var = (yq3) listUnmodifiableList.get(i);
            yq3Var.getClass();
            C2796sk c2796sk = new C2796sk();
            C2923vl c2923vl = (C2923vl) yq3Var;
            String str = c2923vl.f17743e;
            if (str == null) {
                C0522cg.m1954n("Null variantId");
                return null;
            }
            String str2 = c2923vl.f17740b;
            if (str2 == null) {
                C0522cg.m1954n("Null rolloutId");
                return null;
            }
            c2796sk.f15493a = new C2876uk(str2, str);
            String str3 = c2923vl.f17741c;
            if (str3 == null) {
                C0522cg.m1954n("Null parameterKey");
                return null;
            }
            c2796sk.f15494b = str3;
            c2796sk.f15495c = c2923vl.f17742d;
            c2796sk.f15496d = c2923vl.f17744f;
            c2796sk.f15497e = (byte) (c2796sk.f15497e | 1);
            arrayList.add(c2796sk.m9852a());
        }
        if (arrayList.isEmpty()) {
            return c1318dk;
        }
        C0526ck c0526ckM3126a = c1318dk.m3126a();
        c0526ckM3126a.f2317f = new C2922vk(arrayList);
        return c0526ckM3126a.m1985a();
    }

    /* JADX INFO: renamed from: c */
    public static String m3488c(InputStream inputStream) throws IOException {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = bufferedInputStream.read(bArr);
                    if (i == -1) {
                        String string = byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
                        byteArrayOutputStream.close();
                        bufferedInputStream.close();
                        return string;
                    }
                    byteArrayOutputStream.write(bArr, 0, i);
                    try {
                        bufferedInputStream.close();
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
            bufferedInputStream.close();
            throw th4;
        }
    }

    /* JADX INFO: renamed from: d */
    public static ez3 m3489d(Context context, fq1 fq1Var, kz0 kz0Var, C2868uc c2868uc, kx4 kx4Var, mj4 mj4Var, kx4 kx4Var2, C2527ml c2527ml, wx4 wx4Var, gb0 gb0Var, gd0 gd0Var) {
        yc0 yc0Var = new yc0(context, fq1Var, c2868uc, kx4Var2, c2527ml);
        ad0 ad0Var = new ad0(kz0Var, c2527ml, gb0Var);
        zc0 zc0Var = ug0.f16999b;
        bl4.m1522b(context);
        return new ez3(yc0Var, ad0Var, new ug0(new ao3(bl4.m1521a().m1523c(new C2383ju(ug0.f17000c, ug0.f17001d)).m12010a("FIREBASE_CRASHLYTICS_REPORT", new wr0("json"), ug0.f17002e), c2527ml.m7523b(), wx4Var)), kx4Var, mj4Var, fq1Var, gd0Var);
    }

    /* JADX INFO: renamed from: f */
    public static List m3490f(Map map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (str == null) {
                C0522cg.m1954n("Null key");
                return null;
            }
            String str2 = (String) entry.getValue();
            if (str2 == null) {
                C0522cg.m1954n("Null value");
                return null;
            }
            arrayList.add(new C2748rj(str, str2));
        }
        Collections.sort(arrayList, new C2955we(16));
        return Collections.unmodifiableList(arrayList);
    }

    /* JADX INFO: renamed from: e */
    public final ApplicationExitInfo m3491e(String str, List list, Predicate predicate) {
        long jLastModified = this.f4700b.f208b.m7010d(str, "start-time").lastModified();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ApplicationExitInfo applicationExitInfoM4310a = gu0.m4310a(it.next());
            if (applicationExitInfoM4310a.getTimestamp() >= jLastModified && predicate.test(applicationExitInfoM4310a)) {
                return applicationExitInfoM4310a;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m3492g(Throwable th, Thread thread, String str, nt0 nt0Var, boolean z) {
        boolean zEquals = str.equals("crash");
        long j = nt0Var.f11353b;
        yc0 yc0Var = this.f4699a;
        Context context = yc0Var.f19577a;
        int i = context.getResources().getConfiguration().orientation;
        kx4 kx4Var = yc0Var.f19580d;
        Stack stack = new Stack();
        for (Throwable cause = th; cause != null; cause = cause.getCause()) {
            stack.push(cause);
        }
        by3 by3Var = null;
        while (!stack.isEmpty()) {
            Throwable th2 = (Throwable) stack.pop();
            by3Var = new by3(th2.getLocalizedMessage(), th2.getClass().getName(), kx4Var.mo6390k(th2.getStackTrace()), by3Var);
        }
        C0526ck c0526ck = new C0526ck();
        c0526ck.f2313b = str;
        c0526ck.f2312a = j;
        c0526ck.f2318g = (byte) (c0526ck.f2318g | 1);
        mc0 mc0VarM3086c = dg3.f3671a.m3086c(context);
        int i2 = ((C2612ok) mc0VarM3086c).f11882c;
        Boolean boolValueOf = i2 > 0 ? Boolean.valueOf(i2 != 100) : null;
        ArrayList arrayListM3085b = dg3.m3085b(context);
        ArrayList arrayList = new ArrayList();
        StackTraceElement[] stackTraceElementArr = (StackTraceElement[]) by3Var.f1865c;
        String name = thread.getName();
        if (name == null) {
            C0522cg.m1954n("Null name");
            return;
        }
        List listM11583d = yc0.m11583d(stackTraceElementArr, 4);
        if (listM11583d == null) {
            C0522cg.m1954n("Null frames");
            return;
        }
        arrayList.add(new C2418kk(name, 4, listM11583d));
        if (z) {
            for (Iterator<Map.Entry<Thread, StackTraceElement[]>> it = Thread.getAllStackTraces().entrySet().iterator(); it.hasNext(); it = it) {
                Map.Entry<Thread, StackTraceElement[]> next = it.next();
                Thread key = next.getKey();
                if (!key.equals(thread)) {
                    StackTraceElement[] stackTraceElementArrMo6390k = kx4Var.mo6390k(next.getValue());
                    String name2 = key.getName();
                    if (name2 == null) {
                        C0522cg.m1954n("Null name");
                        return;
                    }
                    List listM11583d2 = yc0.m11583d(stackTraceElementArrMo6390k, 0);
                    if (listM11583d2 == null) {
                        C0522cg.m1954n("Null frames");
                        return;
                    }
                    arrayList.add(new C2418kk(name2, 0, listM11583d2));
                }
            }
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        C1573ik c1573ikM11582c = yc0.m11582c(by3Var, 0);
        C2369jk c2369jkM11584e = yc0.m11584e();
        List listM11585a = yc0Var.m11585a();
        if (listM11585a == null) {
            C0522cg.m1954n("Null binaries");
            return;
        }
        c0526ck.f2314c = new C1444fk(new C1484gk(listUnmodifiableList, c1573ikM11582c, null, null, c2369jkM11584e, listM11585a), null, null, boolValueOf, mc0VarM3086c, arrayListM3085b, i);
        c0526ck.f2315d = yc0Var.m11586b(i);
        C1318dk c1318dkM1985a = c0526ck.m1985a();
        Map map = nt0Var.f11354c;
        kx4 kx4Var2 = this.f4702d;
        mj4 mj4Var = this.f4703e;
        tc0 tc0VarM3487b = m3487b(m3486a(c1318dkM1985a, kx4Var2, mj4Var, map), mj4Var);
        if (z) {
            this.f4700b.m332e(tc0VarM3487b, nt0Var.f11352a, zEquals);
        } else {
            this.f4705g.f5783b.m3047d(new bz3(this, tc0VarM3487b, nt0Var, zEquals));
        }
    }

    /* JADX INFO: renamed from: h */
    public final Task m3493h(String str, Executor executor) {
        TaskCompletionSource taskCompletionSource;
        ArrayList<File> arrayListM330c = this.f4700b.m330c();
        ArrayList<C2566nj> arrayList = new ArrayList();
        for (File file : arrayListM330c) {
            try {
                zc0 zc0Var = ad0.f204g;
                String strM327f = ad0.m327f(file);
                zc0Var.getClass();
                arrayList.add(new C2566nj(zc0.m11948j(strM327f), file.getName(), file));
            } catch (IOException e) {
                Log.w("FirebaseCrashlytics", "Could not load report file " + file + "; deleting", e);
                file.delete();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (C2566nj c2566nj : arrayList) {
            if (str == null || str.equals(c2566nj.f11182b)) {
                ug0 ug0Var = this.f4701c;
                C2525mj c2525mj = c2566nj.f11181a;
                if (c2525mj.f10638f == null || c2525mj.f10639g == null) {
                    i11 i11VarM3838b = this.f4704f.m3838b(true);
                    C2525mj c2525mj2 = c2566nj.f11181a;
                    String str2 = i11VarM3838b.f6906a;
                    C2471lj c2471ljM7510a = c2525mj2.m7510a();
                    c2471ljM7510a.f9965e = str2;
                    C2525mj c2525mjM7247a = c2471ljM7510a.m7247a();
                    String str3 = i11VarM3838b.f6907b;
                    C2471lj c2471ljM7510a2 = c2525mjM7247a.m7510a();
                    c2471ljM7510a2.f9966f = str3;
                    c2566nj = new C2566nj(c2471ljM7510a2.m7247a(), c2566nj.f11182b, c2566nj.f11183c);
                }
                boolean z = str != null;
                ao3 ao3Var = ug0Var.f17003a;
                synchronized (ao3Var.f1031f) {
                    try {
                        taskCompletionSource = new TaskCompletionSource();
                        if (z) {
                            ((AtomicInteger) ao3Var.f1034i.f18595b).getAndIncrement();
                            if (ao3Var.f1031f.size() < ao3Var.f1030e) {
                                sn5 sn5Var = sn5.f15607d;
                                sn5Var.m9889j("Enqueueing report: " + c2566nj.f11182b);
                                sn5Var.m9889j("Queue size: " + ao3Var.f1031f.size());
                                ao3Var.f1032g.execute(new uk0(ao3Var, c2566nj, taskCompletionSource, 7));
                                sn5Var.m9889j("Closing task for report: " + c2566nj.f11182b);
                                taskCompletionSource.trySetResult(c2566nj);
                            } else {
                                ao3Var.m1195a();
                                String str4 = "Dropping report due to queue being full: " + c2566nj.f11182b;
                                if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                                    Log.d("FirebaseCrashlytics", str4, null);
                                }
                                ((AtomicInteger) ao3Var.f1034i.f18596c).getAndIncrement();
                                taskCompletionSource.trySetResult(c2566nj);
                            }
                        } else {
                            ao3Var.m1196b(c2566nj, taskCompletionSource);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                arrayList2.add(taskCompletionSource.getTask().continueWith(executor, new a73(this)));
            }
        }
        return Tasks.whenAll(arrayList2);
    }
}
