package com.google.firebase.auth;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.C0618a;
import com.google.firebase.auth.internal.C0619a;
import io.flutter.plugins.firebase.auth.PhoneNumberVerificationStreamHandler$onListen$callbacks$1;
import io.flutter.plugins.firebase.crashlytics.Constants;
import java.lang.ref.WeakReference;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p000.AbstractC2606oe;
import p000.AbstractC2744rg;
import p000.C0017ab;
import p000.C1466g5;
import p000.C1478ge;
import p000.C1508h5;
import p000.C1557i5;
import p000.a11;
import p000.ad5;
import p000.an2;
import p000.b26;
import p000.ba5;
import p000.bb3;
import p000.bj5;
import p000.bn2;
import p000.by3;
import p000.da5;
import p000.de1;
import p000.du5;
import p000.eo3;
import p000.fj5;
import p000.g36;
import p000.g75;
import p000.h95;
import p000.hb5;
import p000.hm5;
import p000.hq1;
import p000.i01;
import p000.i95;
import p000.j01;
import p000.jg6;
import p000.jz1;
import p000.k35;
import p000.k65;
import p000.k75;
import p000.km5;
import p000.kx4;
import p000.lg5;
import p000.lh0;
import p000.lq0;
import p000.m21;
import p000.my1;
import p000.n32;
import p000.nc5;
import p000.o60;
import p000.oi5;
import p000.p95;
import p000.pc5;
import p000.pi5;
import p000.q26;
import p000.qk5;
import p000.sb5;
import p000.sj4;
import p000.u95;
import p000.ua5;
import p000.ue5;
import p000.uh3;
import p000.uk5;
import p000.vc4;
import p000.wa3;
import p000.wl5;
import p000.wy5;
import p000.xa3;
import p000.xc5;
import p000.xk5;
import p000.xx5;
import p000.ya3;
import p000.za5;
import p000.zc2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public class FirebaseAuth implements my1 {

    /* JADX INFO: renamed from: A */
    public String f2654A;

    /* JADX INFO: renamed from: a */
    public final C0618a f2655a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList f2656b;

    /* JADX INFO: renamed from: c */
    public final CopyOnWriteArrayList f2657c;

    /* JADX INFO: renamed from: d */
    public final CopyOnWriteArrayList f2658d;

    /* JADX INFO: renamed from: e */
    public final kx4 f2659e;

    /* JADX INFO: renamed from: f */
    public m21 f2660f;

    /* JADX INFO: renamed from: g */
    public final o60 f2661g;

    /* JADX INFO: renamed from: h */
    public final Object f2662h;

    /* JADX INFO: renamed from: i */
    public String f2663i;

    /* JADX INFO: renamed from: j */
    public final Object f2664j;

    /* JADX INFO: renamed from: k */
    public String f2665k;

    /* JADX INFO: renamed from: l */
    public C0017ab f2666l;

    /* JADX INFO: renamed from: m */
    public final RecaptchaAction f2667m;

    /* JADX INFO: renamed from: n */
    public final RecaptchaAction f2668n;

    /* JADX INFO: renamed from: o */
    public final RecaptchaAction f2669o;

    /* JADX INFO: renamed from: p */
    public final RecaptchaAction f2670p;

    /* JADX INFO: renamed from: q */
    public final RecaptchaAction f2671q;

    /* JADX INFO: renamed from: r */
    public final RecaptchaAction f2672r;

    /* JADX INFO: renamed from: s */
    public final by3 f2673s;

    /* JADX INFO: renamed from: t */
    public final km5 f2674t;

    /* JADX INFO: renamed from: u */
    public final C0619a f2675u;

    /* JADX INFO: renamed from: v */
    public final uh3 f2676v;

    /* JADX INFO: renamed from: w */
    public hm5 f2677w;

    /* JADX INFO: renamed from: x */
    public final Executor f2678x;

    /* JADX INFO: renamed from: y */
    public final Executor f2679y;

    /* JADX INFO: renamed from: z */
    public final Executor f2680z;

    /* JADX WARN: Code duplicated, block: B:4:0x00d1  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.RegisterArg.getSVar()" because "arg" is null
    	at jadx.core.dex.instructions.args.RegisterArg.sameCodeVar(RegisterArg.java:193)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.extractConstNumber(SwitchOverStringVisitor.java:369)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.collectPart1RegionCases(SwitchOverStringVisitor.java:207)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:108)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:72)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:140)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:47)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:66)
     */
    public FirebaseAuth(C0618a c0618a, uh3 uh3Var, Executor executor, Executor executor2, ScheduledExecutorService scheduledExecutorService, Executor executor3) {
        i95 i95VarM1704u;
        ue5 ue5VarM10376i;
        kx4 kx4Var = new kx4();
        kx4Var.f9527a = new ua5(c0618a, scheduledExecutorService);
        kx4Var.f9528b = executor;
        c0618a.m2200a();
        Context context = c0618a.f2641a;
        String strM2203g = c0618a.m2203g();
        by3 by3Var = new by3();
        lh0.m7228k(context);
        lh0.m7225h(strM2203g);
        by3Var.f1863a = strM2203g;
        Context applicationContext = context.getApplicationContext();
        by3Var.f1864b = applicationContext;
        byte b = 0;
        by3Var.f1865c = applicationContext.getSharedPreferences("com.google.firebase.auth.api.Store.".concat(strM2203g), 0);
        by3Var.f1866d = new zc2("StorageHelpers", new String[0]);
        km5 km5Var = km5.f9352c;
        this.f2656b = new CopyOnWriteArrayList();
        this.f2657c = new CopyOnWriteArrayList();
        this.f2658d = new CopyOnWriteArrayList();
        this.f2662h = new Object();
        this.f2664j = new Object();
        this.f2667m = RecaptchaAction.custom("getOobCode");
        this.f2668n = RecaptchaAction.custom("signInWithPassword");
        this.f2669o = RecaptchaAction.custom("signUpPassword");
        this.f2670p = RecaptchaAction.custom("sendVerificationCode");
        this.f2671q = RecaptchaAction.custom("mfaSmsEnrollment");
        this.f2672r = RecaptchaAction.custom("mfaSmsSignIn");
        this.f2655a = c0618a;
        this.f2659e = kx4Var;
        this.f2673s = by3Var;
        o60 o60Var = new o60();
        o60Var.f11632a = false;
        o60Var.f11633b = false;
        this.f2661g = o60Var;
        lh0.m7228k(km5Var);
        this.f2674t = km5Var;
        this.f2675u = C0619a.f2687b;
        this.f2676v = uh3Var;
        this.f2678x = executor;
        this.f2679y = executor2;
        this.f2680z = executor3;
        by3 by3Var2 = this.f2673s;
        String strM1685D = by3Var2.m1685D("com.google.firebase.auth.FIREBASE_USER");
        zc2 zc2Var = (zc2) by3Var2.f1866d;
        if (TextUtils.isEmpty(strM1685D)) {
            i95VarM1704u = null;
        } else {
            try {
                JSONObject jSONObject = new JSONObject(strM1685D);
                if (jSONObject.has("type") && "com.google.firebase.auth.internal.DefaultFirebaseUser".equalsIgnoreCase(jSONObject.optString("type"))) {
                    i95VarM1704u = by3Var2.m1704u(jSONObject);
                } else {
                    i95VarM1704u = null;
                }
            } catch (Exception unused) {
                Log.i(zc2Var.f20429a, zc2Var.m11952d("Failed to restore user data from persistent storage.", new Object[0]));
            }
        }
        this.f2660f = i95VarM1704u;
        if (i95VarM1704u != null) {
            String strM1685D2 = by3Var2.m1685D("com.google.firebase.auth.GET_TOKEN_RESPONSE." + i95VarM1704u.f7079b.f8444a);
            if (strM1685D2 != null) {
                try {
                    ue5VarM10376i = ue5.m10376i(strM1685D2);
                } catch (g75 unused2) {
                    Log.i(zc2Var.f20429a, zc2Var.m11952d("Failed to restore token data from persistent storage.", new Object[0]));
                    ue5VarM10376i = null;
                }
            } else {
                ue5VarM10376i = null;
            }
            if (ue5VarM10376i != null) {
                m2213t(this, this.f2660f, ue5VarM10376i, false, false);
            }
        }
        xk5 xk5Var = this.f2674t.f9353a;
        xk5Var.getClass();
        C0618a c0618a2 = this.f2655a;
        c0618a2.m2200a();
        SharedPreferences sharedPreferences = c0618a2.f2641a.getSharedPreferences("com.google.firebase.auth.internal.ProcessDeathHelper", 0);
        if (c0618a2.getName().equals(sharedPreferences.getString("firebaseAppName", ""))) {
            if (!sharedPreferences.contains("verifyAssertionRequest")) {
                if (sharedPreferences.contains("recaptchaToken")) {
                    String string = sharedPreferences.getString("recaptchaToken", "");
                    String string2 = sharedPreferences.getString("operation", "");
                    xk5Var.f19042b = sharedPreferences.getLong(Constants.TIMESTAMP, 0L);
                    string2.getClass();
                    xk5Var.f19041a = string2.equals("com.google.firebase.auth.internal.ACTION_SHOW_RECAPTCHA") ? Tasks.forResult(string) : null;
                    xk5.m11345d(sharedPreferences);
                    return;
                }
                if (sharedPreferences.contains("statusCode")) {
                    Status status = new Status(sharedPreferences.getInt("statusCode", 17062), sharedPreferences.getString("statusMessage", ""), null, null);
                    xk5Var.f19042b = sharedPreferences.getLong(Constants.TIMESTAMP, 0L);
                    xk5.m11345d(sharedPreferences);
                    Tasks.forException(za5.m11906a(status));
                    return;
                }
                return;
            }
            String string3 = sharedPreferences.getString("verifyAssertionRequest", "");
            lg5 lg5Var = (lg5) AbstractC2606oe.m8103s(string3 == null ? null : Base64.decode(string3, 10), lg5.CREATOR);
            String string4 = sharedPreferences.getString("operation", "");
            String string5 = sharedPreferences.getString("tenantId", null);
            String string6 = sharedPreferences.getString("firebaseUserUid", "");
            xk5Var.f19042b = sharedPreferences.getLong(Constants.TIMESTAMP, 0L);
            if (string5 != null) {
                m2224j(string5);
                lg5Var.f9911C = string5;
            }
            string4.getClass();
            switch (string4.hashCode()) {
                case -98509410:
                    if (!string4.equals("com.google.firebase.auth.internal.NONGMSCORE_REAUTHENTICATE")) {
                        b = -1;
                    }
                    break;
                case 175006864:
                    b = !string4.equals("com.google.firebase.auth.internal.NONGMSCORE_LINK") ? (byte) -1 : (byte) 1;
                    break;
                case 1450464913:
                    b = !string4.equals("com.google.firebase.auth.internal.NONGMSCORE_SIGN_IN") ? (byte) -1 : (byte) 2;
                    break;
                default:
                    b = -1;
                    break;
            }
            switch (b) {
                case 0:
                    if (((i95) m2218d()).f7079b.f8444a.equals(string6)) {
                        m2232w(m2218d(), wl5.m11049l(lg5Var));
                    }
                    break;
                case 1:
                    if (((i95) m2218d()).f7079b.f8444a.equals(string6)) {
                        m2229o(m2218d(), wl5.m11049l(lg5Var));
                    }
                    break;
                case 2:
                    m2225k(wl5.m11049l(lg5Var));
                    break;
            }
            xk5.m11345d(sharedPreferences);
        }
    }

    public static FirebaseAuth getInstance() {
        h95 h95Var = (h95) C0618a.m2196e().m2202c(h95.class);
        lh0.m7228k(h95Var);
        return h95Var.m4454d();
    }

    /* JADX INFO: renamed from: q */
    public static void m2210q(a11 a11Var, xa3 xa3Var, String str) {
        vc4.m10669v("Invoking verification failure callback for phone number/uid - ", str, "FirebaseAuth");
        PhoneNumberVerificationStreamHandler$onListen$callbacks$1 phoneNumberVerificationStreamHandler$onListen$callbacks$1 = xa3Var.f18838c;
        nc5.m7720b(str, null);
        pc5 pc5Var = new pc5(phoneNumberVerificationStreamHandler$onListen$callbacks$1, str);
        Executor executor = xa3Var.f18839d;
        eo3 eo3Var = new eo3(20);
        eo3Var.f4498b = pc5Var;
        eo3Var.f4499c = a11Var;
        executor.execute(eo3Var);
    }

    /* JADX INFO: renamed from: r */
    public static void m2211r(xa3 xa3Var) {
        String str;
        String str2;
        bn2 bn2Var = xa3Var.f18843h;
        Executor executor = xa3Var.f18839d;
        Activity activity = xa3Var.f18841f;
        PhoneNumberVerificationStreamHandler$onListen$callbacks$1 phoneNumberVerificationStreamHandler$onListen$callbacks$1 = xa3Var.f18838c;
        ya3 ya3Var = xa3Var.f18842g;
        FirebaseAuth firebaseAuth = xa3Var.f18836a;
        if (bn2Var == null) {
            String str3 = xa3Var.f18840e;
            lh0.m7225h(str3);
            if (ya3Var == null && nc5.m7721c(str3, phoneNumberVerificationStreamHandler$onListen$callbacks$1, activity, executor)) {
                return;
            }
            firebaseAuth.f2675u.m2242a(firebaseAuth, str3, xa3Var.f18841f, firebaseAuth.m2235z(), xa3Var.f18845j, xa3Var.f18846k, firebaseAuth.f2670p).addOnCompleteListener(new du5(firebaseAuth, xa3Var, str3, 0));
            return;
        }
        pi5 pi5Var = (pi5) bn2Var;
        if (pi5Var.f13473a != null) {
            String str4 = xa3Var.f18840e;
            lh0.m7225h(str4);
            str2 = str4;
            str = str2;
        } else {
            bb3 bb3Var = xa3Var.f18844i;
            lh0.m7228k(bb3Var);
            String str5 = bb3Var.f1428a;
            lh0.m7225h(str5);
            str = str5;
            str2 = bb3Var.f1431d;
        }
        if (ya3Var == null || !nc5.m7721c(str, phoneNumberVerificationStreamHandler$onListen$callbacks$1, activity, executor)) {
            firebaseAuth.f2675u.m2242a(firebaseAuth, str2, xa3Var.f18841f, firebaseAuth.m2235z(), xa3Var.f18845j, xa3Var.f18846k, pi5Var.f13473a != null ? firebaseAuth.f2671q : firebaseAuth.f2672r).addOnCompleteListener(new du5(firebaseAuth, xa3Var, str, 1));
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m2212s(FirebaseAuth firebaseAuth, m21 m21Var) {
        if (m21Var != null) {
            Log.d("FirebaseAuth", "Notifying auth state listeners about user ( " + ((i95) m21Var).f7079b.f8444a + " ).");
        } else {
            Log.d("FirebaseAuth", "Notifying auth state listeners about a sign-out event.");
        }
        firebaseAuth.f2680z.execute(new k35(firebaseAuth, 16));
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c8  */
    /* JADX INFO: renamed from: t */
    public static void m2213t(FirebaseAuth firebaseAuth, m21 m21Var, ue5 ue5Var, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        String string;
        ArrayList arrayList;
        ArrayList arrayList2;
        lh0.m7228k(m21Var);
        lh0.m7228k(ue5Var);
        m21 m21Var2 = firebaseAuth.f2660f;
        boolean z7 = m21Var2 != null && ((i95) m21Var).f7079b.f8444a.equals(((i95) m21Var2).f7079b.f8444a);
        if (z7 || !z2) {
            m21 m21Var3 = firebaseAuth.f2660f;
            if (m21Var3 == null) {
                z4 = true;
                z3 = true;
            } else {
                z3 = (z7 && ((i95) m21Var3).f7078a.f16940b.equals(ue5Var.f16940b)) ? false : true;
                z4 = !z7;
            }
            if (firebaseAuth.f2660f != null) {
                i95 i95Var = (i95) m21Var;
                if (i95Var.f7079b.f8444a.equals(firebaseAuth.getUid())) {
                    firebaseAuth.f2660f.mo4877l(i95Var.f7082e);
                    if (!m21Var.mo4876j()) {
                        ((i95) firebaseAuth.f2660f).f7085w = Boolean.FALSE;
                    }
                    uk5 uk5Var = i95Var.f7076A;
                    if (uk5Var != null) {
                        arrayList2 = new ArrayList();
                        Iterator it = uk5Var.f17063a.iterator();
                        while (it.hasNext()) {
                            arrayList2.add((bb3) it.next());
                        }
                        Iterator it2 = uk5Var.f17064b.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add((sj4) it2.next());
                        }
                    } else {
                        arrayList2 = new ArrayList();
                    }
                    List arrayList3 = i95Var.f7077B;
                    firebaseAuth.f2660f.mo4878m(arrayList2);
                    i95 i95Var2 = (i95) firebaseAuth.f2660f;
                    if (arrayList3 == null) {
                        i95Var2.getClass();
                        arrayList3 = new ArrayList();
                    }
                    i95Var2.f7077B = arrayList3;
                } else {
                    firebaseAuth.f2660f = m21Var;
                }
            } else {
                firebaseAuth.f2660f = m21Var;
            }
            if (z) {
                by3 by3Var = firebaseAuth.f2673s;
                m21 m21Var4 = firebaseAuth.f2660f;
                by3Var.getClass();
                lh0.m7228k(m21Var4);
                zc2 zc2Var = (zc2) by3Var.f1866d;
                JSONObject jSONObject = new JSONObject();
                if (m21Var4 instanceof i95) {
                    i95 i95Var3 = (i95) m21Var4;
                    try {
                        jSONObject.put("cachedTokenState", i95Var3.f7078a.m10377j());
                        jSONObject.put("applicationName", C0618a.m2197f(i95Var3.f7080c).getName());
                        jSONObject.put("type", "com.google.firebase.auth.internal.DefaultFirebaseUser");
                        if (i95Var3.f7082e != null) {
                            JSONArray jSONArray = new JSONArray();
                            ArrayList arrayList4 = i95Var3.f7082e;
                            int size = arrayList4.size();
                            if (arrayList4.size() > 30) {
                                z6 = true;
                                zc2Var.m11954f("Provider user info list size larger than max size, truncating list to %d. Actual list size: %d", 30, Integer.valueOf(arrayList4.size()));
                                size = 30;
                            } else {
                                z6 = true;
                            }
                            boolean z8 = false;
                            for (int i = 0; i < size; i++) {
                                jg6 jg6Var = (jg6) arrayList4.get(i);
                                if (jg6Var.f8445b.equals("firebase")) {
                                    z8 = z6;
                                }
                                if (i == size - 1 && !z8) {
                                    break;
                                }
                                jSONArray.put(jg6Var.m6501j());
                            }
                            if (!z8) {
                                for (int i2 = size - 1; i2 < arrayList4.size() && i2 >= 0; i2++) {
                                    jg6 jg6Var2 = (jg6) arrayList4.get(i2);
                                    if (jg6Var2.f8445b.equals("firebase")) {
                                        jSONArray.put(jg6Var2.m6501j());
                                        z8 = z6;
                                        break;
                                    } else {
                                        if (i2 == arrayList4.size() - 1) {
                                            jSONArray.put(jg6Var2.m6501j());
                                        }
                                    }
                                }
                                if (!z8) {
                                    zc2Var.m11954f("Malformed user object! No Firebase Auth provider id found. Provider user info list size: %d, trimmed size: %d", Integer.valueOf(arrayList4.size()), Integer.valueOf(size));
                                    if (arrayList4.size() < 5) {
                                        StringBuilder sb = new StringBuilder("Provider user info list:\n");
                                        Iterator it3 = arrayList4.iterator();
                                        while (it3.hasNext()) {
                                            sb.append("Provider - " + ((jg6) it3.next()).f8445b + "\n");
                                        }
                                        zc2Var.m11954f(sb.toString(), new Object[0]);
                                    }
                                }
                            }
                            jSONObject.put("userInfos", jSONArray);
                        } else {
                            z6 = true;
                        }
                        jSONObject.put("anonymous", i95Var3.mo4876j());
                        jSONObject.put("version", "2");
                        hb5 hb5Var = i95Var3.f7086x;
                        if (hb5Var != null) {
                            JSONObject jSONObject2 = new JSONObject();
                            try {
                                jSONObject2.put("lastSignInTimestamp", hb5Var.f6492a);
                                jSONObject2.put("creationTimestamp", hb5Var.f6493b);
                            } catch (JSONException unused) {
                            }
                            jSONObject.put("userMetadata", jSONObject2);
                        }
                        uk5 uk5Var2 = i95Var3.f7076A;
                        if (uk5Var2 != null) {
                            arrayList = new ArrayList();
                            Iterator it4 = uk5Var2.f17063a.iterator();
                            while (it4.hasNext()) {
                                arrayList.add((bb3) it4.next());
                            }
                            Iterator it5 = uk5Var2.f17064b.iterator();
                            while (it5.hasNext()) {
                                arrayList.add((sj4) it5.next());
                            }
                        } else {
                            arrayList = new ArrayList();
                        }
                        if (!arrayList.isEmpty()) {
                            JSONArray jSONArray2 = new JSONArray();
                            for (int i3 = 0; i3 < arrayList.size(); i3++) {
                                jSONArray2.put(((an2) arrayList.get(i3)).mo424k());
                            }
                            jSONObject.put("userMultiFactorInfo", jSONArray2);
                        }
                        List list = i95Var3.f7077B;
                        if (list != null && !list.isEmpty()) {
                            JSONArray jSONArray3 = new JSONArray();
                            for (int i4 = 0; i4 < list.size(); i4++) {
                                oi5 oi5Var = (oi5) list.get(i4);
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("credentialId", oi5Var.f11850a);
                                jSONObject3.put("name", oi5Var.f11851b);
                                jSONObject3.put("displayName", oi5Var.f11852c);
                                jSONArray3.put(jSONObject3);
                            }
                            jSONObject.put("passkeyInfo", jSONArray3);
                        }
                        string = jSONObject.toString();
                        z5 = false;
                    } catch (Exception e) {
                        Log.wtf(zc2Var.f20429a, zc2Var.m11952d("Failed to turn object into JSON", new Object[0]), e);
                        throw new g75(e);
                    }
                } else {
                    z5 = false;
                    z6 = true;
                    string = null;
                }
                if (!TextUtils.isEmpty(string)) {
                    by3Var.m1708y("com.google.firebase.auth.FIREBASE_USER", string);
                }
            } else {
                z5 = false;
                z6 = true;
            }
            if (z3) {
                m21 m21Var5 = firebaseAuth.f2660f;
                if (m21Var5 != null) {
                    ((i95) m21Var5).f7078a = ue5Var;
                }
                m2214v(firebaseAuth, m21Var5);
            }
            if (z4) {
                m2212s(firebaseAuth, firebaseAuth.f2660f);
            }
            if (z) {
                by3 by3Var2 = firebaseAuth.f2673s;
                by3Var2.getClass();
                by3Var2.m1708y(n32.m7632h("com.google.firebase.auth.GET_TOKEN_RESPONSE.", ((i95) m21Var).f7079b.f8444a), ue5Var.m10377j());
            }
            m21 m21Var6 = firebaseAuth.f2660f;
            if (m21Var6 != null) {
                if (firebaseAuth.f2677w == null) {
                    C0618a c0618a = firebaseAuth.f2655a;
                    lh0.m7228k(c0618a);
                    firebaseAuth.f2677w = new hm5(c0618a);
                }
                hm5 hm5Var = firebaseAuth.f2677w;
                ue5 ue5Var2 = ((i95) m21Var6).f7078a;
                hm5Var.getClass();
                if (ue5Var2 == null) {
                    return;
                }
                Long l = ue5Var2.f16941c;
                long jLongValue = l == null ? 0L : l.longValue();
                if (jLongValue <= 0) {
                    jLongValue = 3600;
                }
                long jLongValue2 = (jLongValue * 1000) + ue5Var2.f16943e.longValue();
                fj5 fj5Var = hm5Var.f6715b;
                fj5Var.f5099b = jLongValue2;
                fj5Var.f5100c = -1L;
                if (hm5Var.f6714a > 0 && !hm5Var.f6716c) {
                    z5 = z6;
                }
                if (z5) {
                    hm5Var.f6715b.m3658a();
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m2214v(FirebaseAuth firebaseAuth, m21 m21Var) {
        if (m21Var != null) {
            Log.d("FirebaseAuth", "Notifying id token listeners about user ( " + ((i95) m21Var).f7079b.f8444a + " ).");
        } else {
            Log.d("FirebaseAuth", "Notifying id token listeners about a sign-out event.");
        }
        firebaseAuth.f2680z.execute(new xx5(10, firebaseAuth, new jz1(m21Var != null ? ((i95) m21Var).f7078a.f16940b : null)));
    }

    @Override // p000.my1
    /* JADX INFO: renamed from: a */
    public void mo2215a(hq1 hq1Var) {
        lh0.m7228k(hq1Var);
        CopyOnWriteArrayList copyOnWriteArrayList = this.f2658d;
        copyOnWriteArrayList.add(hq1Var);
        m2233x().m4528a(copyOnWriteArrayList.size());
    }

    @Override // p000.my1
    /* JADX INFO: renamed from: b */
    public void mo2216b(hq1 hq1Var) {
        lh0.m7228k(hq1Var);
        CopyOnWriteArrayList copyOnWriteArrayList = this.f2658d;
        copyOnWriteArrayList.remove(hq1Var);
        m2233x().m4528a(copyOnWriteArrayList.size());
    }

    @Override // p000.my1
    /* JADX INFO: renamed from: c */
    public Task mo2217c(boolean z) {
        return m2230p(this.f2660f, z);
    }

    /* JADX INFO: renamed from: d */
    public m21 m2218d() {
        return this.f2660f;
    }

    /* JADX INFO: renamed from: e */
    public final String m2219e() {
        String str;
        synchronized (this.f2662h) {
            str = this.f2663i;
        }
        return str;
    }

    /* JADX INFO: renamed from: f */
    public String m2220f() {
        String str;
        synchronized (this.f2664j) {
            str = this.f2665k;
        }
        return str;
    }

    /* JADX INFO: renamed from: g */
    public Task m2221g() {
        if (this.f2666l == null) {
            this.f2666l = new C0017ab(this.f2655a, this);
        }
        return this.f2666l.m293h(this.f2665k, Boolean.FALSE).continueWithTask(new q26(6));
    }

    @Override // p000.my1
    public String getUid() {
        m21 m21Var = this.f2660f;
        if (m21Var == null) {
            return null;
        }
        return ((i95) m21Var).f7079b.f8444a;
    }

    /* JADX INFO: renamed from: h */
    public Task m2222h(C1508h5 c1508h5, String str) {
        lh0.m7225h(str);
        if (c1508h5 == null) {
            c1508h5 = new C1508h5(new C1466g5());
        }
        String str2 = this.f2663i;
        if (str2 != null) {
            c1508h5.f6361w = str2;
        }
        c1508h5.f6362x = 1;
        return new b26(this, str, c1508h5, 0).m11796B(this, this.f2665k, this.f2667m);
    }

    /* JADX INFO: renamed from: i */
    public final void m2223i(String str) {
        lh0.m7225h(str);
        if (str.startsWith("chrome-extension://")) {
            this.f2654A = str;
            return;
        }
        try {
            String host = new URI(str.contains("://") ? str : "http://".concat(str)).getHost();
            lh0.m7228k(host);
            this.f2654A = host;
        } catch (URISyntaxException e) {
            if (Log.isLoggable("FirebaseAuth", 4)) {
                Log.i("FirebaseAuth", "Error parsing URL: '" + str + "', " + e.getMessage());
            }
            this.f2654A = str;
        }
    }

    /* JADX INFO: renamed from: j */
    public void m2224j(String str) {
        lh0.m7225h(str);
        synchronized (this.f2664j) {
            this.f2665k = str;
        }
    }

    /* JADX INFO: renamed from: k */
    public Task m2225k(AbstractC2744rg abstractC2744rg) {
        C1557i5 c1557i5;
        AbstractC2744rg abstractC2744rgMo1403k = abstractC2744rg.mo1403k();
        if (!(abstractC2744rgMo1403k instanceof lq0)) {
            boolean z = abstractC2744rgMo1403k instanceof wa3;
            String str = this.f2665k;
            C0618a c0618a = this.f2655a;
            kx4 kx4Var = this.f2659e;
            if (!z) {
                j01 j01Var = new j01(this);
                kx4Var.getClass();
                u95 u95Var = new u95(abstractC2744rgMo1403k, str, 2);
                u95Var.m11241e(c0618a);
                u95Var.f18865e = j01Var;
                return kx4Var.m6982B(u95Var);
            }
            j01 j01Var2 = new j01(this);
            kx4Var.getClass();
            nc5.m7719a();
            ba5 ba5Var = new ba5((wa3) abstractC2744rgMo1403k, str, 1);
            ba5Var.m11241e(c0618a);
            ba5Var.f18865e = j01Var2;
            return kx4Var.m6982B(ba5Var);
        }
        lq0 lq0Var = (lq0) abstractC2744rgMo1403k;
        String str2 = lq0Var.f10133c;
        if (TextUtils.isEmpty(str2)) {
            String str3 = lq0Var.f10131a;
            String str4 = lq0Var.f10132b;
            lh0.m7228k(str4);
            String str5 = this.f2665k;
            return new k75(this, str3, false, null, str4, str5).m11796B(this, str5, this.f2668n);
        }
        lh0.m7225h(str2);
        bj5 bj5Var = C1557i5.f6963d;
        lh0.m7225h(str2);
        try {
            c1557i5 = new C1557i5(str2);
        } catch (IllegalArgumentException unused) {
            c1557i5 = null;
        }
        if (c1557i5 != null && !TextUtils.equals(this.f2665k, c1557i5.f6966c)) {
            return Tasks.forException(za5.m11906a(new Status(17072, null, null, null)));
        }
        return new k65(this, false, null, lq0Var).m11796B(this, this.f2665k, this.f2667m);
    }

    /* JADX INFO: renamed from: l */
    public void m2226l() {
        m2234y();
        hm5 hm5Var = this.f2677w;
        if (hm5Var != null) {
            fj5 fj5Var = hm5Var.f6715b;
            fj5Var.f5101d.removeCallbacks(fj5Var.f5102e);
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m2227m(String str, int i) {
        lh0.m7225h(str);
        boolean z = false;
        lh0.m7222e("Port number must be in the range 0-65535", i >= 0 && i <= 65535);
        C0618a c0618a = this.f2655a;
        C1478ge c1478ge = xc5.f18903a;
        c0618a.m2200a();
        String str2 = c0618a.f2643c.f18660a;
        C1478ge c1478ge2 = xc5.f18903a;
        synchronized (c1478ge2) {
            c1478ge2.put(str2, new ad5(str, i));
        }
        C1478ge c1478ge3 = xc5.f18904b;
        synchronized (c1478ge3) {
            try {
                if (c1478ge3.containsKey(str2)) {
                    Iterator it = ((List) c1478ge3.get(str2)).iterator();
                    while (it.hasNext()) {
                        sb5 sb5Var = (sb5) ((WeakReference) it.next()).get();
                        if (sb5Var != null) {
                            sb5Var.m9808d();
                            z = true;
                        }
                    }
                    if (!z) {
                        xc5.f18903a.remove(str2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public final Task m2228n(C1508h5 c1508h5, String str) {
        lh0.m7225h(str);
        String str2 = this.f2663i;
        if (str2 != null) {
            if (c1508h5 == null) {
                c1508h5 = new C1508h5(new C1466g5());
            }
            c1508h5.f6361w = str2;
        }
        kx4 kx4Var = this.f2659e;
        kx4Var.getClass();
        da5 da5Var = new da5(c1508h5, str);
        da5Var.m11241e(this.f2655a);
        return kx4Var.m6982B(da5Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [i01, im5] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: o */
    public final Task m2229o(m21 m21Var, AbstractC2744rg abstractC2744rg) {
        lh0.m7228k(m21Var);
        int i = 0;
        if (abstractC2744rg instanceof lq0) {
            return new wy5(this, m21Var, (lq0) abstractC2744rg.mo1403k(), i).m11796B(this, m21Var.mo4875i(), this.f2669o);
        }
        return this.f2659e.m6981A(this.f2655a, m21Var, abstractC2744rg.mo1403k(), null, new i01(this, 0));
    }

    /* JADX INFO: renamed from: p */
    public final Task m2230p(m21 m21Var, boolean z) {
        if (m21Var == null) {
            return Tasks.forException(za5.m11906a(new Status(17495, null, null, null)));
        }
        ue5 ue5Var = ((i95) m21Var).f7078a;
        if (ue5Var.zzg() && !z) {
            return Tasks.forResult(qk5.m9291a(ue5Var.f16940b));
        }
        String str = ue5Var.f16939a;
        i01 i01Var = new i01(this, 1);
        kx4 kx4Var = this.f2659e;
        kx4Var.getClass();
        p95 p95Var = new p95(str, 0);
        p95Var.m11241e(this.f2655a);
        p95Var.f18864d = m21Var;
        p95Var.f18865e = i01Var;
        p95Var.m11242g(i01Var);
        return kx4Var.m6982B(p95Var);
    }

    /* JADX INFO: renamed from: u */
    public final synchronized C0017ab m2231u() {
        return this.f2666l;
    }

    /* JADX INFO: renamed from: w */
    public final Task m2232w(m21 m21Var, AbstractC2744rg abstractC2744rg) {
        C1557i5 c1557i5;
        lh0.m7228k(m21Var);
        AbstractC2744rg abstractC2744rgMo1403k = abstractC2744rg.mo1403k();
        if (abstractC2744rgMo1403k instanceof lq0) {
            lq0 lq0Var = (lq0) abstractC2744rgMo1403k;
            if ("password".equals(lq0Var.mo1402j())) {
                String str = lq0Var.f10131a;
                String str2 = lq0Var.f10132b;
                lh0.m7225h(str2);
                String strMo4875i = m21Var.mo4875i();
                return new k75(this, str, true, m21Var, str2, strMo4875i).m11796B(this, strMo4875i, this.f2668n);
            }
            String str3 = lq0Var.f10133c;
            lh0.m7225h(str3);
            bj5 bj5Var = C1557i5.f6963d;
            lh0.m7225h(str3);
            try {
                c1557i5 = new C1557i5(str3);
            } catch (IllegalArgumentException unused) {
                c1557i5 = null;
            }
            if (c1557i5 != null && !TextUtils.equals(this.f2665k, c1557i5.f6966c)) {
                return Tasks.forException(za5.m11906a(new Status(17072, null, null, null)));
            }
            return new k65(this, true, m21Var, lq0Var).m11796B(this, this.f2665k, this.f2667m);
        }
        boolean z = abstractC2744rgMo1403k instanceof wa3;
        C0618a c0618a = this.f2655a;
        kx4 kx4Var = this.f2659e;
        if (!z) {
            String strMo4875i2 = m21Var.mo4875i();
            i01 i01Var = new i01(this, 0);
            kx4Var.getClass();
            u95 u95Var = new u95(abstractC2744rgMo1403k, strMo4875i2, 1);
            u95Var.m11241e(c0618a);
            u95Var.f18864d = m21Var;
            u95Var.f18865e = i01Var;
            u95Var.m11242g(i01Var);
            return kx4Var.m6982B(u95Var);
        }
        String str4 = this.f2665k;
        i01 i01Var2 = new i01(this, 0);
        kx4Var.getClass();
        nc5.m7719a();
        ba5 ba5Var = new ba5((wa3) abstractC2744rgMo1403k, str4, 0);
        ba5Var.m11241e(c0618a);
        ba5Var.f18864d = m21Var;
        ba5Var.f18865e = i01Var2;
        ba5Var.m11242g(i01Var2);
        return kx4Var.m6982B(ba5Var);
    }

    /* JADX INFO: renamed from: x */
    public final synchronized hm5 m2233x() {
        if (this.f2677w == null) {
            C0618a c0618a = this.f2655a;
            lh0.m7228k(c0618a);
            this.f2677w = new hm5(c0618a);
        }
        return this.f2677w;
    }

    /* JADX INFO: renamed from: y */
    public void m2234y() {
        by3 by3Var = this.f2673s;
        lh0.m7228k(by3Var);
        SharedPreferences sharedPreferences = (SharedPreferences) by3Var.f1865c;
        m21 m21Var = this.f2660f;
        if (m21Var != null) {
            sharedPreferences.edit().remove(n32.m7632h("com.google.firebase.auth.GET_TOKEN_RESPONSE.", ((i95) m21Var).f7079b.f8444a)).apply();
            this.f2660f = null;
        }
        sharedPreferences.edit().remove("com.google.firebase.auth.FIREBASE_USER").apply();
        m2214v(this, null);
        m2212s(this, null);
    }

    /* JADX INFO: renamed from: z */
    public final boolean m2235z() {
        C0618a c0618a = this.f2655a;
        c0618a.m2200a();
        Context context = c0618a.f2641a;
        if (g36.f5599s == null) {
            int iM3058c = de1.f3609b.m3058c(context, 12451000);
            g36.f5599s = Boolean.valueOf(iM3058c == 0 || iM3058c == 2);
        }
        return g36.f5599s.booleanValue();
    }

    public static FirebaseAuth getInstance(C0618a c0618a) {
        h95 h95VarM4453e = h95.m4453e(c0618a);
        lh0.m7228k(h95VarM4453e);
        return h95VarM4453e.m4454d();
    }
}
