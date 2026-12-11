package p000;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.KeyguardManager;
import android.app.NotificationManager;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ClipDescription;
import android.content.ComponentName;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.os.Process;
import android.os.Trace;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import androidx.core.graphics.drawable.IconCompat;
import androidx.work.OverwritingInputMerger;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.zen.music.zenmusic.C1261R;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.net.MalformedURLException;
import java.net.URL;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.Adler32;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocket;
import p008j$.net.URLEncoder;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class lx4 implements InterfaceC2404k8, InterfaceC2356j8, l00, ew0, gx1, fu2, fw0 {

    /* JADX INFO: renamed from: e */
    public static volatile lx4 f10249e;

    /* JADX INFO: renamed from: f */
    public static final Object f10250f = new Object();

    /* JADX INFO: renamed from: v */
    public static final fb0 f10251v = new fb0(0);

    /* JADX INFO: renamed from: w */
    public static final C2955we f10252w = new C2955we(3);

    /* JADX INFO: renamed from: x */
    public static final byte[] f10253x = new byte[0];

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f10254a;

    /* JADX INFO: renamed from: b */
    public Object f10255b;

    /* JADX INFO: renamed from: c */
    public Object f10256c;

    /* JADX INFO: renamed from: d */
    public Object f10257d;

    public lx4(Class cls) {
        this.f10254a = 21;
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.f10255b = uuidRandomUUID;
        String string = ((UUID) this.f10255b).toString();
        string.getClass();
        this.f10256c = new tx4(string, 0, cls.getName(), null, null, null, 0L, 0L, 0L, null, 0, 0, 0L, 0L, 0L, 0L, false, 0, 0, 1048570, 0);
        String[] strArr = {cls.getName()};
        LinkedHashSet linkedHashSet = new LinkedHashSet(jh2.m6505K(1));
        linkedHashSet.add(strArr[0]);
        this.f10257d = linkedHashSet;
        ((tx4) this.f10256c).f16562d = OverwritingInputMerger.class.getName();
    }

    /* JADX INFO: renamed from: B */
    public static Method m7319B(Class cls, String str, Class[] clsArr) {
        if (cls != null) {
            try {
                if ((cls.getModifiers() & 1) == 0) {
                    return m7319B(cls.getSuperclass(), str, clsArr);
                }
                Method method = cls.getMethod(str, clsArr);
                try {
                    if ((method.getModifiers() & 1) != 0) {
                        return method;
                    }
                } catch (NoSuchMethodException unused) {
                    return method;
                }
            } catch (NoSuchMethodException unused2) {
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: K */
    public static void m7320K(kz0 kz0Var, String str, String str2) {
        if (str == null || str2 == null) {
            return;
        }
        try {
            kz0Var.m7010d(str, "aqs.".concat(str2)).createNewFile();
        } catch (IOException e) {
            Log.w("FirebaseCrashlytics", "Failed to persist App Quality Sessions session id.", e);
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m7321t(String str, HashMap map) {
        StringBuilder sb = new StringBuilder();
        Iterator it = map.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb.append((String) entry.getKey());
        sb.append("=");
        sb.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), "UTF-8") : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb.append("&");
            sb.append((String) entry2.getKey());
            sb.append("=");
            sb.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), "UTF-8") : "");
        }
        String string = sb.toString();
        if (string.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return ba0.m1375n(str, "?", string);
        }
        if (!str.endsWith("&")) {
            string = "&".concat(string);
        }
        return str.concat(string);
    }

    /* JADX INFO: renamed from: u */
    public static boolean m7322u(Editable editable, KeyEvent keyEvent, boolean z) {
        vm4[] vm4VarArr;
        if (KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            int selectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (vm4VarArr = (vm4[]) editable.getSpans(selectionStart, selectionEnd, vm4.class)) != null && vm4VarArr.length > 0) {
                for (vm4 vm4Var : vm4VarArr) {
                    int spanStart = editable.getSpanStart(vm4Var);
                    int spanEnd = editable.getSpanEnd(vm4Var);
                    if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                        editable.delete(spanStart, spanEnd);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    public static lx4 m7323z(Context context) {
        if (f10249e == null) {
            synchronized (f10250f) {
                try {
                    if (f10249e == null) {
                        f10249e = new lx4(context);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f10249e;
    }

    /* JADX INFO: renamed from: A */
    public Method m7324A(Class cls) {
        Class cls2;
        Method methodM7319B = m7319B(cls, (String) this.f10256c, (Class[]) this.f10257d);
        if (methodM7319B == null || (cls2 = (Class) this.f10255b) == null || cls2.isAssignableFrom(methodM7319B.getReturnType())) {
            return methodM7319B;
        }
        return null;
    }

    /* JADX INFO: renamed from: C */
    public boolean m7325C() {
        tq1 tq1Var;
        IconCompat iconCompat;
        if (((kd1) this.f10257d).m6738o("gcm.n.noui")) {
            return true;
        }
        FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.f10256c;
        if (!((KeyguardManager) firebaseMessagingService.getSystemService("keyguard")).inKeyguardRestrictedInputMode()) {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) firebaseMessagingService.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses != null) {
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                    if (runningAppProcessInfo.pid == iMyPid) {
                        if (runningAppProcessInfo.importance != 100) {
                            break;
                        }
                        return false;
                    }
                }
            }
        }
        String strM6742s = ((kd1) this.f10257d).m6742s("gcm.n.image");
        if (TextUtils.isEmpty(strM6742s)) {
            tq1Var = null;
        } else {
            try {
                tq1Var = new tq1(new URL(strM6742s));
            } catch (MalformedURLException unused) {
                Log.w("FirebaseMessaging", "Not downloading image, bad URL: " + strM6742s);
                tq1Var = null;
            }
        }
        if (tq1Var != null) {
            ExecutorService executorService = (ExecutorService) this.f10255b;
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            tq1Var.f16333b = executorService.submit(new tu0(14, tq1Var, taskCompletionSource));
            tq1Var.f16334c = taskCompletionSource.getTask();
        }
        wx4 wx4VarM9731a = s30.m9731a((FirebaseMessagingService) this.f10256c, (kd1) this.f10257d);
        bv2 bv2Var = (bv2) wx4VarM9731a.f18595b;
        if (tq1Var != null) {
            try {
                Task task = tq1Var.f16334c;
                lh0.m7228k(task);
                Bitmap bitmap = (Bitmap) Tasks.await(task, 5L, TimeUnit.SECONDS);
                bv2Var.m1656e(bitmap);
                zu2 zu2Var = new zu2();
                if (bitmap == null) {
                    iconCompat = null;
                } else {
                    iconCompat = new IconCompat(1);
                    iconCompat.f631b = bitmap;
                }
                zu2Var.f20752a = iconCompat;
                zu2Var.f20753b = null;
                zu2Var.f20754c = true;
                bv2Var.m1658g(zu2Var);
            } catch (InterruptedException unused2) {
                Log.w("FirebaseMessaging", "Interrupted while downloading image, showing notification without it");
                tq1Var.close();
                Thread.currentThread().interrupt();
            } catch (ExecutionException e) {
                Log.w("FirebaseMessaging", "Failed to download image: " + e.getCause());
            } catch (TimeoutException unused3) {
                Log.w("FirebaseMessaging", "Failed to download image in time, showing notification without it");
                tq1Var.close();
            }
        }
        if (Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Showing notification");
        }
        ((NotificationManager) ((FirebaseMessagingService) this.f10256c).getSystemService("notification")).notify((String) wx4VarM9731a.f18596c, 0, ((bv2) wx4VarM9731a.f18595b).m1653a());
        return true;
    }

    /* JADX INFO: renamed from: D */
    public boolean m7326D(CharSequence charSequence, int i, int i2, um4 um4Var) {
        if ((um4Var.f17085c & 3) == 0) {
            xi0 xi0Var = (xi0) this.f10257d;
            il2 il2VarM10400b = um4Var.m10400b();
            int iM9836a = il2VarM10400b.m9836a(8);
            if (iM9836a != 0) {
                ((ByteBuffer) il2VarM10400b.f15436d).getShort(iM9836a + il2VarM10400b.f15433a);
            }
            xi0Var.getClass();
            ThreadLocal threadLocal = xi0.f18994b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            boolean zHasGlyph = xi0Var.f18995a.hasGlyph(sb.toString());
            int i3 = um4Var.f17085c & 4;
            um4Var.f17085c = zHasGlyph ? i3 | 2 : i3 | 1;
        }
        return (um4Var.f17085c & 3) == 2;
    }

    /* JADX INFO: renamed from: E */
    public void m7327E(String str, String str2) {
        ((HashMap) this.f10257d).put(str, str2);
    }

    /* JADX INFO: renamed from: F */
    public void m7328F(int i) {
        String strValueOf;
        i15 i15VarMo4795a = ((i15) this.f10256c).mo4795a('\n');
        tn0 tn0Var = (tn0) this.f10257d;
        int iMin = i * tn0Var.f16295d;
        int i2 = tn0Var.f16296e;
        String[] strArr = j74.f8247a;
        oq4.m8614x("width must be >= 0", iMin >= 0);
        oq4.m8615y(i2 >= -1);
        if (i2 != -1) {
            iMin = Math.min(iMin, i2);
        }
        String[] strArr2 = j74.f8247a;
        if (iMin < 21) {
            strValueOf = strArr2[iMin];
        } else {
            char[] cArr = new char[iMin];
            for (int i3 = 0; i3 < iMin; i3++) {
                cArr[i3] = ' ';
            }
            strValueOf = String.valueOf(cArr);
        }
        i15VarMo4795a.mo4796b(strValueOf);
    }

    /* JADX INFO: renamed from: G */
    public Object m7329G(SSLSocket sSLSocket, Object... objArr) {
        Method methodM7324A = m7324A(sSLSocket.getClass());
        if (methodM7324A == null) {
            throw new AssertionError("Method " + ((String) this.f10256c) + " not supported for object " + sSLSocket);
        }
        try {
            return methodM7324A.invoke(sSLSocket, objArr);
        } catch (IllegalAccessException e) {
            AssertionError assertionError = new AssertionError("Unexpectedly could not call: " + methodM7324A);
            assertionError.initCause(e);
            throw assertionError;
        }
    }

    /* JADX INFO: renamed from: H */
    public void m7330H(SSLSocket sSLSocket, Object... objArr) {
        try {
            Method methodM7324A = m7324A(sSLSocket.getClass());
            if (methodM7324A == null) {
                return;
            }
            try {
                methodM7324A.invoke(sSLSocket, objArr);
            } catch (IllegalAccessException unused) {
            }
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    /* JADX INFO: renamed from: I */
    public Object m7331I(SSLSocket sSLSocket, Object... objArr) {
        try {
            return m7329G(sSLSocket, objArr);
        } catch (InvocationTargetException e) {
            Throwable targetException = e.getTargetException();
            if (targetException instanceof RuntimeException) {
                throw ((RuntimeException) targetException);
            }
            AssertionError assertionError = new AssertionError("Unexpected exception");
            assertionError.initCause(targetException);
            throw assertionError;
        }
    }

    /* JADX INFO: renamed from: J */
    public void m7332J(Activity activity, lw4 lw4Var) {
        WeakHashMap weakHashMap = (WeakHashMap) this.f10257d;
        activity.getClass();
        ReentrantLock reentrantLock = (ReentrantLock) this.f10256c;
        reentrantLock.lock();
        try {
            if (lw4Var.equals((lw4) weakHashMap.get(activity))) {
                reentrantLock.unlock();
                return;
            }
            reentrantLock.unlock();
            for (r24 r24Var : ((s24) ((r55) this.f10255b).f14600b).f15146b) {
                if (r24Var.f14532a.equals(activity)) {
                    r24Var.f14534c = lw4Var;
                    r24Var.f14533b.accept(lw4Var);
                }
            }
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX INFO: renamed from: L */
    public Object m7333L(CharSequence charSequence, int i, int i2, int i3, boolean z, ar0 ar0Var) {
        int i4;
        char c;
        br0 br0Var = new br0((kl2) ((lb4) this.f10256c).f9772d);
        int iCodePointAt = Character.codePointAt(charSequence, i);
        int i5 = 0;
        boolean zMo1209h = true;
        int iCharCount = i;
        loop0: while (true) {
            i4 = iCharCount;
            while (true) {
                if (iCharCount < i2 && i5 < i3 && zMo1209h) {
                    SparseArray sparseArray = ((kl2) br0Var.f1684f).f9330a;
                    kl2 kl2Var = sparseArray == null ? null : (kl2) sparseArray.get(iCodePointAt);
                    if (br0Var.f1680b == 2) {
                        if (kl2Var != null) {
                            br0Var.f1684f = kl2Var;
                            br0Var.f1682d++;
                        } else {
                            if (iCodePointAt == 65038) {
                                br0Var.m1605a();
                            } else if (iCodePointAt != 65039) {
                                kl2 kl2Var2 = (kl2) br0Var.f1684f;
                                if (kl2Var2.f9331b != null) {
                                    if (br0Var.f1682d != 1) {
                                        br0Var.f1685g = kl2Var2;
                                        br0Var.m1605a();
                                    } else if (br0Var.m1606b()) {
                                        br0Var.f1685g = (kl2) br0Var.f1684f;
                                        br0Var.m1605a();
                                    } else {
                                        br0Var.m1605a();
                                    }
                                    c = 3;
                                } else {
                                    br0Var.m1605a();
                                }
                            }
                            c = 1;
                        }
                        c = 2;
                    } else if (kl2Var == null) {
                        br0Var.m1605a();
                        c = 1;
                    } else {
                        br0Var.f1680b = 2;
                        br0Var.f1684f = kl2Var;
                        br0Var.f1682d = 1;
                        c = 2;
                    }
                    br0Var.f1681c = iCodePointAt;
                    if (c == 1) {
                        iCharCount = Character.charCount(Character.codePointAt(charSequence, i4)) + i4;
                        if (iCharCount >= i2) {
                            break;
                        }
                        iCodePointAt = Character.codePointAt(charSequence, iCharCount);
                        break;
                    }
                    if (c == 2) {
                        int iCharCount2 = Character.charCount(iCodePointAt) + iCharCount;
                        if (iCharCount2 < i2) {
                            iCodePointAt = Character.codePointAt(charSequence, iCharCount2);
                        }
                        iCharCount = iCharCount2;
                    } else if (c == 3) {
                        if (!z && m7326D(charSequence, i4, iCharCount, ((kl2) br0Var.f1685g).f9331b)) {
                            break;
                        }
                        zMo1209h = ar0Var.mo1209h(charSequence, i4, iCharCount, ((kl2) br0Var.f1685g).f9331b);
                        i5++;
                        break;
                    }
                } else {
                    break loop0;
                }
            }
        }
        if (br0Var.f1680b == 2 && ((kl2) br0Var.f1684f).f9331b != null && ((br0Var.f1682d > 1 || br0Var.m1606b()) && i5 < i3 && zMo1209h && (z || !m7326D(charSequence, i4, iCharCount, ((kl2) br0Var.f1684f).f9331b)))) {
            ar0Var.mo1209h(charSequence, i4, iCharCount, ((kl2) br0Var.f1684f).f9331b);
        }
        return ar0Var.getResult();
    }

    /* JADX INFO: renamed from: M */
    public void m7334M(C1393em c1393em, int i, boolean z) {
        C2965wl c2965wl = (C2965wl) this.f10257d;
        Context context = (Context) this.f10255b;
        ComponentName componentName = new ComponentName(context, (Class<?>) JobInfoSchedulerService.class);
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        Adler32 adler32 = new Adler32();
        adler32.update(context.getPackageName().getBytes(Charset.forName("UTF-8")));
        String str = c1393em.f4464a;
        adler32.update(str.getBytes(Charset.forName("UTF-8")));
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        wf3 wf3Var = c1393em.f4466c;
        adler32.update(byteBufferAllocate.putInt(xf3.m11288a(wf3Var)).array());
        byte[] bArr = c1393em.f4465b;
        if (bArr != null) {
            adler32.update(bArr);
        }
        int value = (int) adler32.getValue();
        if (!z) {
            for (JobInfo jobInfo : jobScheduler.getAllPendingJobs()) {
                int i2 = jobInfo.getExtras().getInt("attemptNumber");
                if (jobInfo.getId() == value) {
                    if (i2 < i) {
                        break;
                    }
                    u30.m10304v("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", c1393em);
                    return;
                }
            }
        }
        Cursor cursorRawQuery = ((gs3) this.f10256c).m4304b().rawQuery("SELECT next_request_ms FROM transport_contexts WHERE backend_name = ? and priority = ?", new String[]{str, String.valueOf(xf3.m11288a(wf3Var))});
        try {
            Long lValueOf = cursorRawQuery.moveToNext() ? Long.valueOf(cursorRawQuery.getLong(0)) : 0L;
            cursorRawQuery.close();
            long jLongValue = lValueOf.longValue();
            JobInfo.Builder builder = new JobInfo.Builder(value, componentName);
            builder.setMinimumLatency(c2965wl.m11048a(wf3Var, jLongValue, i));
            Set set = ((C3007xl) c2965wl.f18434b.get(wf3Var)).f19045c;
            if (set.contains(ut3.f17197a)) {
                builder.setRequiredNetworkType(2);
            } else {
                builder.setRequiredNetworkType(1);
            }
            if (set.contains(ut3.f17199c)) {
                builder.setRequiresCharging(true);
            }
            if (set.contains(ut3.f17198b)) {
                builder.setRequiresDeviceIdle(true);
            }
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putInt("attemptNumber", i);
            persistableBundle.putString("backendName", str);
            persistableBundle.putInt("priority", xf3.m11288a(wf3Var));
            if (bArr != null) {
                persistableBundle.putString("extras", Base64.encodeToString(bArr, 0));
            }
            builder.setExtras(persistableBundle);
            Object[] objArr = {c1393em, Integer.valueOf(value), Long.valueOf(c2965wl.m11048a(wf3Var, jLongValue, i)), lValueOf, Integer.valueOf(i)};
            String strM10245C = u30.m10245C("JobInfoScheduler");
            if (Log.isLoggable(strM10245C, 3)) {
                Log.d(strM10245C, String.format("Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", objArr));
            }
            jobScheduler.schedule(builder.build());
        } catch (Throwable th) {
            cursorRawQuery.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: N */
    public void m7335N(String str) {
        if (str != null) {
            this.f10255b = str;
        } else {
            C0522cg.m1954n("Null backendName");
        }
    }

    /* JADX INFO: renamed from: O */
    public void m7336O(long j) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        timeUnit.getClass();
        ((tx4) this.f10256c).f16565g = timeUnit.toMillis(j);
        if (Long.MAX_VALUE - System.currentTimeMillis() > ((tx4) this.f10256c).f16565g) {
            return;
        }
        C0522cg.m1952l("The given initial delay is too large and will cause an overflow!");
    }

    @Override // p000.l00
    /* JADX INFO: renamed from: a */
    public void mo1547a(fl2 fl2Var) {
        C2854tz c2854tz = (C2854tz) this.f10257d;
        ha3.m4460c();
        try {
            ha3.m4458a();
            ha3.m4459b();
            c2854tz.f16614b.execute(new C2678pz(this, fl2Var));
            ha3.f6472a.getClass();
        } catch (Throwable th) {
            try {
                ha3.f6472a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p000.gx1
    /* JADX INFO: renamed from: b */
    public Object mo3972b() {
        return null;
    }

    @Override // p000.l00
    /* JADX INFO: renamed from: c */
    public void mo1549c(kl5 kl5Var) {
        C2854tz c2854tz = (C2854tz) this.f10257d;
        ha3.m4460c();
        try {
            ha3.m4458a();
            ha3.m4459b();
            c2854tz.f16614b.execute(new C2678pz(this, kl5Var));
            ha3.f6472a.getClass();
        } catch (Throwable th) {
            try {
                ha3.f6472a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p000.gx1
    /* JADX INFO: renamed from: d */
    public Uri mo3973d() {
        return (Uri) this.f10255b;
    }

    @Override // p000.gx1
    /* JADX INFO: renamed from: f */
    public Uri mo3975f() {
        return (Uri) this.f10257d;
    }

    @Override // p000.l00
    /* JADX INFO: renamed from: g */
    public void mo1552g() {
        C2854tz c2854tz = (C2854tz) this.f10257d;
        rl2 rl2Var = c2854tz.f16613a.f15522a;
        rl2Var.getClass();
        if (rl2Var == rl2.f14862a || rl2Var == rl2.f14863b) {
            return;
        }
        ha3.m4460c();
        try {
            ha3.m4458a();
            ha3.m4459b();
            c2854tz.f16614b.execute(new C2770rz(this));
            ha3.f6472a.getClass();
        } catch (Throwable th) {
            try {
                ha3.f6472a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p000.th3
    public Object get() {
        switch (this.f10254a) {
            case 14:
                Context context = (Context) ((kl5) this.f10255b).f9339b;
                fa0 fa0Var = (fa0) ((sh3) this.f10256c).get();
                gy3 gy3Var = (gy3) ((sh3) this.f10257d).get();
                d21 d21Var = e21.Companion;
                d21Var.getClass();
                context.getClass();
                fa0Var.getClass();
                gy3Var.getClass();
                return d21.m2857a(d21Var, gy3Var, new kl5(new C2771s(gy3Var, 8), 22), u30.m10266a(fa0Var), new c21(context, 1));
            case 26:
                return new lx4((Context) ((th3) this.f10255b).get(), (gs3) ((th3) this.f10256c).get(), (C2965wl) ((jc4) this.f10257d).get(), 17);
            default:
                return new h04((fa0) ((sh3) this.f10255b).get(), (ue4) ((sh3) this.f10256c).get(), (vf0) ((sh3) this.f10257d).get());
        }
    }

    @Override // p000.gx1
    public ClipDescription getDescription() {
        return (ClipDescription) this.f10256c;
    }

    @Override // p000.l00
    /* JADX INFO: renamed from: h */
    public void mo1553h(j64 j64Var, k00 k00Var, fl2 fl2Var) {
        ha3.m4460c();
        try {
            ha3.m4458a();
            m7343s(j64Var, fl2Var);
            ha3.f6472a.getClass();
        } catch (Throwable th) {
            try {
                ha3.f6472a.getClass();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // p000.fu2
    /* JADX INFO: renamed from: i */
    public void mo3897i(yt2 yt2Var, int i) {
        if (yt2Var.getClass() == wc4.class) {
            mo7340p((wc4) yt2Var, 0, i);
        } else if (yt2Var instanceof gq0) {
            mo7337k((gq0) yt2Var, i);
        } else {
            mo7338n((j62) yt2Var, i);
        }
    }

    @Override // p000.fu2
    /* JADX INFO: renamed from: j */
    public void mo3898j(yt2 yt2Var, int i) {
        if (yt2Var instanceof gq0) {
            mo7339o((gq0) yt2Var, i);
        }
    }

    /* JADX INFO: renamed from: k */
    public void mo7337k(gq0 gq0Var, int i) {
        gq0Var.mo1589v((i15) this.f10256c, (tn0) this.f10257d);
    }

    @Override // p000.InterfaceC2356j8
    /* JADX INFO: renamed from: m */
    public void mo4444m(Bundle bundle) {
        synchronized (this.f10256c) {
            try {
                sn5 sn5Var = sn5.f15607d;
                sn5Var.m9890q("Logging event _ae to Firebase Analytics with params " + bundle);
                this.f10257d = new CountDownLatch(1);
                ((r55) this.f10255b).mo4444m(bundle);
                sn5Var.m9890q("Awaiting app exception callback from Analytics...");
                try {
                    if (((CountDownLatch) this.f10257d).await(500L, TimeUnit.MILLISECONDS)) {
                        sn5Var.m9890q("App exception callback received from Analytics listener.");
                    } else {
                        sn5Var.m9891r("Timeout exceeded while awaiting app exception callback from Analytics listener.", null);
                    }
                } catch (InterruptedException unused) {
                    Log.e("FirebaseCrashlytics", "Interrupted while awaiting app exception callback from Analytics listener.", null);
                }
                this.f10257d = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void mo7338n(j62 j62Var, int i) {
        j62Var.mo1589v((i15) this.f10256c, (tn0) this.f10257d);
    }

    /* JADX INFO: renamed from: o */
    public void mo7339o(gq0 gq0Var, int i) {
        gq0Var.mo4252O((i15) this.f10256c, (tn0) this.f10257d);
    }

    @Override // p000.InterfaceC2404k8
    public void onEvent(String str, Bundle bundle) {
        CountDownLatch countDownLatch = (CountDownLatch) this.f10257d;
        if (countDownLatch != null && Constants.FIREBASE_APPLICATION_EXCEPTION.equals(str)) {
            countDownLatch.countDown();
        }
    }

    /* JADX INFO: renamed from: p */
    public void mo7340p(wc4 wc4Var, int i, int i2) {
        ds0.m3184c((i15) this.f10256c, wc4Var.m6322D(), (tn0) this.f10257d, i | 1);
    }

    /* JADX INFO: renamed from: q */
    public C1393em m7341q() {
        String strConcat = ((String) this.f10255b) == null ? " backendName" : "";
        if (((wf3) this.f10257d) == null) {
            strConcat = strConcat.concat(" priority");
        }
        if (strConcat.isEmpty()) {
            return new C1393em((String) this.f10255b, (byte[]) this.f10256c, (wf3) this.f10257d);
        }
        C0522cg.m1953m("Missing required properties:".concat(strConcat));
        return null;
    }

    /* JADX INFO: renamed from: r */
    public r53 m7342r() {
        r53 r53Var = new r53((UUID) this.f10255b, (tx4) this.f10256c, (Set) this.f10257d);
        l70 l70Var = ((tx4) this.f10256c).f16568j;
        boolean z = !l70Var.f9712h.isEmpty() || l70Var.f9708d || l70Var.f9706b || l70Var.f9707c;
        tx4 tx4Var = (tx4) this.f10256c;
        if (tx4Var.f16575q) {
            if (z) {
                C0522cg.m1952l("Expedited jobs only support network and storage constraints");
                return null;
            }
            if (tx4Var.f16565g > 0) {
                C0522cg.m1952l("Expedited jobs cannot be delayed");
                return null;
            }
        }
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        this.f10255b = uuidRandomUUID;
        String string = uuidRandomUUID.toString();
        string.getClass();
        tx4 tx4Var2 = (tx4) this.f10256c;
        tx4Var2.getClass();
        String str = tx4Var2.f16561c;
        int i = tx4Var2.f16560b;
        String str2 = tx4Var2.f16562d;
        hf0 hf0Var = new hf0(tx4Var2.f16563e);
        hf0 hf0Var2 = new hf0(tx4Var2.f16564f);
        long j = tx4Var2.f16565g;
        long j2 = tx4Var2.f16566h;
        long j3 = tx4Var2.f16567i;
        l70 l70Var2 = tx4Var2.f16568j;
        l70Var2.getClass();
        this.f10256c = new tx4(string, i, str, str2, hf0Var, hf0Var2, j, j2, j3, new l70(l70Var2.f9705a, l70Var2.f9706b, l70Var2.f9707c, l70Var2.f9708d, l70Var2.f9709e, l70Var2.f9710f, l70Var2.f9711g, l70Var2.f9712h), tx4Var2.f16569k, tx4Var2.f16570l, tx4Var2.f16571m, tx4Var2.f16572n, tx4Var2.f16573o, tx4Var2.f16574p, tx4Var2.f16575q, tx4Var2.f16576r, tx4Var2.f16577s, 524288, 0);
        return r53Var;
    }

    /* JADX INFO: renamed from: s */
    public void m7343s(j64 j64Var, fl2 fl2Var) {
        C2854tz c2854tz = (C2854tz) this.f10257d;
        ih0 ih0Var = c2854tz.f16620h.f1112a;
        c2854tz.f16617e.getClass();
        if (ih0Var == null) {
            ih0Var = null;
        }
        if (j64Var.f8230a == i64.CANCELLED && ih0Var != null && ih0Var.m4936a()) {
            eg1 eg1Var = new eg1(1);
            c2854tz.f16621i.mo1516d(eg1Var);
            j64Var = j64.f8220h.m6331b("ClientCall was cancelled at or after deadline. " + eg1Var);
            fl2Var = new fl2();
        }
        ha3.m4459b();
        c2854tz.f16614b.execute(new C2723qz(this, j64Var, fl2Var));
    }

    /* JADX INFO: renamed from: v */
    public void m7344v(Bundle bundle) {
        HashSet hashSet = (HashSet) this.f10256c;
        String string = ((Context) this.f10257d).getString(C1261R.string.androidx_startup);
        if (bundle != null) {
            try {
                HashSet hashSet2 = new HashSet();
                for (String str : bundle.keySet()) {
                    if (string.equals(bundle.getString(str, null))) {
                        Class<?> cls = Class.forName(str);
                        if (uw1.class.isAssignableFrom(cls)) {
                            hashSet.add(cls);
                        }
                    }
                }
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    m7345w((Class) it.next(), hashSet2);
                }
            } catch (ClassNotFoundException e) {
                throw new j40(e, 8);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public Object m7345w(Class cls, HashSet hashSet) {
        Object objMo528b;
        HashMap map = (HashMap) this.f10255b;
        if (gk5.m4217t()) {
            try {
                Trace.beginSection(gk5.m4194H(cls.getSimpleName()));
            } catch (Throwable th) {
                Trace.endSection();
                throw th;
            }
        }
        if (hashSet.contains(cls)) {
            throw new IllegalStateException("Cannot initialize " + cls.getName() + ". Cycle detected.");
        }
        if (map.containsKey(cls)) {
            objMo528b = map.get(cls);
        } else {
            hashSet.add(cls);
            try {
                uw1 uw1Var = (uw1) cls.getDeclaredConstructor(null).newInstance(null);
                List<Class> listMo527a = uw1Var.mo527a();
                if (!listMo527a.isEmpty()) {
                    for (Class cls2 : listMo527a) {
                        if (!map.containsKey(cls2)) {
                            m7345w(cls2, hashSet);
                        }
                    }
                }
                objMo528b = uw1Var.mo528b((Context) this.f10257d);
                hashSet.remove(cls);
                map.put(cls, objMo528b);
            } catch (Throwable th2) {
                throw new j40(th2, 8);
            }
        }
        Trace.endSection();
        return objMo528b;
    }

    /* JADX INFO: renamed from: x */
    public void m7346x(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        HashMap map = (HashMap) this.f10255b;
        ph3 ph3Var = new ph3(byteArrayOutputStream, map, (HashMap) this.f10256c, (m13) this.f10257d);
        m13 m13Var = (m13) map.get(obj.getClass());
        if (m13Var != null) {
            m13Var.mo368a(obj, ph3Var);
            return;
        }
        throw new xr0("No encoder for " + obj.getClass());
    }

    /* JADX INFO: renamed from: y */
    public lj1 m7347y() throws Throwable {
        HttpsURLConnection httpsURLConnection;
        gd0.m4142b();
        InputStream inputStream = null;
        String string = null;
        inputStream = null;
        try {
            String strM7321t = m7321t((String) this.f10255b, (HashMap) this.f10256c);
            String strConcat = "GET Request URL: ".concat(strM7321t);
            if (Log.isLoggable("FirebaseCrashlytics", 2)) {
                Log.v("FirebaseCrashlytics", strConcat, null);
            }
            httpsURLConnection = (HttpsURLConnection) new URL(strM7321t).openConnection();
            try {
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod("GET");
                for (Map.Entry entry : ((HashMap) this.f10257d).entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                        char[] cArr = new char[8192];
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            int i = bufferedReader.read(cArr);
                            if (i == -1) {
                                break;
                            }
                            sb.append(cArr, 0, i);
                        }
                        string = sb.toString();
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new lj1(responseCode, string);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    @Override // p000.gx1
    /* JADX INFO: renamed from: e */
    public void mo3974e() {
    }

    public /* synthetic */ lx4(Object obj, Object obj2, Object obj3, int i) {
        this.f10254a = i;
        this.f10255b = obj;
        this.f10256c = obj2;
        this.f10257d = obj3;
    }

    public lx4(byte[] bArr, byte[] bArr2, byte[] bArr3, BigInteger bigInteger, hz5 hz5Var) {
        this.f10254a = 3;
        this.f10257d = BigInteger.ZERO;
        this.f10256c = bigInteger;
        this.f10255b = hz5Var;
    }

    public lx4(WorkDatabase_Impl workDatabase_Impl) {
        this.f10254a = 0;
        this.f10255b = workDatabase_Impl;
        new am0(workDatabase_Impl, 4);
        this.f10256c = new kb4(workDatabase_Impl, 2);
        this.f10257d = new kb4(workDatabase_Impl, 3);
    }

    public lx4(String str, HashMap map) {
        this.f10254a = 15;
        this.f10255b = str;
        this.f10256c = map;
        this.f10257d = new HashMap();
    }

    public lx4(r55 r55Var) {
        this.f10254a = 5;
        this.f10256c = new Object();
        this.f10255b = r55Var;
    }

    public lx4(kz0 kz0Var) {
        this.f10254a = 2;
        this.f10256c = null;
        this.f10257d = null;
        this.f10255b = kz0Var;
    }

    public lx4(FirebaseMessagingService firebaseMessagingService, kd1 kd1Var, ExecutorService executorService) {
        this.f10254a = 10;
        this.f10255b = executorService;
        this.f10256c = firebaseMessagingService;
        this.f10257d = kd1Var;
    }

    public /* synthetic */ lx4(int i) {
        this.f10254a = i;
    }

    public lx4(Context context) {
        this.f10254a = 1;
        this.f10257d = context.getApplicationContext();
        this.f10256c = new HashSet();
        this.f10255b = new HashMap();
    }

    public lx4(ux3 ux3Var) {
        this.f10254a = 27;
        this.f10257d = new HashMap();
        jd1.m6448t(ux3Var, "serviceDescriptor");
        this.f10256c = ux3Var;
        this.f10255b = ux3Var.f17332a;
    }

    public lx4(lb4 lb4Var, jc4 jc4Var, xi0 xi0Var, Set set) {
        this.f10254a = 12;
        this.f10255b = jc4Var;
        this.f10256c = lb4Var;
        this.f10257d = xi0Var;
        if (set.isEmpty()) {
            return;
        }
        Iterator it = set.iterator();
        while (it.hasNext()) {
            int[] iArr = (int[]) it.next();
            String str = new String(iArr, 0, iArr.length);
            m7333L(str, 0, str.length(), 1, true, new qo5(str, 5, false));
        }
    }

    public lx4(r55 r55Var, byte b) {
        this.f10254a = 29;
        this.f10255b = r55Var;
        this.f10256c = new ReentrantLock();
        this.f10257d = new WeakHashMap();
    }

    public lx4(C2854tz c2854tz, AbstractC2583nz abstractC2583nz) {
        this.f10254a = 7;
        this.f10257d = c2854tz;
        jd1.m6448t(abstractC2583nz, "observer");
        this.f10255b = abstractC2583nz;
    }
}
