package p000;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.os.SystemClock;
import java.util.Collections;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ld2 implements nm1 {
    public static final C2458a Companion = new C2458a(null);

    /* JADX INFO: renamed from: z */
    public static final long f9805z = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: a */
    public final l91 f9806a;

    /* JADX INFO: renamed from: b */
    public final String f9807b;

    /* JADX INFO: renamed from: c */
    public final String f9808c;

    /* JADX INFO: renamed from: d */
    public final Context f9809d;

    /* JADX INFO: renamed from: e */
    public final l91 f9810e;

    /* JADX INFO: renamed from: f */
    public final dd2 f9811f;

    /* JADX INFO: renamed from: g */
    public final String f9812g;

    /* JADX INFO: renamed from: h */
    public final String f9813h;

    /* JADX INFO: renamed from: i */
    public final String f9814i;

    /* JADX INFO: renamed from: j */
    public final String f9815j;

    /* JADX INFO: renamed from: k */
    public final String f9816k;

    /* JADX INFO: renamed from: l */
    public final String f9817l;

    /* JADX INFO: renamed from: m */
    public final String f9818m;

    /* JADX INFO: renamed from: n */
    public final String f9819n;

    /* JADX INFO: renamed from: o */
    public final String f9820o;

    /* JADX INFO: renamed from: p */
    public final String f9821p;

    /* JADX INFO: renamed from: q */
    public final Map f9822q;

    /* JADX INFO: renamed from: r */
    public final bb4 f9823r;

    /* JADX INFO: renamed from: s */
    public final bb4 f9824s;

    /* JADX INFO: renamed from: t */
    public final bb4 f9825t;

    /* JADX INFO: renamed from: u */
    public final bb4 f9826u;

    /* JADX INFO: renamed from: v */
    public final long f9827v;

    /* JADX INFO: renamed from: w */
    public final bb4 f9828w;

    /* JADX INFO: renamed from: x */
    public final bb4 f9829x;

    /* JADX INFO: renamed from: y */
    public final String f9830y;

    /* JADX INFO: renamed from: ld2$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2459b extends o52 implements l91 {
        public C2459b() {
            super(0);
        }

        /* JADX WARN: Code duplicated, block: B:5:0x000e  */
        @Override // p000.l91
        public final Object invoke() {
            String string;
            dd2 dd2Var = ld2.this.f9811f;
            dd2Var.getClass();
            try {
                JSONObject jSONObjectM3051b = dd2Var.m3051b();
                if (jSONObjectM3051b == null) {
                    string = null;
                } else {
                    ed2 ed2Var = new zq2() { // from class: ed2
                        @Override // p000.zq2, p000.p42
                        public final Object get(Object obj) {
                            return ((e60) obj).getAppId();
                        }
                    };
                    if (jSONObjectM3051b.has(ed2Var.getName())) {
                        string = jSONObjectM3051b.getString(ed2Var.getName());
                        if (string.length() == 0) {
                            string = null;
                        }
                    } else {
                        string = null;
                    }
                }
                return string == null ? dd2Var.m3052c(jSONObjectM3051b) : string;
            } catch (Exception e) {
                String str = "Trying resolve the app Id" + e.getMessage();
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, str, null);
                return "00000000-0000-4000-a000-000000000000";
            }
        }
    }

    /* JADX INFO: renamed from: ld2$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2460c extends o52 implements l91 {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ md2 f9832a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2460c(md2 md2Var) {
            super(0);
            this.f9832a = md2Var;
        }

        @Override // p000.l91
        public final Object invoke() {
            String str = this.f9832a.f10515a;
            String strM7632h = n32.m7632h("OneSignal: Crash logs stored at: ", str);
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.INFO, strM7632h, null);
            return str;
        }
    }

    /* JADX INFO: renamed from: ld2$d */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2461d extends o52 implements l91 {
        public C2461d() {
            super(0);
        }

        /* JADX WARN: Code duplicated, block: B:5:0x000f  */
        @Override // p000.l91
        public final Object invoke() {
            JSONObject jSONObject;
            dd2 dd2Var = ld2.this.f9811f;
            dd2Var.getClass();
            boolean z = false;
            try {
                JSONObject jSONObjectM3051b = dd2Var.m3051b();
                if (jSONObjectM3051b == null) {
                    jSONObject = null;
                } else {
                    fd2 fd2Var = fd2.f4954a;
                    if (jSONObjectM3051b.has(fd2Var.getName())) {
                        jSONObject = jSONObjectM3051b.getJSONObject(fd2Var.getName());
                    } else {
                        jSONObject = null;
                    }
                }
                if (jSONObject != null) {
                    gc2.C1476a c1476a = gc2.Companion;
                    String string = jSONObject.has("logLevel") ? jSONObject.getString("logLevel") : null;
                    c1476a.getClass();
                    gc2 gc2VarM4140a = gc2.C1476a.m4140a(string);
                    if ((!jSONObject.has("isEnabled") || jSONObject.optBoolean("isEnabled", true)) && gc2VarM4140a != null && gc2VarM4140a != gc2.NONE) {
                        z = true;
                    }
                }
            } catch (Exception unused) {
            }
            return Boolean.valueOf(z);
        }
    }

    /* JADX INFO: renamed from: ld2$e */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2462e extends o52 implements l91 {
        public C2462e() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            dd2 dd2Var = ld2.this.f9811f;
            dd2Var.getClass();
            try {
                SharedPreferences sharedPreferencesM3050a = dd2Var.m3050a();
                String string = sharedPreferencesM3050a != null ? sharedPreferencesM3050a.getString("MODEL_STORE_identity", null) : null;
                if (string != null && string.length() > 0) {
                    JSONArray jSONArray = new JSONArray(string);
                    if (jSONArray.length() > 0) {
                        JSONObject jSONObject = jSONArray.getJSONObject(0);
                        if (jSONObject.has("onesignal_id")) {
                            String string2 = jSONObject.getString("onesignal_id");
                            string2.getClass();
                            if (string2.length() > 0) {
                                tk1.f16166a.getClass();
                                if (!v74.m10604R0(string2, "local-", false)) {
                                    return string2;
                                }
                            }
                        }
                    }
                }
            } catch (Exception unused) {
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: ld2$f */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2463f extends o52 implements l91 {
        public C2463f() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            dd2 dd2Var = ld2.this.f9811f;
            dd2Var.getClass();
            try {
                JSONObject jSONObjectM3051b = dd2Var.m3051b();
                gd2 gd2Var = new zq2() { // from class: gd2
                    @Override // p000.zq2, p000.p42
                    public final Object get(Object obj) {
                        return ((e60) obj).getPushSubscriptionId();
                    }
                };
                if (jSONObjectM3051b == null || !jSONObjectM3051b.has(gd2Var.getName())) {
                    return null;
                }
                String string = jSONObjectM3051b.getString(gd2Var.getName());
                string.getClass();
                if (string.length() <= 0) {
                    return null;
                }
                tk1.f16166a.getClass();
                if (v74.m10604R0(string, "local-", false)) {
                    return null;
                }
                return string;
            } catch (Exception unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: ld2$g */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2464g extends o52 implements l91 {
        public C2464g() {
            super(0);
        }

        /* JADX WARN: Code duplicated, block: B:6:0x000e  */
        @Override // p000.l91
        public final Object invoke() {
            gc2 gc2VarM4140a;
            JSONObject jSONObject;
            try {
                dd2 dd2Var = ld2.this.f9811f;
                dd2Var.getClass();
                try {
                    JSONObject jSONObjectM3051b = dd2Var.m3051b();
                    if (jSONObjectM3051b == null) {
                        jSONObject = null;
                    } else {
                        fd2 fd2Var = fd2.f4954a;
                        if (jSONObjectM3051b.has(fd2Var.getName())) {
                            jSONObject = jSONObjectM3051b.getJSONObject(fd2Var.getName());
                        } else {
                            jSONObject = null;
                        }
                    }
                    if (jSONObject != null) {
                        gc2.C1476a c1476a = gc2.Companion;
                        String string = jSONObject.has("logLevel") ? jSONObject.getString("logLevel") : null;
                        c1476a.getClass();
                        gc2VarM4140a = gc2.C1476a.m4140a(string);
                    } else {
                        gc2VarM4140a = null;
                    }
                } catch (Exception unused) {
                }
                if (gc2VarM4140a != null) {
                    return gc2VarM4140a.name();
                }
                return null;
            } catch (Exception unused2) {
                return null;
            }
        }
    }

    public ld2(md2 md2Var, l91 l91Var) {
        md2Var.getClass();
        l91Var.getClass();
        this.f9806a = l91Var;
        this.f9807b = md2Var.f10516b;
        this.f9808c = md2Var.f10517c;
        Context context = md2Var.f10518d;
        this.f9809d = context;
        this.f9810e = md2Var.f10519e;
        this.f9811f = new dd2(context);
        this.f9812g = "android";
        o53.f11607a.getClass();
        this.f9813h = o53.m7961a();
        String str = Build.MANUFACTURER;
        str.getClass();
        this.f9814i = str;
        String str2 = Build.MODEL;
        str2.getClass();
        this.f9815j = str2;
        this.f9816k = "Android";
        String str3 = Build.VERSION.RELEASE;
        str3.getClass();
        this.f9817l = str3;
        String str4 = Build.ID;
        str4.getClass();
        this.f9818m = str4;
        this.f9819n = p53.f13168a;
        this.f9820o = p53.f13169b;
        j52.f8187b.getClass();
        this.f9821p = "2.4.10";
        Map mapSingletonMap = Collections.singletonMap("android_api_level", String.valueOf(Build.VERSION.SDK_INT));
        mapSingletonMap.getClass();
        this.f9822q = mapSingletonMap;
        this.f9823r = new bb4(new C2459b());
        this.f9824s = new bb4(new C2462e());
        this.f9825t = new bb4(new C2463f());
        this.f9826u = new bb4(new C2460c(md2Var));
        this.f9827v = 5000L;
        this.f9828w = new bb4(new C2461d());
        this.f9829x = new bb4(new C2464g());
        this.f9830y = "https://api.onesignal.com/";
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0074, code lost:
    
        if (r4.intValue() != 200) goto L43;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String m7182a() {
        /*
            r7 = this;
            java.lang.String r0 = "unknown"
            l91 r1 = r7.f9810e     // Catch: java.lang.Exception -> L79
            java.lang.String r2 = "background"
            java.lang.String r3 = "foreground"
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r1.invoke()     // Catch: java.lang.Exception -> L79
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Exception -> L79
            if (r1 == 0) goto L1b
            boolean r7 = r1.booleanValue()     // Catch: java.lang.Exception -> L79
            if (r7 == 0) goto L78
            r2 = r3
            goto L78
        L1b:
            android.content.Context r7 = r7.f9809d     // Catch: java.lang.Exception -> L79
            if (r7 == 0) goto L79
            java.lang.String r1 = "activity"
            java.lang.Object r7 = r7.getSystemService(r1)     // Catch: java.lang.Exception -> L79
            boolean r1 = r7 instanceof android.app.ActivityManager     // Catch: java.lang.Exception -> L79
            r4 = 0
            if (r1 == 0) goto L2d
            android.app.ActivityManager r7 = (android.app.ActivityManager) r7     // Catch: java.lang.Exception -> L79
            goto L2e
        L2d:
            r7 = r4
        L2e:
            if (r7 == 0) goto L35
            java.util.List r7 = r7.getRunningAppProcesses()     // Catch: java.lang.Exception -> L79
            goto L36
        L35:
            r7 = r4
        L36:
            if (r7 == 0) goto L56
            java.util.Iterator r7 = r7.iterator()     // Catch: java.lang.Exception -> L79
        L3c:
            boolean r1 = r7.hasNext()     // Catch: java.lang.Exception -> L79
            if (r1 == 0) goto L52
            java.lang.Object r1 = r7.next()     // Catch: java.lang.Exception -> L79
            r5 = r1
            android.app.ActivityManager$RunningAppProcessInfo r5 = (android.app.ActivityManager.RunningAppProcessInfo) r5     // Catch: java.lang.Exception -> L79
            int r5 = r5.pid     // Catch: java.lang.Exception -> L79
            int r6 = android.os.Process.myPid()     // Catch: java.lang.Exception -> L79
            if (r5 != r6) goto L3c
            goto L53
        L52:
            r1 = r4
        L53:
            android.app.ActivityManager$RunningAppProcessInfo r1 = (android.app.ActivityManager.RunningAppProcessInfo) r1     // Catch: java.lang.Exception -> L79
            goto L57
        L56:
            r1 = r4
        L57:
            if (r1 == 0) goto L5f
            int r7 = r1.importance     // Catch: java.lang.Exception -> L79
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)     // Catch: java.lang.Exception -> L79
        L5f:
            if (r4 != 0) goto L62
            goto L6b
        L62:
            int r7 = r4.intValue()     // Catch: java.lang.Exception -> L79
            r1 = 100
            if (r7 != r1) goto L6b
            goto L76
        L6b:
            if (r4 != 0) goto L6e
            goto L78
        L6e:
            int r7 = r4.intValue()     // Catch: java.lang.Exception -> L79
            r0 = 200(0xc8, float:2.8E-43)
            if (r7 != r0) goto L78
        L76:
            r0 = r3
            goto L79
        L78:
            r0 = r2
        L79:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.ld2.m7182a():java.lang.String");
    }

    /* JADX INFO: renamed from: ld2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2458a {
        public /* synthetic */ C2458a(si0 si0Var) {
            this();
        }

        private C2458a() {
        }
    }
}
