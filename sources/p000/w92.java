package p000;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.UserManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuthRegistrar;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.security.GeneralSecurityException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class w92 implements fw0, ew0, ic5, h50 {

    /* JADX INFO: renamed from: v */
    public static final Object f18162v = new Object();

    /* JADX INFO: renamed from: w */
    public static w92 f18163w;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f18164a;

    /* JADX INFO: renamed from: b */
    public Object f18165b;

    /* JADX INFO: renamed from: c */
    public Object f18166c;

    /* JADX INFO: renamed from: d */
    public Object f18167d;

    /* JADX INFO: renamed from: e */
    public Object f18168e;

    /* JADX INFO: renamed from: f */
    public Object f18169f;

    public w92(Map map) {
        this.f18164a = 4;
        map.getClass();
        this.f18165b = new LinkedHashMap(map);
        this.f18166c = new LinkedHashMap();
        this.f18167d = new LinkedHashMap();
        this.f18168e = new LinkedHashMap();
        this.f18169f = new u61(this, 3);
    }

    /* JADX INFO: renamed from: a */
    public static w92 m10896a(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        w92 w92Var = new w92(sharedPreferences, scheduledThreadPoolExecutor);
        synchronized (((ArrayDeque) w92Var.f18168e)) {
            try {
                ((ArrayDeque) w92Var.f18168e).clear();
                String string = ((SharedPreferences) w92Var.f18165b).getString((String) w92Var.f18166c, "");
                if (!TextUtils.isEmpty(string) && string.contains((String) w92Var.f18167d)) {
                    String[] strArrSplit = string.split((String) w92Var.f18167d, -1);
                    if (strArrSplit.length == 0) {
                        Log.e("FirebaseMessaging", "Corrupted queue. Please check the queue contents and item separator provided");
                    }
                    for (String str : strArrSplit) {
                        if (!TextUtils.isEmpty(str)) {
                            ((ArrayDeque) w92Var.f18168e).add(str);
                        }
                    }
                    return w92Var;
                }
                return w92Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static w92 m10897b(Context context) {
        w92 w92Var;
        synchronized (f18162v) {
            try {
                if (f18163w == null) {
                    f18163w = new w92(context.getApplicationContext());
                }
                w92Var = f18163w;
            } catch (Throwable th) {
                throw th;
            }
        }
        return w92Var;
    }

    /* JADX INFO: renamed from: c */
    public static Exception m10898c(Task task) {
        return task.getException() != null ? task.getException() : new ExecutionException(new RuntimeException("Unexpected Error"));
    }

    /* JADX INFO: renamed from: i */
    public static w92 m10899i(String str, xg5 xg5Var, zm5 zm5Var, xm5 xm5Var, Integer num) throws GeneralSecurityException {
        xm5 xm5Var2 = xm5.f19067e;
        if (num != null && xm5Var.equals(xm5Var2)) {
            nl5.m7797e("Cannot set idRequirement for OutputPrefixType RAW");
            return null;
        }
        if (num == null && !xm5Var.equals(xm5Var2)) {
            nl5.m7797e("Cannot have null idRequirement unless OutputPrefixType is RAW");
            return null;
        }
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt < '!' || cCharAt > '~') {
                throw new GeneralSecurityException("typeURL " + str + " contains non-ascii character at position " + i);
            }
        }
        return new w92(str, xg5Var, zm5Var, xm5Var, num, 13);
    }

    /* JADX INFO: renamed from: d */
    public boolean m10900d() {
        ApplicationInfo applicationInfo;
        Bundle bundle;
        C0618a c0618a = (C0618a) this.f18166c;
        c0618a.m2200a();
        Context context = c0618a.f2641a;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (bundle = (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)).metaData) == null || !bundle.containsKey("firebase_messaging_installation_id_enabled")) {
                return false;
            }
            return applicationInfo.metaData.getBoolean("firebase_messaging_installation_id_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: e */
    public Task m10901e() {
        Task taskForException;
        int i;
        boolean zM10900d = m10900d();
        final int i2 = 1;
        if (zM10900d && ((x70) this.f18169f).m11180f() >= 261200000) {
            final ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor(new pr2("Firebase-Messaging-Network-Io"));
            final int i3 = 0;
            return ((l11) ((m11) this.f18167d)).m7029e().continueWithTask(executorServiceNewSingleThreadExecutor, new Continuation(this) { // from class: yd1

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ w92 f19597b;

                {
                    this.f19597b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    int i4 = i2;
                    ExecutorService executorService = executorServiceNewSingleThreadExecutor;
                    w92 w92Var = this.f19597b;
                    switch (i4) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(w92.m10898c(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            C0618a c0618a = (C0618a) w92Var.f18166c;
                            c0618a.m2200a();
                            x11 x11Var = c0618a.f2643c;
                            String str3 = x11Var.f18660a;
                            c0618a.m2200a();
                            tm3 tm3Var = new tm3(x70.m11178e(c0618a), x11Var.f18661b, str3, str, str2);
                            by0 by0Var = (by0) w92Var.f18165b;
                            by0Var.getClass();
                            nc4 nc4VarM7717b = nc4.m7717b();
                            nc4VarM7717b.f11097a = new sw0[]{nz1.f11482e};
                            nc4VarM7717b.f11100d = new wx4(23, by0Var, tm3Var);
                            nc4VarM7717b.f11099c = 39001;
                            return by0Var.m1432b(0, nc4VarM7717b.m7718a()).continueWith(executorService, new zd1(str));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(w92.m10898c(task));
                            }
                            return ((l11) ((m11) w92Var.f18167d)).m7028c().continueWithTask(executorService, new zd1(w92Var, ((C2419kl) task.getResult()).f9322a));
                    }
                }
            }).continueWithTask(executorServiceNewSingleThreadExecutor, new Continuation(this) { // from class: yd1

                /* JADX INFO: renamed from: b */
                public final /* synthetic */ w92 f19597b;

                {
                    this.f19597b = this;
                }

                @Override // com.google.android.gms.tasks.Continuation
                public final Object then(Task task) {
                    int i4 = i3;
                    ExecutorService executorService = executorServiceNewSingleThreadExecutor;
                    w92 w92Var = this.f19597b;
                    switch (i4) {
                        case 0:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(w92.m10898c(task));
                            }
                            String str = (String) ((Pair) task.getResult()).first;
                            String str2 = (String) ((Pair) task.getResult()).second;
                            C0618a c0618a = (C0618a) w92Var.f18166c;
                            c0618a.m2200a();
                            x11 x11Var = c0618a.f2643c;
                            String str3 = x11Var.f18660a;
                            c0618a.m2200a();
                            tm3 tm3Var = new tm3(x70.m11178e(c0618a), x11Var.f18661b, str3, str, str2);
                            by0 by0Var = (by0) w92Var.f18165b;
                            by0Var.getClass();
                            nc4 nc4VarM7717b = nc4.m7717b();
                            nc4VarM7717b.f11097a = new sw0[]{nz1.f11482e};
                            nc4VarM7717b.f11100d = new wx4(23, by0Var, tm3Var);
                            nc4VarM7717b.f11099c = 39001;
                            return by0Var.m1432b(0, nc4VarM7717b.m7718a()).continueWith(executorService, new zd1(str));
                        default:
                            if (!task.isSuccessful()) {
                                return Tasks.forException(w92.m10898c(task));
                            }
                            return ((l11) ((m11) w92Var.f18167d)).m7028c().continueWithTask(executorService, new zd1(w92Var, ((C2419kl) task.getResult()).f9322a));
                    }
                }
            });
        }
        C0017ab c0017ab = (C0017ab) this.f18168e;
        String strM11178e = x70.m11178e((C0618a) c0017ab.f179a);
        Bundle bundle = new Bundle();
        try {
            c0017ab.m291e(bundle, strM11178e, zM10900d);
            qr3 qr3Var = (qr3) c0017ab.f181c;
            wm0 wm0Var = wm0.f18454c;
            nj1 nj1Var = qr3Var.f14355c;
            if (nj1Var.m7742b() < 12000000) {
                taskForException = nj1Var.m7741a() != 0 ? qr3Var.m9323b(bundle).continueWithTask(wm0Var, new se3(29, qr3Var, bundle)) : Tasks.forException(new IOException("MISSING_INSTANCEID_SERVICE"));
            } else {
                u96 u96VarM10342e = u96.m10342e(qr3Var.f14354b);
                synchronized (u96VarM10342e) {
                    i = u96VarM10342e.f16848b;
                    u96VarM10342e.f16848b = i + 1;
                }
                taskForException = u96VarM10342e.m10346f(new v56(i, 1, bundle, 1)).continueWith(wm0Var, qb4.f14055c);
            }
        } catch (InterruptedException | ExecutionException e) {
            taskForException = Tasks.forException(e);
        }
        return taskForException.continueWith(new ExecutorC2605od(i2), new C2608og(c0017ab, 25));
    }

    /* JADX INFO: renamed from: f */
    public void m10902f(C0038al c0038al, cl4 cl4Var) {
        bl4 bl4Var = (bl4) this.f18169f;
        C1393em c1393em = (C1393em) this.f18165b;
        String str = (String) this.f18166c;
        hk4 hk4Var = (hk4) this.f18168e;
        if (hk4Var == null) {
            C0522cg.m1954n("Null transformer");
            return;
        }
        wr0 wr0Var = (wr0) this.f18167d;
        lj0 lj0Var = bl4Var.f1625c;
        C1393em c1393emM3423b = c1393em.m3423b(c0038al.f415b);
        C0483bl c0483bl = new C0483bl();
        c0483bl.f1614h = new HashMap();
        c0483bl.f1612f = Long.valueOf(bl4Var.f1623a.m3129a());
        c0483bl.f1613g = Long.valueOf(bl4Var.f1624b.m3129a());
        c0483bl.f1607a = str;
        c0483bl.f1611e = new sr0(wr0Var, (byte[]) hk4Var.apply(c0038al.f414a));
        c0483bl.f1609c = null;
        C2877ul c2877ul = c0038al.f416c;
        if (c2877ul != null) {
            c0483bl.f1610d = c2877ul.f17065a;
        }
        lj0Var.f9976b.execute(new RunnableC1395eo(lj0Var, c1393emM3423b, cl4Var, c0483bl.m1512b(), 2));
    }

    /* JADX INFO: renamed from: g */
    public boolean m10903g(Intent intent) {
        String str;
        synchronized (((HashMap) this.f18166c)) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(((Context) this.f18165b).getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z = (intent.getFlags() & 8) != 0;
                if (z) {
                    Log.v("LocalBroadcastManager", "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList arrayList = (ArrayList) ((HashMap) this.f18167d).get(intent.getAction());
                if (arrayList != null) {
                    if (z) {
                        Log.v("LocalBroadcastManager", "Action list: " + arrayList);
                    }
                    ArrayList arrayList2 = null;
                    int i = 0;
                    while (i < arrayList.size()) {
                        v92 v92Var = (v92) arrayList.get(i);
                        if (z) {
                            Log.v("LocalBroadcastManager", "Matching against filter " + v92Var.f17541a);
                        }
                        if (v92Var.f17543c) {
                            if (z) {
                                Log.v("LocalBroadcastManager", "  Filter's target already added");
                            }
                            arrayList = arrayList;
                        } else {
                            int iMatch = v92Var.f17541a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                            if (iMatch >= 0) {
                                if (z) {
                                    Log.v("LocalBroadcastManager", "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(v92Var);
                                v92Var.f17543c = true;
                            } else {
                                arrayList = arrayList;
                                if (z) {
                                    if (iMatch == -4) {
                                        str = "category";
                                    } else if (iMatch == -3) {
                                        str = "action";
                                    } else if (iMatch != -2) {
                                        str = iMatch != -1 ? "unknown reason" : "type";
                                    } else {
                                        str = "data";
                                    }
                                    Log.v("LocalBroadcastManager", "  Filter did not match: " + str);
                                }
                            }
                        }
                        i++;
                        arrayList = arrayList;
                    }
                    if (arrayList2 != null) {
                        for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                            ((v92) arrayList2.get(i2)).f17543c = false;
                        }
                        ((ArrayList) this.f18168e).add(new kx4(intent, arrayList2, false));
                        if (!((HandlerC2863u7) this.f18169f).hasMessages(1)) {
                            ((HandlerC2863u7) this.f18169f).sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.th3
    public Object get() {
        switch (this.f18164a) {
            case 1:
                return new lj0((Executor) ((th3) this.f18165b).get(), (hl2) ((th3) this.f18166c).get(), (lx4) ((lx4) this.f18167d).get(), (gs3) ((th3) this.f18168e).get(), (gs3) ((th3) this.f18169f).get());
            case 2:
            default:
                return new qy3((C0618a) ((kl5) this.f18165b).f9339b, (m11) ((sh3) this.f18166c).get(), (qz3) ((sh3) this.f18167d).get(), (et0) ((sh3) this.f18168e).get(), (fa0) ((sh3) this.f18169f).get());
            case 3:
                return new qn3((ue4) ((sh3) this.f18165b).get(), (m11) ((sh3) this.f18166c).get(), (C3086zc) ((sh3) this.f18167d).get(), (tn3) ((sh3) this.f18168e).get(), (h04) ((sh3) this.f18169f).get());
        }
    }

    /* JADX INFO: renamed from: h */
    public void m10904h(Object obj, String str) {
        po5 po5Var = yk3.f19809c;
        str.getClass();
        ((LinkedHashMap) this.f18165b).put(str, obj);
        cr2 cr2Var = (cr2) ((LinkedHashMap) this.f18167d).get(str);
        if (cr2Var != null) {
            ((e64) cr2Var).m3323d(null, obj == null ? po5Var : obj);
        }
        cr2 cr2Var2 = (cr2) ((LinkedHashMap) this.f18168e).get(str);
        if (cr2Var2 != null) {
            e64 e64Var = (e64) cr2Var2;
            if (obj == null) {
                obj = po5Var;
            }
            e64Var.m3323d(null, obj);
        }
    }

    /* JADX INFO: renamed from: j */
    public void m10905j(HttpURLConnection httpURLConnection) {
        kg1 kg1Var;
        String str;
        C0618a c0618a = (C0618a) this.f18168e;
        String strM1374m = ba0.m1374m((String) this.f18167d, "/FirebaseCore-Android");
        if (((xd1) this.f18166c) == null) {
            this.f18166c = new xd1((Context) this.f18165b);
        }
        httpURLConnection.setRequestProperty("X-Android-Package", ((xd1) this.f18166c).f18910a);
        httpURLConnection.setRequestProperty("X-Android-Cert", ((xd1) this.f18166c).f18911b);
        httpURLConnection.setRequestProperty("Accept-Language", u30.m10293n0());
        httpURLConnection.setRequestProperty("X-Client-Version", strM1374m);
        httpURLConnection.setRequestProperty("X-Firebase-Locale", (String) this.f18169f);
        c0618a.m2200a();
        httpURLConnection.setRequestProperty("X-Firebase-GMPID", c0618a.f2643c.f18661b);
        h95 h95Var = (h95) c0618a.m2202c(h95.class);
        if (h95Var == null || (kg1Var = (kg1) h95Var.f6455c.get()) == null) {
            str = null;
        } else {
            try {
                aj0 aj0Var = (aj0) kg1Var;
                str = (String) Tasks.await(!((UserManager) aj0Var.f381b.getSystemService(UserManager.class)).isUserUnlocked() ? Tasks.forResult("") : Tasks.call(aj0Var.f384e, new zi0(aj0Var, 0)));
            } catch (InterruptedException | ExecutionException e) {
                Log.w("LocalRequestInterceptor", "Unable to get heartbeats: " + e.getMessage());
                str = null;
            }
        }
        httpURLConnection.setRequestProperty("X-Firebase-Client", str);
        h95 h95Var2 = (h95) c0618a.m2202c(h95.class);
        if (h95Var2 != null && h95Var2.f6454b.get() != null) {
            xh2.m11303i();
            return;
        }
        if (!TextUtils.isEmpty(null)) {
            httpURLConnection.setRequestProperty("X-Firebase-AppCheck", null);
        }
        this.f18169f = null;
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: m */
    public void mo224m(pb5 pb5Var) {
        switch (this.f18164a) {
            case 8:
                le5 le5Var = (le5) this.f18166c;
                pf5 pf5Var = (pf5) pb5Var;
                C2527ml c2527ml = (C2527ml) this.f18165b;
                lh0.m7225h("EMAIL");
                v45 v45Var = (v45) c2527ml.f10677w;
                if (((List) v45Var.f17465b).contains("EMAIL")) {
                    le5Var.f9853b = null;
                } else {
                    String str = (String) c2527ml.f10674e;
                    if (str != null) {
                        le5Var.f9853b = str;
                    }
                }
                lh0.m7225h("DISPLAY_NAME");
                if (((List) v45Var.f17465b).contains("DISPLAY_NAME")) {
                    le5Var.f9855d = null;
                } else {
                    String str2 = (String) c2527ml.f10673d;
                    if (str2 != null) {
                        le5Var.f9855d = str2;
                    }
                }
                lh0.m7225h("PHOTO_URL");
                if (((List) v45Var.f17465b).contains("PHOTO_URL")) {
                    le5Var.f9856e = null;
                } else {
                    String str3 = (String) c2527ml.f10676v;
                    if (str3 != null) {
                        le5Var.f9856e = str3;
                    }
                }
                if (!TextUtils.isEmpty((String) c2527ml.f10675f)) {
                    byte[] bytes = "redacted".getBytes();
                    lh0.m7225h(bytes == null ? null : Base64.encodeToString(bytes, 0));
                }
                lh0.m7225h("delete_passkey");
                if (((List) v45Var.f17465b).contains("delete_passkey")) {
                    zf5 zf5Var = id5.f7147d;
                    dj5 dj5Var = dj5.f3742v;
                    lh0.m7228k(dj5Var);
                    le5Var.f9864m = dj5Var;
                }
                je5 je5Var = pf5Var.f13408b;
                List arrayList = je5Var != null ? je5Var.f8380a : null;
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                je5 je5Var2 = new je5();
                le5Var.f9857f = je5Var2;
                je5Var2.f8380a.addAll(arrayList);
                va5 va5Var = (va5) this.f18167d;
                ue5 ue5Var = (ue5) this.f18168e;
                lh0.m7228k(ue5Var);
                String str4 = pf5Var.f13409c;
                String str5 = pf5Var.f13410d;
                if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5)) {
                    ue5Var = new ue5(str5, str4, Long.valueOf(pf5Var.f13411e), ue5Var.f16942d);
                }
                va5Var.mo7398f(ue5Var, le5Var);
                break;
            case 9:
                ic5 ic5Var = (ic5) this.f18165b;
                List list = ((he5) pb5Var).f6579a.f8380a;
                if (list == null || list.isEmpty()) {
                    ic5Var.mo12158zza("No users");
                } else {
                    m75.m7391p((C2527ml) this.f18168e, (m75) this.f18169f, (va5) this.f18166c, ic5Var, (le5) list.get(0), (ue5) this.f18167d);
                }
                break;
            default:
                g85 g85Var = (g85) this.f18165b;
                List list2 = ((he5) pb5Var).f6579a.f8380a;
                if (list2 == null || list2.isEmpty()) {
                    g85Var.mo12158zza("No users.");
                } else {
                    le5 le5Var2 = (le5) list2.get(0);
                    C2527ml c2527ml2 = new C2527ml();
                    String str6 = ((ue5) this.f18166c).f16940b;
                    lh0.m7225h(str6);
                    c2527ml2.f10671b = str6;
                    String str7 = (String) this.f18167d;
                    lh0.m7225h(str7);
                    ((List) ((v45) c2527ml2.f10678x).f17465b).add(str7);
                    m75.m7391p(c2527ml2, ((g85) this.f18169f).f5697d, (va5) this.f18168e, g85Var, le5Var2, (ue5) this.f18166c);
                }
                break;
        }
    }

    @Override // p000.h50
    /* JADX INFO: renamed from: p */
    public Object mo146p(mj4 mj4Var) {
        return FirebaseAuthRegistrar.lambda$getComponents$0((mj3) this.f18165b, (mj3) this.f18166c, (mj3) this.f18167d, (mj3) this.f18168e, (mj3) this.f18169f, mj4Var);
    }

    @Override // p000.ic5
    /* JADX INFO: renamed from: zza */
    public void mo12158zza(String str) {
        switch (this.f18164a) {
            case 8:
                ((ic5) this.f18169f).mo12158zza(str);
                break;
            case 9:
                ((ic5) this.f18165b).mo12158zza(str);
                break;
            default:
                ((va5) this.f18168e).mo7394a(g36.m4036w(str));
                break;
        }
    }

    public /* synthetic */ w92(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i) {
        this.f18164a = i;
        this.f18165b = obj;
        this.f18166c = obj2;
        this.f18167d = obj3;
        this.f18168e = obj4;
        this.f18169f = obj5;
    }

    public w92(C2527ml c2527ml, m75 m75Var, va5 va5Var, ic5 ic5Var, le5 le5Var, ue5 ue5Var) {
        this.f18164a = 8;
        this.f18165b = c2527ml;
        this.f18166c = le5Var;
        this.f18167d = va5Var;
        this.f18168e = ue5Var;
        this.f18169f = ic5Var;
        Objects.requireNonNull(m75Var);
    }

    public w92(C2527ml c2527ml, m75 m75Var, va5 va5Var, ic5 ic5Var, ue5 ue5Var) {
        this.f18164a = 9;
        this.f18165b = ic5Var;
        this.f18166c = va5Var;
        this.f18167d = ue5Var;
        this.f18168e = c2527ml;
        Objects.requireNonNull(m75Var);
        this.f18169f = m75Var;
    }

    public w92(um2 um2Var, l66 l66Var, HashMap map) {
        this.f18164a = 14;
        this.f18165b = new ConcurrentHashMap();
        um2Var.getClass();
        this.f18167d = um2Var;
        l66Var.getClass();
        this.f18168e = l66Var;
        this.f18166c = map;
        jd1.m6441n(!map.isEmpty());
        this.f18169f = qz5.f14479c;
    }

    public w92(Context context, C0618a c0618a, m11 m11Var, C0017ab c0017ab, x70 x70Var) {
        this.f18164a = 2;
        this.f18165b = new by0(context, null, by0.f1856p, InterfaceC2596o9.f11668g, ae1.f230c);
        this.f18166c = c0618a;
        this.f18167d = m11Var;
        this.f18168e = c0017ab;
        this.f18169f = x70Var;
    }

    public w92(g85 g85Var, g85 g85Var2, ue5 ue5Var, String str, va5 va5Var) {
        this.f18164a = 10;
        this.f18165b = g85Var2;
        this.f18166c = ue5Var;
        this.f18167d = str;
        this.f18168e = va5Var;
        this.f18169f = g85Var;
    }

    public /* synthetic */ w92() {
        this.f18164a = 12;
    }

    public w92(Context context, C0618a c0618a, String str) {
        this.f18164a = 11;
        lh0.m7228k(context);
        this.f18165b = context;
        lh0.m7228k(c0618a);
        this.f18168e = c0618a;
        this.f18167d = "Android/Fallback/".concat(str);
    }

    public w92(SharedPreferences sharedPreferences, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        this.f18164a = 6;
        this.f18168e = new ArrayDeque();
        this.f18165b = sharedPreferences;
        this.f18166c = "topic_operation_queue";
        this.f18167d = ",";
        this.f18169f = scheduledThreadPoolExecutor;
    }

    public w92(Context context) {
        this.f18164a = 0;
        this.f18166c = new HashMap();
        this.f18167d = new HashMap();
        this.f18168e = new ArrayList();
        this.f18165b = context;
        this.f18169f = new HandlerC2863u7(this, context.getMainLooper());
    }
}
