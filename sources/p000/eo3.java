package p000;

import android.app.job.JobScheduler;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.internal.p012firebaseauthapi.C0535a;
import com.google.android.gms.measurement.internal.AppMeasurementDynamiteService;
import com.google.android.gms.measurement.internal.C0538b;
import com.google.android.gms.measurement.internal.zzw;
import com.google.android.gms.tasks.Task;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.C0618a;
import com.google.firebase.auth.FirebaseAuth;
import io.flutter.plugins.firebase.auth.IdTokenChannelStreamHandler;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collections;
import java.util.EnumMap;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class eo3 implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f4497a;

    /* JADX INFO: renamed from: b */
    public Object f4498b;

    /* JADX INFO: renamed from: c */
    public Object f4499c;

    public eo3(FirebaseAuth firebaseAuth, gq1 gq1Var) {
        this.f4497a = 24;
        this.f4498b = gq1Var;
        Objects.requireNonNull(firebaseAuth);
        this.f4499c = firebaseAuth;
    }

    /* JADX INFO: renamed from: a */
    private final void m3426a() {
        try {
            ((Runnable) this.f4499c).run();
            synchronized (((ExecutorC2514ma) this.f4498b).f10429d) {
                ((ExecutorC2514ma) this.f4498b).m7434a();
            }
        } catch (Throwable th) {
            synchronized (((ExecutorC2514ma) this.f4498b).f10429d) {
                ((ExecutorC2514ma) this.f4498b).m7434a();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m3427b() {
        tx4 tx4Var;
        lg3 lg3Var = ((gb4) this.f4499c).f5749a.f7594f;
        String str = (String) this.f4498b;
        synchronized (lg3Var.f9897A) {
            try {
                by4 by4Var = (by4) lg3Var.f9903f.get(str);
                if (by4Var == null) {
                    by4Var = (by4) lg3Var.f9904v.get(str);
                }
                tx4Var = by4Var != null ? by4Var.f1877d : null;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (tx4Var == null || !tx4Var.m10198b()) {
            return;
        }
        synchronized (((gb4) this.f4499c).f5751c) {
            ((gb4) this.f4499c).f5754f.put(AbstractC2606oe.m8047B(tx4Var), tx4Var);
            ((gb4) this.f4499c).f5755v.add(tx4Var);
            gb4 gb4Var = (gb4) this.f4499c;
            gb4Var.f5756w.m6484l(gb4Var.f5755v);
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m3428c() {
        synchronized (((xb5) ((m75) this.f4499c).f10401b).f18868h) {
            try {
                if (!((xb5) ((m75) this.f4499c).f10401b).f18868h.isEmpty()) {
                    ((cc5) this.f4498b).mo1920c((za3) ((xb5) ((m75) this.f4499c).f10401b).f18868h.get(0));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:102:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:103:0x02b7 A[Catch: NotFoundException -> 0x02bc, TRY_LEAVE, TryCatch #5 {NotFoundException -> 0x02bc, blocks: (B:100:0x02a5, B:103:0x02b7), top: B:297:0x02a5 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x02cd  */
    /* JADX WARN: Code duplicated, block: B:111:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:112:0x02de  */
    /* JADX WARN: Code duplicated, block: B:115:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:118:0x02fc A[EDGE_INSN: B:118:0x02fc->B:119:0x02fe BREAK  A[LOOP:0: B:113:0x02e2->B:303:?]] */
    /* JADX WARN: Code duplicated, block: B:120:0x0300  */
    /* JADX WARN: Code duplicated, block: B:121:0x0307  */
    /* JADX WARN: Code duplicated, block: B:124:0x0324  */
    /* JADX WARN: Code duplicated, block: B:126:0x0370  */
    /* JADX WARN: Code duplicated, block: B:127:0x0379  */
    /* JADX WARN: Code duplicated, block: B:130:0x039b  */
    /* JADX WARN: Code duplicated, block: B:133:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:134:0x03da  */
    /* JADX WARN: Code duplicated, block: B:137:0x03df  */
    /* JADX WARN: Code duplicated, block: B:140:0x03eb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:141:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:142:0x03ee A[PHI: r12
  0x03ee: PHI (r12v18 boolean) = (r12v10 boolean), (r12v9 boolean) binds: [B:141:0x03ed, B:138:0x03e8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:144:0x041a  */
    /* JADX WARN: Code duplicated, block: B:147:0x0458 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:148:0x045a  */
    /* JADX WARN: Code duplicated, block: B:152:0x047c  */
    /* JADX WARN: Code duplicated, block: B:153:0x048f A[PHI: r25 r26 r27
  0x048f: PHI (r25v2 gu5) = (r25v0 gu5), (r25v3 gu5) binds: [B:151:0x047a, B:149:0x045d] A[DONT_GENERATE, DONT_INLINE]
  0x048f: PHI (r26v2 zr5) = (r26v0 zr5), (r26v3 zr5) binds: [B:151:0x047a, B:149:0x045d] A[DONT_GENERATE, DONT_INLINE]
  0x048f: PHI (r27v2 j46) = (r27v0 j46), (r27v3 j46) binds: [B:151:0x047a, B:149:0x045d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:155:0x049d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:166:0x04bf  */
    /* JADX WARN: Code duplicated, block: B:167:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:170:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:173:0x0501  */
    /* JADX WARN: Code duplicated, block: B:176:0x0520  */
    /* JADX WARN: Code duplicated, block: B:178:0x052e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:184:0x054b  */
    /* JADX WARN: Code duplicated, block: B:186:0x0551  */
    /* JADX WARN: Code duplicated, block: B:188:0x056f  */
    /* JADX WARN: Code duplicated, block: B:192:0x059e  */
    /* JADX WARN: Code duplicated, block: B:195:0x05b8  */
    /* JADX WARN: Code duplicated, block: B:200:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:202:0x05d9  */
    /* JADX WARN: Code duplicated, block: B:204:0x05e3  */
    /* JADX WARN: Code duplicated, block: B:205:0x05ee  */
    /* JADX WARN: Code duplicated, block: B:208:0x05f8  */
    /* JADX WARN: Code duplicated, block: B:211:0x060e  */
    /* JADX WARN: Code duplicated, block: B:215:0x061a  */
    /* JADX WARN: Code duplicated, block: B:218:0x0628  */
    /* JADX WARN: Code duplicated, block: B:221:0x063c  */
    /* JADX WARN: Code duplicated, block: B:222:0x0641  */
    /* JADX WARN: Code duplicated, block: B:224:0x0653  */
    /* JADX WARN: Code duplicated, block: B:226:0x0673 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:237:0x06e9  */
    /* JADX WARN: Code duplicated, block: B:239:0x0705  */
    /* JADX WARN: Code duplicated, block: B:242:0x0711  */
    /* JADX WARN: Code duplicated, block: B:251:0x075b  */
    /* JADX WARN: Code duplicated, block: B:253:0x0763  */
    /* JADX WARN: Code duplicated, block: B:254:0x0765  */
    /* JADX WARN: Code duplicated, block: B:256:0x076d  */
    /* JADX WARN: Code duplicated, block: B:260:0x077a  */
    /* JADX WARN: Code duplicated, block: B:264:0x07af  */
    /* JADX WARN: Code duplicated, block: B:266:0x07ba  */
    /* JADX WARN: Code duplicated, block: B:267:0x07bc  */
    /* JADX WARN: Code duplicated, block: B:269:0x07bf  */
    /* JADX WARN: Code duplicated, block: B:271:0x07f0  */
    /* JADX WARN: Code duplicated, block: B:274:0x0806  */
    /* JADX WARN: Code duplicated, block: B:278:0x081a  */
    /* JADX WARN: Code duplicated, block: B:297:0x02a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x02fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:43:0x0179 A[Catch: NameNotFoundException -> 0x0198, TryCatch #1 {NameNotFoundException -> 0x0198, blocks: (B:41:0x016e, B:43:0x0179, B:45:0x0185), top: B:289:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:45:0x0185 A[Catch: NameNotFoundException -> 0x0198, TRY_LEAVE, TryCatch #1 {NameNotFoundException -> 0x0198, blocks: (B:41:0x016e, B:43:0x0179, B:45:0x0185), top: B:289:0x016e }] */
    /* JADX WARN: Code duplicated, block: B:47:0x018a  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:58:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:62:0x01cb  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:70:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:71:0x0200  */
    /* JADX WARN: Code duplicated, block: B:72:0x020b  */
    /* JADX WARN: Code duplicated, block: B:73:0x0216  */
    /* JADX WARN: Code duplicated, block: B:74:0x0221  */
    /* JADX WARN: Code duplicated, block: B:75:0x022c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0240  */
    /* JADX WARN: Code duplicated, block: B:80:0x0241 A[Catch: IllegalStateException -> 0x0263, TryCatch #4 {IllegalStateException -> 0x0263, blocks: (B:77:0x0238, B:81:0x0247, B:85:0x024f, B:87:0x0253, B:80:0x0241), top: B:295:0x0238 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x024d  */
    /* JADX WARN: Code duplicated, block: B:84:0x024e  */
    /* JADX WARN: Code duplicated, block: B:87:0x0253 A[Catch: IllegalStateException -> 0x0263, TRY_LEAVE, TryCatch #4 {IllegalStateException -> 0x0263, blocks: (B:77:0x0238, B:81:0x0247, B:85:0x024f, B:87:0x0253, B:80:0x0241), top: B:295:0x0238 }] */
    /* JADX WARN: Code duplicated, block: B:93:0x0286  */
    /* JADX WARN: Code duplicated, block: B:95:0x0294  */
    /* JADX WARN: Code duplicated, block: B:98:0x029b  */
    /* JADX WARN: Type inference failed for: r0v55, types: [ux5] */
    /* JADX INFO: renamed from: d */
    private final void m3429d() {
        String string;
        String str;
        PackageInfo packageInfo;
        CharSequence applicationLabel;
        int i;
        String str2;
        int iM4326g;
        gu5 gu5Var;
        Bundle bundleM3631a0;
        Integer numValueOf;
        String[] stringArray;
        List listAsList;
        ly5 ly5Var;
        zr5 zr5Var;
        zr5 zr5Var2;
        zr5 zr5Var3;
        zr5 zr5Var4;
        String strM6579U;
        int i2;
        AtomicInteger atomicInteger;
        long j;
        final zx5 zx5Var;
        int iM7352T;
        boolean zM3630Z;
        boolean z;
        u11 u11Var;
        vv5 vv5VarM1643V;
        pv5 pv5VarM3635e0;
        pv5 pv5VarM3635e1;
        tv5 tv5Var;
        pv5 pv5Var;
        gu5 gu5Var2;
        zr5 zr5Var5;
        j46 j46Var;
        vv5 vv5Var;
        vv5 vv5Var2;
        gu5 gu5Var3;
        pv5 pv5VarM3635e2;
        pv5 pv5VarM3635e3;
        Boolean boolM3632b0;
        ws5 ws5Var;
        v45 v45Var;
        gu5 gu5Var4;
        j46 j46Var2;
        u11 u11Var2;
        cs5 cs5Var;
        boolean zM4325f;
        SharedPreferences sharedPreferences;
        boolean zContains;
        boolean zIsEmpty;
        boolean z2;
        long jMax;
        zr5 zr5Var6;
        Context context;
        boolean z3;
        Iterator it;
        String str3;
        j46 j46Var3;
        String strM10781v;
        Bundle bundle;
        gu5 gu5Var5 = (gu5) this.f4499c;
        cw5 cw5Var = (cw5) this.f4498b;
        au5 au5Var = gu5Var5.f6171v;
        cs5 cs5Var2 = gu5Var5.f6170f;
        bt5 bt5Var = gu5Var5.f6169e;
        j46 j46Var4 = gu5Var5.f6173x;
        gu5.m4323m(au5Var);
        au5Var.mo1242N();
        fh5 fh5Var = gu5Var5.f6168d;
        ((gu5) fh5Var.f19021a).getClass();
        jk5 jk5Var = new jk5(gu5Var5);
        jk5Var.m7309R();
        gu5Var5.f6152H = jk5Var;
        qn5 qn5Var = cw5Var.f3298d;
        String str4 = "";
        jr5 jr5Var = new jr5(gu5Var5, cw5Var.f3297c, qn5Var == null ? 0L : qn5Var.f14273a, (qn5Var == null || (bundle = qn5Var.f14276d) == null) ? "" : bundle.getString("runtime_google_app_id", ""));
        jr5Var.m11057Q();
        gu5Var5.f6153I = jr5Var;
        pr5 pr5Var = new pr5(gu5Var5);
        pr5Var.m11057Q();
        gu5Var5.f6150F = pr5Var;
        a16 a16Var = new a16(gu5Var5);
        a16Var.m11057Q();
        gu5Var5.f6151G = a16Var;
        boolean z4 = j46Var4.f10211b;
        gu5 gu5Var6 = (gu5) j46Var4.f19021a;
        if (z4) {
            C0522cg.m1953m("Can't initialize twice");
            return;
        }
        j46Var4.mo1242N();
        SecureRandom secureRandom = new SecureRandom();
        long jNextLong = secureRandom.nextLong();
        if (jNextLong == 0) {
            jNextLong = secureRandom.nextLong();
            if (jNextLong == 0) {
                cs5 cs5Var3 = ((gu5) j46Var4.f19021a).f6170f;
                gu5.m4323m(cs5Var3);
                cs5Var3.f3251x.m12035a("Utils falling back to Random for random id");
            }
        }
        j46Var4.f8161d.set(jNextLong);
        gu5Var6.f6162R.incrementAndGet();
        j46Var4.f10211b = true;
        if (bt5Var.f10211b) {
            C0522cg.m1953m("Can't initialize twice");
            return;
        }
        SharedPreferences sharedPreferences2 = ((gu5) bt5Var.f19021a).f6165a.getSharedPreferences("com.google.android.gms.measurement.prefs", 0);
        bt5Var.f1744c = sharedPreferences2;
        boolean z5 = sharedPreferences2.getBoolean("has_been_opened", false);
        bt5Var.f1736G = z5;
        if (!z5) {
            SharedPreferences.Editor editorEdit = bt5Var.f1744c.edit();
            editorEdit.putBoolean("has_been_opened", true);
            editorEdit.apply();
        }
        bt5Var.f1746e = new ys5(bt5Var, Math.max(0L, ((Long) tq5.f16398d.m9898a(null)).longValue()));
        ((gu5) bt5Var.f19021a).f6162R.incrementAndGet();
        bt5Var.f10211b = true;
        jr5 jr5Var2 = gu5Var5.f6153I;
        if (jr5Var2.f18511b) {
            C0522cg.m1953m("Can't initialize twice");
            return;
        }
        gu5 gu5Var7 = (gu5) jr5Var2.f19021a;
        cs5 cs5Var4 = gu5Var7.f6170f;
        cs5 cs5Var5 = gu5Var7.f6170f;
        gu5.m4323m(cs5Var4);
        cs5Var4.f3244C.m12037c(Long.valueOf(jr5Var2.f8658y), Long.valueOf(jr5Var2.f8657x), "sdkVersion bundled with app, dynamiteVersion");
        Context context2 = gu5Var7.f6165a;
        String packageName = context2.getPackageName();
        PackageManager packageManager = context2.getPackageManager();
        String str5 = "Unknown";
        String installerPackageName = "unknown";
        try {
            if (packageManager != null) {
                try {
                    installerPackageName = packageManager.getInstallerPackageName(packageName);
                } catch (IllegalArgumentException unused) {
                    gu5.m4323m(cs5Var5);
                    cs5Var5.f3248f.m12036b(cs5.m2778W(packageName), "Error retrieving app installer package name. appId");
                }
                String str6 = installerPackageName;
                try {
                    if (str6 != null) {
                        if ("com.android.vending".equals(str6)) {
                            installerPackageName = "";
                        }
                        packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
                        if (packageInfo != null) {
                            applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                            if (TextUtils.isEmpty(applicationLabel)) {
                                string = "Unknown";
                            } else {
                                string = applicationLabel.toString();
                            }
                            try {
                                str = packageInfo.versionName;
                                try {
                                    i = packageInfo.versionCode;
                                    jr5Var = jr5Var;
                                    str2 = installerPackageName;
                                } catch (PackageManager.NameNotFoundException unused2) {
                                    str5 = str;
                                    gu5.m4323m(cs5Var5);
                                    cs5Var5.f3248f.m12037c(cs5.m2778W(packageName), string, "Error retrieving package info. appId, appName");
                                    str = str5;
                                    str2 = installerPackageName;
                                    i = Integer.MIN_VALUE;
                                }
                            } catch (PackageManager.NameNotFoundException unused3) {
                            }
                        }
                        jr5Var2.f8651c = packageName;
                        jr5Var2.f8654f = str2;
                        jr5Var2.f8652d = str;
                        jr5Var2.f8653e = i;
                        jr5Var2.f8655v = string;
                        jr5Var2.f8656w = 0L;
                        iM4326g = gu5Var7.m4326g();
                        if (iM4326g == 0) {
                            gu5.m4323m(cs5Var5);
                            cs5Var5.f3244C.m12035a("App measurement collection enabled");
                        } else if (iM4326g == 1) {
                            gu5.m4323m(cs5Var5);
                            cs5Var5.f3242A.m12035a("App measurement deactivated via the manifest");
                        } else if (iM4326g == 3) {
                            gu5.m4323m(cs5Var5);
                            cs5Var5.f3242A.m12035a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                        } else if (iM4326g == 4) {
                            gu5.m4323m(cs5Var5);
                            cs5Var5.f3242A.m12035a("App measurement disabled via the manifest");
                        } else if (iM4326g == 6) {
                            gu5.m4323m(cs5Var5);
                            cs5Var5.f3253z.m12035a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                        } else if (iM4326g == 7) {
                            gu5.m4323m(cs5Var5);
                            cs5Var5.f3242A.m12035a("App measurement disabled via the global data collection setting");
                        } else if (iM4326g != 8) {
                            gu5.m4323m(cs5Var5);
                            cs5Var5.f3242A.m12035a("App measurement disabled");
                            gu5.m4323m(cs5Var5);
                            cs5Var5.f3249v.m12035a("Invalid scion state in identity");
                        } else {
                            gu5.m4323m(cs5Var5);
                            cs5Var5.f3242A.m12035a("App measurement disabled due to denied storage consent");
                        }
                        jr5Var2.f8647D = "";
                        strM10781v = jr5Var2.f8645B;
                        if (TextUtils.isEmpty(strM10781v)) {
                            strM10781v = vx5.m10781v(context2, gu5Var7.f6149E);
                        }
                        if (!TextUtils.isEmpty(strM10781v)) {
                            str4 = strM10781v;
                        }
                        jr5Var2.f8647D = str4;
                        if (iM4326g == 0) {
                            gu5.m4323m(cs5Var5);
                            cs5Var5.f3244C.m12037c(jr5Var2.f8651c, jr5Var2.f8647D, "App measurement enabled for app package, google app id");
                        }
                        jr5Var2.f8659z = null;
                        fh5 fh5Var2 = gu5Var7.f6168d;
                        gu5Var = (gu5) fh5Var2.f19021a;
                        lh0.m7225h("analytics.safelisted_events");
                        bundleM3631a0 = fh5Var2.m3631a0();
                        if (bundleM3631a0 != null) {
                            if (bundleM3631a0.containsKey("analytics.safelisted_events")) {
                                numValueOf = Integer.valueOf(bundleM3631a0.getInt("analytics.safelisted_events"));
                            }
                            if (numValueOf != null) {
                                try {
                                    stringArray = gu5Var.f6165a.getResources().getStringArray(numValueOf.intValue());
                                    if (stringArray == null) {
                                        listAsList = null;
                                    } else {
                                        listAsList = Arrays.asList(stringArray);
                                    }
                                } catch (Resources.NotFoundException e) {
                                    cs5 cs5Var6 = gu5Var.f6170f;
                                    gu5.m4323m(cs5Var6);
                                    cs5Var6.f3248f.m12036b(e, "Failed to load string array from metadata: resource not found");
                                }
                            } else {
                                listAsList = null;
                            }
                            if (listAsList != null) {
                                jr5Var2.f8659z = listAsList;
                                break;
                            }
                            if (listAsList.isEmpty()) {
                                it = listAsList.iterator();
                                do {
                                    if (it.hasNext()) {
                                        jr5Var2.f8659z = listAsList;
                                        break;
                                    } else {
                                        str3 = (String) it.next();
                                        j46Var3 = gu5Var7.f6173x;
                                        gu5.m4321k(j46Var3);
                                    }
                                } while (j46Var3.m6280T0("safelisted event", str3));
                            } else {
                                gu5.m4323m(cs5Var5);
                                cs5Var5.f3253z.m12035a("Safelisted event list is empty. Ignoring");
                            }
                            if (packageManager != null) {
                                jr5Var2.f8646C = rx1.m9693f(context2) ? 1 : 0;
                            } else {
                                jr5Var2.f8646C = 0;
                            }
                            ((gu5) jr5Var2.f19021a).f6162R.incrementAndGet();
                            jr5Var2.f18511b = true;
                            ly5Var = new ly5(gu5Var5);
                            ly5Var.m11057Q();
                            gu5Var5.f6154J = ly5Var;
                            if (!ly5Var.f18511b) {
                                C0522cg.m1953m("Can't initialize twice");
                                return;
                            }
                            ly5Var.f10274c = (JobScheduler) ((gu5) ly5Var.f19021a).f6165a.getSystemService("jobscheduler");
                            ((gu5) ly5Var.f19021a).f6162R.incrementAndGet();
                            ly5Var.f18511b = true;
                            gu5.m4323m(cs5Var2);
                            zr5Var = cs5Var2.f3243B;
                            zr5Var2 = cs5Var2.f3242A;
                            zr5Var3 = cs5Var2.f3244C;
                            zr5Var4 = cs5Var2.f3248f;
                            fh5Var.m3625U();
                            zr5Var2.m12036b(161000L, "App measurement initialized, version");
                            gu5.m4323m(cs5Var2);
                            zr5Var2.m12035a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                            strM6579U = jr5Var.m6579U();
                            if (j46Var4.m6304u0(strM6579U, fh5Var.f5057c)) {
                                gu5.m4323m(cs5Var2);
                                zr5Var2.m12035a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                            } else {
                                gu5.m4323m(cs5Var2);
                                zr5Var2.m12035a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strM6579U)));
                            }
                            gu5.m4323m(cs5Var2);
                            zr5Var.m12035a("Debug-level message logging enabled");
                            i2 = gu5Var5.f6160P;
                            atomicInteger = gu5Var5.f6162R;
                            if (i2 != atomicInteger.get()) {
                                gu5.m4323m(cs5Var2);
                                zr5Var4.m12037c(Integer.valueOf(gu5Var5.f6160P), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                            }
                            gu5Var5.f6155K = true;
                            j = gu5Var5.f6163S;
                            zx5Var = gu5Var5.f6146B;
                            au5 au5Var2 = gu5Var5.f6171v;
                            gu5.m4323m(au5Var2);
                            au5Var2.mo1242N();
                            gu5.m4320j(gu5Var5.f6154J);
                            iM7352T = gu5Var5.f6154J.m7352T();
                            ze5.m11973a();
                            zM3630Z = fh5Var.m3630Z(null, tq5.f16368P0);
                            if (iM7352T == 2) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (zM3630Z) {
                                j46Var4.mo1242N();
                                if (j46Var4.m6300m0() == 1) {
                                    j46Var4.mo1242N();
                                    IntentFilter intentFilter = new IntentFilter();
                                    intentFilter.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                    intentFilter.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                    z3 = z;
                                    ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter);
                                    cs5 cs5Var7 = gu5Var6.f6170f;
                                    gu5.m4323m(cs5Var7);
                                    cs5Var7.f3243B.m12035a("Registered app receiver");
                                    if (z3) {
                                        gu5.m4320j(gu5Var5.f6154J);
                                        gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
                                    }
                                } else if (z) {
                                    z = true;
                                    j46Var4.mo1242N();
                                    IntentFilter intentFilter2 = new IntentFilter();
                                    intentFilter2.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                    intentFilter2.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                    z3 = z;
                                    ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter2);
                                    cs5 cs5Var8 = gu5Var6.f6170f;
                                    gu5.m4323m(cs5Var8);
                                    cs5Var8.f3243B.m12035a("Registered app receiver");
                                    if (z3) {
                                        gu5.m4320j(gu5Var5.f6154J);
                                        gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
                                    }
                                }
                            } else if (z) {
                                z = true;
                                j46Var4.mo1242N();
                                IntentFilter intentFilter3 = new IntentFilter();
                                intentFilter3.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                intentFilter3.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                z3 = z;
                                ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter3);
                                cs5 cs5Var9 = gu5Var6.f6170f;
                                gu5.m4323m(cs5Var9);
                                cs5Var9.f3243B.m12035a("Registered app receiver");
                                if (z3) {
                                    gu5.m4320j(gu5Var5.f6154J);
                                    gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
                                }
                            }
                            u11Var = bt5Var.f1748v;
                            vv5VarM1643V = bt5Var.m1643V();
                            int i3 = vv5VarM1643V.f17898b;
                            pv5VarM3635e0 = fh5Var.m3635e0("google_analytics_default_allow_ad_storage", false);
                            pv5VarM3635e1 = fh5Var.m3635e0("google_analytics_default_allow_analytics_storage", false);
                            tv5Var = tv5.ANALYTICS_STORAGE;
                            pv5Var = pv5.UNINITIALIZED;
                            if (pv5VarM3635e0 == pv5Var || pv5VarM3635e1 != pv5Var) {
                                gu5Var2 = gu5Var5;
                                zr5Var5 = zr5Var4;
                                j46Var = j46Var4;
                                if (vv5.m10743l(-10, bt5Var.m1640S().getInt("consent_source", 100))) {
                                    EnumMap enumMap = new EnumMap(tv5.class);
                                    enumMap.put(tv5.AD_STORAGE, pv5VarM3635e0);
                                    enumMap.put(tv5Var, pv5VarM3635e1);
                                    vv5Var = new vv5(enumMap, -10);
                                }
                                if (vv5Var != null) {
                                    gu5.m4322l(zx5Var);
                                    zx5Var.m12113k0(vv5Var, true);
                                    vv5Var2 = vv5Var;
                                } else {
                                    vv5Var2 = vv5VarM1643V;
                                }
                                gu5.m4322l(zx5Var);
                                gu5Var3 = (gu5) zx5Var.f19021a;
                                zx5Var.m12117o0(vv5Var2);
                                bt5Var.mo1242N();
                                int i4 = ik5.m4953b(bt5Var.m1640S().getString("dma_consent_settings", null)).f7282a;
                                pv5VarM3635e2 = fh5Var.m3635e0("google_analytics_default_allow_ad_personalization_signals", true);
                                if (pv5VarM3635e2 != pv5Var) {
                                    gu5.m4323m(cs5Var2);
                                    zr5Var3.m12036b(pv5VarM3635e2, "Default ad personalization consent from Manifest");
                                }
                                pv5VarM3635e3 = fh5Var.m3635e0("google_analytics_default_allow_ad_user_data", true);
                                if (pv5VarM3635e3 == pv5Var && vv5.m10743l(-10, i4)) {
                                    gu5.m4322l(zx5Var);
                                    EnumMap enumMap2 = new EnumMap(tv5.class);
                                    enumMap2.put(tv5.AD_USER_DATA, pv5VarM3635e3);
                                    zx5Var.m12112j0(new ik5(enumMap2, -10, (Boolean) null, (String) null), true);
                                } else if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V()) && (i4 == 0 || i4 == 30)) {
                                    gu5.m4322l(zx5Var);
                                    zx5Var.m12112j0(new ik5((Boolean) null, -10, (Boolean) null, (String) null), true);
                                }
                                boolM3632b0 = fh5Var.m3632b0("google_analytics_tcf_data_enabled");
                                if (boolM3632b0 != null || boolM3632b0.booleanValue()) {
                                    gu5.m4323m(cs5Var2);
                                    zr5Var.m12035a("TCF client enabled.");
                                    gu5.m4322l(zx5Var);
                                    zx5Var.mo1242N();
                                    cs5 cs5Var10 = gu5Var3.f6170f;
                                    gu5.m4323m(cs5Var10);
                                    cs5Var10.f3243B.m12035a("Register tcfPrefChangeListener.");
                                    if (zx5Var.f20820I == null) {
                                        zx5Var.f20821J = new fw5(zx5Var, gu5Var3, 2);
                                        zx5Var.f20820I = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: ux5
                                            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str7) {
                                                zx5 zx5Var2 = zx5Var;
                                                zx5Var2.getClass();
                                                if (Objects.equals(str7, "IABTCF_TCString") || Objects.equals(str7, "IABTCF_gdprApplies") || Objects.equals(str7, "IABTCF_EnableAdvertiserConsentMode")) {
                                                    cs5 cs5Var11 = ((gu5) zx5Var2.f19021a).f6170f;
                                                    gu5.m4323m(cs5Var11);
                                                    cs5Var11.f3244C.m12035a("IABTCF_TCString change picked up in listener.");
                                                    fw5 fw5Var = zx5Var2.f20821J;
                                                    lh0.m7228k(fw5Var);
                                                    fw5Var.m11325b(500L);
                                                }
                                            }
                                        };
                                    }
                                    bt5 bt5Var2 = gu5Var3.f6169e;
                                    gu5.m4321k(bt5Var2);
                                    bt5Var2.m1641T().registerOnSharedPreferenceChangeListener(zx5Var.f20820I);
                                    gu5.m4322l(zx5Var);
                                    zx5Var.m12097U();
                                }
                                ws5Var = bt5Var.f1747f;
                                if (ws5Var.m11090a() == 0) {
                                    gu5.m4323m(cs5Var2);
                                    zr5Var3.m12036b(Long.valueOf(j), "Persisting first open");
                                    ws5Var.m11091b(j);
                                }
                                gu5.m4322l(zx5Var);
                                v45Var = zx5Var.f20817F;
                                if (v45Var.m10580i() && v45Var.m10579h()) {
                                    bt5 bt5Var3 = ((gu5) v45Var.f17465b).f6169e;
                                    gu5.m4321k(bt5Var3);
                                    bt5Var3.f1741L.m10238j(null);
                                }
                                if (gu5Var2.m4327h()) {
                                    gu5Var4 = gu5Var2;
                                    j46Var2 = j46Var;
                                    if (TextUtils.isEmpty(gu5Var4.m4333r().m6580V())) {
                                        u11Var2 = u11Var;
                                    } else {
                                        String strM6580V = gu5Var4.m4333r().m6580V();
                                        bt5Var.mo1242N();
                                        String string2 = bt5Var.m1640S().getString("gmp_app_id", null);
                                        zIsEmpty = TextUtils.isEmpty(strM6580V);
                                        boolean zIsEmpty2 = TextUtils.isEmpty(string2);
                                        if (!zIsEmpty || zIsEmpty2) {
                                            u11Var2 = u11Var;
                                        } else {
                                            lh0.m7228k(strM6580V);
                                            if (strM6580V.equals(string2)) {
                                                u11Var2 = u11Var;
                                            } else {
                                                gu5.m4323m(cs5Var2);
                                                zr5Var2.m12035a("Rechecking which service to use due to a GMP App Id change");
                                                bt5Var.mo1242N();
                                                bt5Var.mo1242N();
                                                Boolean boolValueOf = bt5Var.m1640S().contains("measurement_enabled") ? Boolean.valueOf(bt5Var.m1640S().getBoolean("measurement_enabled", true)) : null;
                                                SharedPreferences.Editor editorEdit2 = bt5Var.m1640S().edit();
                                                editorEdit2.clear();
                                                editorEdit2.apply();
                                                if (boolValueOf != null) {
                                                    bt5Var.mo1242N();
                                                    SharedPreferences.Editor editorEdit3 = bt5Var.m1640S().edit();
                                                    editorEdit3.putBoolean("measurement_enabled", boolValueOf.booleanValue());
                                                    editorEdit3.apply();
                                                }
                                                gu5Var4.m4330o().m8933S();
                                                gu5Var4.f6151G.m98W();
                                                gu5Var4.f6151G.m96U();
                                                ws5Var.m11091b(j);
                                                u11Var2 = u11Var;
                                                u11Var2.m10238j(null);
                                            }
                                        }
                                        String strM6580V2 = gu5Var4.m4333r().m6580V();
                                        bt5Var.mo1242N();
                                        SharedPreferences.Editor editorEdit4 = bt5Var.m1640S().edit();
                                        editorEdit4.putString("gmp_app_id", strM6580V2);
                                        editorEdit4.apply();
                                    }
                                    if (!bt5Var.m1643V().m10746i(tv5Var)) {
                                        u11Var2.m10238j(null);
                                    }
                                    gu5.m4322l(zx5Var);
                                    zx5Var.f20827v.set(u11Var2.m10237i());
                                    try {
                                        gu5Var6.f6165a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                    } catch (ClassNotFoundException unused4) {
                                        u11 u11Var3 = bt5Var.f1740K;
                                        if (!TextUtils.isEmpty(u11Var3.m10237i())) {
                                            gu5.m4323m(cs5Var2);
                                            cs5Var = cs5Var2;
                                            cs5Var.f3251x.m12035a("Remote config removed with active feature rollouts");
                                            u11Var3.m10238j(null);
                                        }
                                        if (!TextUtils.isEmpty(gu5Var4.m4333r().m6580V())) {
                                            zM4325f = gu5Var4.m4325f();
                                            sharedPreferences = bt5Var.f1744c;
                                            if (sharedPreferences == null) {
                                                zContains = false;
                                            } else {
                                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                                            }
                                            if (!zContains) {
                                                bt5Var.m1644W(!zM4325f);
                                            }
                                            if (zM4325f) {
                                                gu5.m4322l(zx5Var);
                                                zx5Var.m12103a0();
                                            }
                                            f26 f26Var = gu5Var4.f6172w;
                                            gu5.m4322l(f26Var);
                                            f26Var.f4750e.m10574b();
                                            gu5Var4.m4331p().m94S(new AtomicReference());
                                            gu5Var4.m4331p().m95T(bt5Var.f1743N.m1703t());
                                        }
                                        ze5.m11973a();
                                        if (fh5Var.m3630Z(null, tq5.f16368P0)) {
                                            j46Var2.mo1242N();
                                            if (j46Var2.m6300m0() == 1) {
                                                z2 = true;
                                            } else {
                                                z2 = false;
                                            }
                                            if (z2) {
                                                long jIntValue = ((Integer) tq5.f16444w0.m9898a(null)).intValue();
                                                long jNextInt = new Random().nextInt(5000);
                                                gu5Var4.f6175z.getClass();
                                                jMax = Math.max(500L, ((jIntValue * 1000) + jNextInt) - SystemClock.elapsedRealtime());
                                                if (jMax > 500) {
                                                    gu5.m4323m(cs5Var);
                                                    zr5Var3.m12036b(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                                }
                                                gu5.m4322l(zx5Var);
                                                zx5Var.mo1242N();
                                                if (zx5Var.f20812A == null) {
                                                    zx5Var.f20812A = new fw5(zx5Var, gu5Var3, 0);
                                                }
                                                zx5Var.f20812A.m11325b(jMax);
                                            }
                                        }
                                        bt5Var.f1733D.m10124b(true);
                                    }
                                    cs5Var = cs5Var2;
                                    if (!TextUtils.isEmpty(gu5Var4.m4333r().m6580V())) {
                                        zM4325f = gu5Var4.m4325f();
                                        sharedPreferences = bt5Var.f1744c;
                                        if (sharedPreferences == null) {
                                            zContains = false;
                                        } else {
                                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                                        }
                                        if (!zContains && !fh5Var.m3633c0()) {
                                            bt5Var.m1644W(!zM4325f);
                                        }
                                        if (zM4325f) {
                                            gu5.m4322l(zx5Var);
                                            zx5Var.m12103a0();
                                        }
                                        f26 f26Var2 = gu5Var4.f6172w;
                                        gu5.m4322l(f26Var2);
                                        f26Var2.f4750e.m10574b();
                                        gu5Var4.m4331p().m94S(new AtomicReference());
                                        gu5Var4.m4331p().m95T(bt5Var.f1743N.m1703t());
                                    }
                                } else {
                                    if (gu5Var2.m4325f()) {
                                        j46Var2 = j46Var;
                                        if (j46Var2.m6303s0("android.permission.INTERNET")) {
                                            zr5Var6 = zr5Var5;
                                        } else {
                                            gu5.m4323m(cs5Var2);
                                            zr5Var6 = zr5Var5;
                                            zr5Var6.m12035a("App is missing INTERNET permission");
                                        }
                                        if (!j46Var2.m6303s0("android.permission.ACCESS_NETWORK_STATE")) {
                                            gu5.m4323m(cs5Var2);
                                            zr5Var6.m12035a("App is missing ACCESS_NETWORK_STATE permission");
                                        }
                                        gu5Var4 = gu5Var2;
                                        context = gu5Var4.f6165a;
                                        if (!cy4.m2831a(context).m11533c() && !fh5Var.m3622R()) {
                                            if (!j46.m6248K0(context)) {
                                                gu5.m4323m(cs5Var2);
                                                zr5Var6.m12035a("AppMeasurementReceiver not registered/enabled");
                                            }
                                            if (!j46.m6257j0(context)) {
                                                gu5.m4323m(cs5Var2);
                                                zr5Var6.m12035a("AppMeasurementService not registered/enabled");
                                            }
                                        }
                                        gu5.m4323m(cs5Var2);
                                        zr5Var6.m12035a("Uploading is not possible. App measurement disabled");
                                    } else {
                                        gu5Var4 = gu5Var2;
                                        j46Var2 = j46Var;
                                    }
                                    cs5Var = cs5Var2;
                                }
                                ze5.m11973a();
                                if (fh5Var.m3630Z(null, tq5.f16368P0)) {
                                    j46Var2.mo1242N();
                                    if (j46Var2.m6300m0() == 1) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        long jIntValue2 = ((Integer) tq5.f16444w0.m9898a(null)).intValue();
                                        long jNextInt2 = new Random().nextInt(5000);
                                        gu5Var4.f6175z.getClass();
                                        jMax = Math.max(500L, ((jIntValue2 * 1000) + jNextInt2) - SystemClock.elapsedRealtime());
                                        if (jMax > 500) {
                                            gu5.m4323m(cs5Var);
                                            zr5Var3.m12036b(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                        }
                                        gu5.m4322l(zx5Var);
                                        zx5Var.mo1242N();
                                        if (zx5Var.f20812A == null) {
                                            zx5Var.f20812A = new fw5(zx5Var, gu5Var3, 0);
                                        }
                                        zx5Var.f20812A.m11325b(jMax);
                                    }
                                }
                                bt5Var.f1733D.m10124b(true);
                            }
                            gu5Var2 = gu5Var5;
                            zr5Var5 = zr5Var4;
                            j46Var = j46Var4;
                            if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V()) && (i3 == 0 || i3 == 30 || i3 == 10 || i3 == 40)) {
                                gu5.m4322l(zx5Var);
                                zx5Var.m12113k0(new vv5(-10), false);
                            }
                            vv5Var = null;
                            if (vv5Var != null) {
                                gu5.m4322l(zx5Var);
                                zx5Var.m12113k0(vv5Var, true);
                                vv5Var2 = vv5Var;
                            } else {
                                vv5Var2 = vv5VarM1643V;
                            }
                            gu5.m4322l(zx5Var);
                            gu5Var3 = (gu5) zx5Var.f19021a;
                            zx5Var.m12117o0(vv5Var2);
                            bt5Var.mo1242N();
                            int i5 = ik5.m4953b(bt5Var.m1640S().getString("dma_consent_settings", null)).f7282a;
                            pv5VarM3635e2 = fh5Var.m3635e0("google_analytics_default_allow_ad_personalization_signals", true);
                            if (pv5VarM3635e2 != pv5Var) {
                                gu5.m4323m(cs5Var2);
                                zr5Var3.m12036b(pv5VarM3635e2, "Default ad personalization consent from Manifest");
                            }
                            pv5VarM3635e3 = fh5Var.m3635e0("google_analytics_default_allow_ad_user_data", true);
                            if (pv5VarM3635e3 == pv5Var) {
                                if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                                    gu5.m4322l(zx5Var);
                                    zx5Var.m12112j0(new ik5((Boolean) null, -10, (Boolean) null, (String) null), true);
                                }
                            } else if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                                gu5.m4322l(zx5Var);
                                zx5Var.m12112j0(new ik5((Boolean) null, -10, (Boolean) null, (String) null), true);
                            }
                            boolM3632b0 = fh5Var.m3632b0("google_analytics_tcf_data_enabled");
                            if (boolM3632b0 != null) {
                                gu5.m4323m(cs5Var2);
                                zr5Var.m12035a("TCF client enabled.");
                                gu5.m4322l(zx5Var);
                                zx5Var.mo1242N();
                                cs5 cs5Var11 = gu5Var3.f6170f;
                                gu5.m4323m(cs5Var11);
                                cs5Var11.f3243B.m12035a("Register tcfPrefChangeListener.");
                                if (zx5Var.f20820I == null) {
                                    zx5Var.f20821J = new fw5(zx5Var, gu5Var3, 2);
                                    zx5Var.f20820I = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: ux5
                                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str7) {
                                            zx5 zx5Var2 = zx5Var;
                                            zx5Var2.getClass();
                                            if (Objects.equals(str7, "IABTCF_TCString") || Objects.equals(str7, "IABTCF_gdprApplies") || Objects.equals(str7, "IABTCF_EnableAdvertiserConsentMode")) {
                                                cs5 cs5Var12 = ((gu5) zx5Var2.f19021a).f6170f;
                                                gu5.m4323m(cs5Var12);
                                                cs5Var12.f3244C.m12035a("IABTCF_TCString change picked up in listener.");
                                                fw5 fw5Var = zx5Var2.f20821J;
                                                lh0.m7228k(fw5Var);
                                                fw5Var.m11325b(500L);
                                            }
                                        }
                                    };
                                }
                                bt5 bt5Var4 = gu5Var3.f6169e;
                                gu5.m4321k(bt5Var4);
                                bt5Var4.m1641T().registerOnSharedPreferenceChangeListener(zx5Var.f20820I);
                                gu5.m4322l(zx5Var);
                                zx5Var.m12097U();
                            } else {
                                gu5.m4323m(cs5Var2);
                                zr5Var.m12035a("TCF client enabled.");
                                gu5.m4322l(zx5Var);
                                zx5Var.mo1242N();
                                cs5 cs5Var12 = gu5Var3.f6170f;
                                gu5.m4323m(cs5Var12);
                                cs5Var12.f3243B.m12035a("Register tcfPrefChangeListener.");
                                if (zx5Var.f20820I == null) {
                                    zx5Var.f20821J = new fw5(zx5Var, gu5Var3, 2);
                                    zx5Var.f20820I = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: ux5
                                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str7) {
                                            zx5 zx5Var2 = zx5Var;
                                            zx5Var2.getClass();
                                            if (Objects.equals(str7, "IABTCF_TCString") || Objects.equals(str7, "IABTCF_gdprApplies") || Objects.equals(str7, "IABTCF_EnableAdvertiserConsentMode")) {
                                                cs5 cs5Var13 = ((gu5) zx5Var2.f19021a).f6170f;
                                                gu5.m4323m(cs5Var13);
                                                cs5Var13.f3244C.m12035a("IABTCF_TCString change picked up in listener.");
                                                fw5 fw5Var = zx5Var2.f20821J;
                                                lh0.m7228k(fw5Var);
                                                fw5Var.m11325b(500L);
                                            }
                                        }
                                    };
                                }
                                bt5 bt5Var5 = gu5Var3.f6169e;
                                gu5.m4321k(bt5Var5);
                                bt5Var5.m1641T().registerOnSharedPreferenceChangeListener(zx5Var.f20820I);
                                gu5.m4322l(zx5Var);
                                zx5Var.m12097U();
                            }
                            ws5Var = bt5Var.f1747f;
                            if (ws5Var.m11090a() == 0) {
                                gu5.m4323m(cs5Var2);
                                zr5Var3.m12036b(Long.valueOf(j), "Persisting first open");
                                ws5Var.m11091b(j);
                            }
                            gu5.m4322l(zx5Var);
                            v45Var = zx5Var.f20817F;
                            if (v45Var.m10580i()) {
                                bt5 bt5Var6 = ((gu5) v45Var.f17465b).f6169e;
                                gu5.m4321k(bt5Var6);
                                bt5Var6.f1741L.m10238j(null);
                            }
                            if (gu5Var2.m4327h()) {
                                if (gu5Var2.m4325f()) {
                                    j46Var2 = j46Var;
                                    if (j46Var2.m6303s0("android.permission.INTERNET")) {
                                        gu5.m4323m(cs5Var2);
                                        zr5Var6 = zr5Var5;
                                        zr5Var6.m12035a("App is missing INTERNET permission");
                                    } else {
                                        zr5Var6 = zr5Var5;
                                    }
                                    if (!j46Var2.m6303s0("android.permission.ACCESS_NETWORK_STATE")) {
                                        gu5.m4323m(cs5Var2);
                                        zr5Var6.m12035a("App is missing ACCESS_NETWORK_STATE permission");
                                    }
                                    gu5Var4 = gu5Var2;
                                    context = gu5Var4.f6165a;
                                    if (!cy4.m2831a(context).m11533c()) {
                                        if (!j46.m6248K0(context)) {
                                            gu5.m4323m(cs5Var2);
                                            zr5Var6.m12035a("AppMeasurementReceiver not registered/enabled");
                                        }
                                        if (!j46.m6257j0(context)) {
                                            gu5.m4323m(cs5Var2);
                                            zr5Var6.m12035a("AppMeasurementService not registered/enabled");
                                        }
                                    }
                                    gu5.m4323m(cs5Var2);
                                    zr5Var6.m12035a("Uploading is not possible. App measurement disabled");
                                } else {
                                    gu5Var4 = gu5Var2;
                                    j46Var2 = j46Var;
                                }
                                cs5Var = cs5Var2;
                            } else {
                                gu5Var4 = gu5Var2;
                                j46Var2 = j46Var;
                                if (TextUtils.isEmpty(gu5Var4.m4333r().m6580V())) {
                                    String strM6580V3 = gu5Var4.m4333r().m6580V();
                                    bt5Var.mo1242N();
                                    String string3 = bt5Var.m1640S().getString("gmp_app_id", null);
                                    zIsEmpty = TextUtils.isEmpty(strM6580V3);
                                    boolean zIsEmpty3 = TextUtils.isEmpty(string3);
                                    if (zIsEmpty) {
                                        u11Var2 = u11Var;
                                    } else {
                                        u11Var2 = u11Var;
                                    }
                                    String strM6580V4 = gu5Var4.m4333r().m6580V();
                                    bt5Var.mo1242N();
                                    SharedPreferences.Editor editorEdit5 = bt5Var.m1640S().edit();
                                    editorEdit5.putString("gmp_app_id", strM6580V4);
                                    editorEdit5.apply();
                                } else {
                                    u11Var2 = u11Var;
                                }
                                if (!bt5Var.m1643V().m10746i(tv5Var)) {
                                    u11Var2.m10238j(null);
                                }
                                gu5.m4322l(zx5Var);
                                zx5Var.f20827v.set(u11Var2.m10237i());
                                gu5Var6.f6165a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                                cs5Var = cs5Var2;
                                if (!TextUtils.isEmpty(gu5Var4.m4333r().m6580V())) {
                                    zM4325f = gu5Var4.m4325f();
                                    sharedPreferences = bt5Var.f1744c;
                                    if (sharedPreferences == null) {
                                        zContains = false;
                                    } else {
                                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                                    }
                                    if (!zContains) {
                                        bt5Var.m1644W(!zM4325f);
                                    }
                                    if (zM4325f) {
                                        gu5.m4322l(zx5Var);
                                        zx5Var.m12103a0();
                                    }
                                    f26 f26Var3 = gu5Var4.f6172w;
                                    gu5.m4322l(f26Var3);
                                    f26Var3.f4750e.m10574b();
                                    gu5Var4.m4331p().m94S(new AtomicReference());
                                    gu5Var4.m4331p().m95T(bt5Var.f1743N.m1703t());
                                }
                            }
                            ze5.m11973a();
                            if (fh5Var.m3630Z(null, tq5.f16368P0)) {
                                j46Var2.mo1242N();
                                if (j46Var2.m6300m0() == 1) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z2) {
                                    long jIntValue3 = ((Integer) tq5.f16444w0.m9898a(null)).intValue();
                                    long jNextInt3 = new Random().nextInt(5000);
                                    gu5Var4.f6175z.getClass();
                                    jMax = Math.max(500L, ((jIntValue3 * 1000) + jNextInt3) - SystemClock.elapsedRealtime());
                                    if (jMax > 500) {
                                        gu5.m4323m(cs5Var);
                                        zr5Var3.m12036b(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                    }
                                    gu5.m4322l(zx5Var);
                                    zx5Var.mo1242N();
                                    if (zx5Var.f20812A == null) {
                                        zx5Var.f20812A = new fw5(zx5Var, gu5Var3, 0);
                                    }
                                    zx5Var.f20812A.m11325b(jMax);
                                }
                            }
                            bt5Var.f1733D.m10124b(true);
                        }
                        cs5 cs5Var13 = gu5Var.f6170f;
                        gu5.m4323m(cs5Var13);
                        cs5Var13.f3248f.m12035a("Failed to load metadata: Metadata bundle is null");
                        numValueOf = null;
                        if (numValueOf != null) {
                            stringArray = gu5Var.f6165a.getResources().getStringArray(numValueOf.intValue());
                            if (stringArray == null) {
                                listAsList = null;
                            } else {
                                listAsList = Arrays.asList(stringArray);
                            }
                        } else {
                            listAsList = null;
                        }
                        if (listAsList != null) {
                            jr5Var2.f8659z = listAsList;
                            break;
                        }
                        if (listAsList.isEmpty()) {
                            it = listAsList.iterator();
                            do {
                                if (it.hasNext()) {
                                    jr5Var2.f8659z = listAsList;
                                    break;
                                } else {
                                    str3 = (String) it.next();
                                    j46Var3 = gu5Var7.f6173x;
                                    gu5.m4321k(j46Var3);
                                }
                            } while (j46Var3.m6280T0("safelisted event", str3));
                        } else {
                            gu5.m4323m(cs5Var5);
                            cs5Var5.f3253z.m12035a("Safelisted event list is empty. Ignoring");
                        }
                        if (packageManager != null) {
                            jr5Var2.f8646C = rx1.m9693f(context2) ? 1 : 0;
                        } else {
                            jr5Var2.f8646C = 0;
                        }
                        ((gu5) jr5Var2.f19021a).f6162R.incrementAndGet();
                        jr5Var2.f18511b = true;
                        ly5Var = new ly5(gu5Var5);
                        ly5Var.m11057Q();
                        gu5Var5.f6154J = ly5Var;
                        if (!ly5Var.f18511b) {
                            C0522cg.m1953m("Can't initialize twice");
                            return;
                        }
                        ly5Var.f10274c = (JobScheduler) ((gu5) ly5Var.f19021a).f6165a.getSystemService("jobscheduler");
                        ((gu5) ly5Var.f19021a).f6162R.incrementAndGet();
                        ly5Var.f18511b = true;
                        gu5.m4323m(cs5Var2);
                        zr5Var = cs5Var2.f3243B;
                        zr5Var2 = cs5Var2.f3242A;
                        zr5Var3 = cs5Var2.f3244C;
                        zr5Var4 = cs5Var2.f3248f;
                        fh5Var.m3625U();
                        zr5Var2.m12036b(161000L, "App measurement initialized, version");
                        gu5.m4323m(cs5Var2);
                        zr5Var2.m12035a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                        strM6579U = jr5Var.m6579U();
                        if (j46Var4.m6304u0(strM6579U, fh5Var.f5057c)) {
                            gu5.m4323m(cs5Var2);
                            zr5Var2.m12035a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                        } else {
                            gu5.m4323m(cs5Var2);
                            zr5Var2.m12035a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strM6579U)));
                        }
                        gu5.m4323m(cs5Var2);
                        zr5Var.m12035a("Debug-level message logging enabled");
                        i2 = gu5Var5.f6160P;
                        atomicInteger = gu5Var5.f6162R;
                        if (i2 != atomicInteger.get()) {
                            gu5.m4323m(cs5Var2);
                            zr5Var4.m12037c(Integer.valueOf(gu5Var5.f6160P), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                        }
                        gu5Var5.f6155K = true;
                        j = gu5Var5.f6163S;
                        zx5Var = gu5Var5.f6146B;
                        au5 au5Var3 = gu5Var5.f6171v;
                        gu5.m4323m(au5Var3);
                        au5Var3.mo1242N();
                        gu5.m4320j(gu5Var5.f6154J);
                        iM7352T = gu5Var5.f6154J.m7352T();
                        ze5.m11973a();
                        zM3630Z = fh5Var.m3630Z(null, tq5.f16368P0);
                        if (iM7352T == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (zM3630Z) {
                            j46Var4.mo1242N();
                            if (j46Var4.m6300m0() == 1) {
                                j46Var4.mo1242N();
                                IntentFilter intentFilter4 = new IntentFilter();
                                intentFilter4.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                intentFilter4.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                z3 = z;
                                ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter4);
                                cs5 cs5Var14 = gu5Var6.f6170f;
                                gu5.m4323m(cs5Var14);
                                cs5Var14.f3243B.m12035a("Registered app receiver");
                                if (z3) {
                                    gu5.m4320j(gu5Var5.f6154J);
                                    gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
                                }
                            } else if (z) {
                                z = true;
                                j46Var4.mo1242N();
                                IntentFilter intentFilter5 = new IntentFilter();
                                intentFilter5.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                                intentFilter5.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                                z3 = z;
                                ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter5);
                                cs5 cs5Var15 = gu5Var6.f6170f;
                                gu5.m4323m(cs5Var15);
                                cs5Var15.f3243B.m12035a("Registered app receiver");
                                if (z3) {
                                    gu5.m4320j(gu5Var5.f6154J);
                                    gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
                                }
                            }
                        } else if (z) {
                            z = true;
                            j46Var4.mo1242N();
                            IntentFilter intentFilter6 = new IntentFilter();
                            intentFilter6.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                            intentFilter6.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                            z3 = z;
                            ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter6);
                            cs5 cs5Var16 = gu5Var6.f6170f;
                            gu5.m4323m(cs5Var16);
                            cs5Var16.f3243B.m12035a("Registered app receiver");
                            if (z3) {
                                gu5.m4320j(gu5Var5.f6154J);
                                gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
                            }
                        }
                        u11Var = bt5Var.f1748v;
                        vv5VarM1643V = bt5Var.m1643V();
                        int i6 = vv5VarM1643V.f17898b;
                        pv5VarM3635e0 = fh5Var.m3635e0("google_analytics_default_allow_ad_storage", false);
                        pv5VarM3635e1 = fh5Var.m3635e0("google_analytics_default_allow_analytics_storage", false);
                        tv5Var = tv5.ANALYTICS_STORAGE;
                        pv5Var = pv5.UNINITIALIZED;
                        if (pv5VarM3635e0 == pv5Var) {
                            gu5Var2 = gu5Var5;
                            zr5Var5 = zr5Var4;
                            j46Var = j46Var4;
                            if (vv5.m10743l(-10, bt5Var.m1640S().getInt("consent_source", 100))) {
                                EnumMap enumMap3 = new EnumMap(tv5.class);
                                enumMap3.put(tv5.AD_STORAGE, pv5VarM3635e0);
                                enumMap3.put(tv5Var, pv5VarM3635e1);
                                vv5Var = new vv5(enumMap3, -10);
                            } else {
                                if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                                    gu5.m4322l(zx5Var);
                                    zx5Var.m12113k0(new vv5(-10), false);
                                }
                                vv5Var = null;
                            }
                        } else {
                            gu5Var2 = gu5Var5;
                            zr5Var5 = zr5Var4;
                            j46Var = j46Var4;
                            if (vv5.m10743l(-10, bt5Var.m1640S().getInt("consent_source", 100))) {
                                EnumMap enumMap4 = new EnumMap(tv5.class);
                                enumMap4.put(tv5.AD_STORAGE, pv5VarM3635e0);
                                enumMap4.put(tv5Var, pv5VarM3635e1);
                                vv5Var = new vv5(enumMap4, -10);
                            } else {
                                if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                                    gu5.m4322l(zx5Var);
                                    zx5Var.m12113k0(new vv5(-10), false);
                                }
                                vv5Var = null;
                            }
                        }
                        if (vv5Var != null) {
                            gu5.m4322l(zx5Var);
                            zx5Var.m12113k0(vv5Var, true);
                            vv5Var2 = vv5Var;
                        } else {
                            vv5Var2 = vv5VarM1643V;
                        }
                        gu5.m4322l(zx5Var);
                        gu5Var3 = (gu5) zx5Var.f19021a;
                        zx5Var.m12117o0(vv5Var2);
                        bt5Var.mo1242N();
                        int i7 = ik5.m4953b(bt5Var.m1640S().getString("dma_consent_settings", null)).f7282a;
                        pv5VarM3635e2 = fh5Var.m3635e0("google_analytics_default_allow_ad_personalization_signals", true);
                        if (pv5VarM3635e2 != pv5Var) {
                            gu5.m4323m(cs5Var2);
                            zr5Var3.m12036b(pv5VarM3635e2, "Default ad personalization consent from Manifest");
                        }
                        pv5VarM3635e3 = fh5Var.m3635e0("google_analytics_default_allow_ad_user_data", true);
                        if (pv5VarM3635e3 == pv5Var) {
                            if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                                gu5.m4322l(zx5Var);
                                zx5Var.m12112j0(new ik5((Boolean) null, -10, (Boolean) null, (String) null), true);
                            }
                        } else if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                            gu5.m4322l(zx5Var);
                            zx5Var.m12112j0(new ik5((Boolean) null, -10, (Boolean) null, (String) null), true);
                        }
                        boolM3632b0 = fh5Var.m3632b0("google_analytics_tcf_data_enabled");
                        if (boolM3632b0 != null) {
                            gu5.m4323m(cs5Var2);
                            zr5Var.m12035a("TCF client enabled.");
                            gu5.m4322l(zx5Var);
                            zx5Var.mo1242N();
                            cs5 cs5Var17 = gu5Var3.f6170f;
                            gu5.m4323m(cs5Var17);
                            cs5Var17.f3243B.m12035a("Register tcfPrefChangeListener.");
                            if (zx5Var.f20820I == null) {
                                zx5Var.f20821J = new fw5(zx5Var, gu5Var3, 2);
                                zx5Var.f20820I = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: ux5
                                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str7) {
                                        zx5 zx5Var2 = zx5Var;
                                        zx5Var2.getClass();
                                        if (Objects.equals(str7, "IABTCF_TCString") || Objects.equals(str7, "IABTCF_gdprApplies") || Objects.equals(str7, "IABTCF_EnableAdvertiserConsentMode")) {
                                            cs5 cs5Var18 = ((gu5) zx5Var2.f19021a).f6170f;
                                            gu5.m4323m(cs5Var18);
                                            cs5Var18.f3244C.m12035a("IABTCF_TCString change picked up in listener.");
                                            fw5 fw5Var = zx5Var2.f20821J;
                                            lh0.m7228k(fw5Var);
                                            fw5Var.m11325b(500L);
                                        }
                                    }
                                };
                            }
                            bt5 bt5Var7 = gu5Var3.f6169e;
                            gu5.m4321k(bt5Var7);
                            bt5Var7.m1641T().registerOnSharedPreferenceChangeListener(zx5Var.f20820I);
                            gu5.m4322l(zx5Var);
                            zx5Var.m12097U();
                        } else {
                            gu5.m4323m(cs5Var2);
                            zr5Var.m12035a("TCF client enabled.");
                            gu5.m4322l(zx5Var);
                            zx5Var.mo1242N();
                            cs5 cs5Var18 = gu5Var3.f6170f;
                            gu5.m4323m(cs5Var18);
                            cs5Var18.f3243B.m12035a("Register tcfPrefChangeListener.");
                            if (zx5Var.f20820I == null) {
                                zx5Var.f20821J = new fw5(zx5Var, gu5Var3, 2);
                                zx5Var.f20820I = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: ux5
                                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str7) {
                                        zx5 zx5Var2 = zx5Var;
                                        zx5Var2.getClass();
                                        if (Objects.equals(str7, "IABTCF_TCString") || Objects.equals(str7, "IABTCF_gdprApplies") || Objects.equals(str7, "IABTCF_EnableAdvertiserConsentMode")) {
                                            cs5 cs5Var19 = ((gu5) zx5Var2.f19021a).f6170f;
                                            gu5.m4323m(cs5Var19);
                                            cs5Var19.f3244C.m12035a("IABTCF_TCString change picked up in listener.");
                                            fw5 fw5Var = zx5Var2.f20821J;
                                            lh0.m7228k(fw5Var);
                                            fw5Var.m11325b(500L);
                                        }
                                    }
                                };
                            }
                            bt5 bt5Var8 = gu5Var3.f6169e;
                            gu5.m4321k(bt5Var8);
                            bt5Var8.m1641T().registerOnSharedPreferenceChangeListener(zx5Var.f20820I);
                            gu5.m4322l(zx5Var);
                            zx5Var.m12097U();
                        }
                        ws5Var = bt5Var.f1747f;
                        if (ws5Var.m11090a() == 0) {
                            gu5.m4323m(cs5Var2);
                            zr5Var3.m12036b(Long.valueOf(j), "Persisting first open");
                            ws5Var.m11091b(j);
                        }
                        gu5.m4322l(zx5Var);
                        v45Var = zx5Var.f20817F;
                        if (v45Var.m10580i()) {
                            bt5 bt5Var9 = ((gu5) v45Var.f17465b).f6169e;
                            gu5.m4321k(bt5Var9);
                            bt5Var9.f1741L.m10238j(null);
                        }
                        if (gu5Var2.m4327h()) {
                            if (gu5Var2.m4325f()) {
                                j46Var2 = j46Var;
                                if (j46Var2.m6303s0("android.permission.INTERNET")) {
                                    gu5.m4323m(cs5Var2);
                                    zr5Var6 = zr5Var5;
                                    zr5Var6.m12035a("App is missing INTERNET permission");
                                } else {
                                    zr5Var6 = zr5Var5;
                                }
                                if (!j46Var2.m6303s0("android.permission.ACCESS_NETWORK_STATE")) {
                                    gu5.m4323m(cs5Var2);
                                    zr5Var6.m12035a("App is missing ACCESS_NETWORK_STATE permission");
                                }
                                gu5Var4 = gu5Var2;
                                context = gu5Var4.f6165a;
                                if (!cy4.m2831a(context).m11533c()) {
                                    if (!j46.m6248K0(context)) {
                                        gu5.m4323m(cs5Var2);
                                        zr5Var6.m12035a("AppMeasurementReceiver not registered/enabled");
                                    }
                                    if (!j46.m6257j0(context)) {
                                        gu5.m4323m(cs5Var2);
                                        zr5Var6.m12035a("AppMeasurementService not registered/enabled");
                                    }
                                }
                                gu5.m4323m(cs5Var2);
                                zr5Var6.m12035a("Uploading is not possible. App measurement disabled");
                            } else {
                                gu5Var4 = gu5Var2;
                                j46Var2 = j46Var;
                            }
                            cs5Var = cs5Var2;
                        } else {
                            gu5Var4 = gu5Var2;
                            j46Var2 = j46Var;
                            if (TextUtils.isEmpty(gu5Var4.m4333r().m6580V())) {
                                String strM6580V5 = gu5Var4.m4333r().m6580V();
                                bt5Var.mo1242N();
                                String string4 = bt5Var.m1640S().getString("gmp_app_id", null);
                                zIsEmpty = TextUtils.isEmpty(strM6580V5);
                                boolean zIsEmpty4 = TextUtils.isEmpty(string4);
                                if (zIsEmpty) {
                                    u11Var2 = u11Var;
                                } else {
                                    u11Var2 = u11Var;
                                }
                                String strM6580V6 = gu5Var4.m4333r().m6580V();
                                bt5Var.mo1242N();
                                SharedPreferences.Editor editorEdit6 = bt5Var.m1640S().edit();
                                editorEdit6.putString("gmp_app_id", strM6580V6);
                                editorEdit6.apply();
                            } else {
                                u11Var2 = u11Var;
                            }
                            if (!bt5Var.m1643V().m10746i(tv5Var)) {
                                u11Var2.m10238j(null);
                            }
                            gu5.m4322l(zx5Var);
                            zx5Var.f20827v.set(u11Var2.m10237i());
                            gu5Var6.f6165a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                            cs5Var = cs5Var2;
                            if (!TextUtils.isEmpty(gu5Var4.m4333r().m6580V())) {
                                zM4325f = gu5Var4.m4325f();
                                sharedPreferences = bt5Var.f1744c;
                                if (sharedPreferences == null) {
                                    zContains = false;
                                } else {
                                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                                }
                                if (!zContains) {
                                    bt5Var.m1644W(!zM4325f);
                                }
                                if (zM4325f) {
                                    gu5.m4322l(zx5Var);
                                    zx5Var.m12103a0();
                                }
                                f26 f26Var4 = gu5Var4.f6172w;
                                gu5.m4322l(f26Var4);
                                f26Var4.f4750e.m10574b();
                                gu5Var4.m4331p().m94S(new AtomicReference());
                                gu5Var4.m4331p().m95T(bt5Var.f1743N.m1703t());
                            }
                        }
                        ze5.m11973a();
                        if (fh5Var.m3630Z(null, tq5.f16368P0)) {
                            j46Var2.mo1242N();
                            if (j46Var2.m6300m0() == 1) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2) {
                                long jIntValue4 = ((Integer) tq5.f16444w0.m9898a(null)).intValue();
                                long jNextInt4 = new Random().nextInt(5000);
                                gu5Var4.f6175z.getClass();
                                jMax = Math.max(500L, ((jIntValue4 * 1000) + jNextInt4) - SystemClock.elapsedRealtime());
                                if (jMax > 500) {
                                    gu5.m4323m(cs5Var);
                                    zr5Var3.m12036b(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                                }
                                gu5.m4322l(zx5Var);
                                zx5Var.mo1242N();
                                if (zx5Var.f20812A == null) {
                                    zx5Var.f20812A = new fw5(zx5Var, gu5Var3, 0);
                                }
                                zx5Var.f20812A.m11325b(jMax);
                            }
                        }
                        bt5Var.f1733D.m10124b(true);
                    }
                    str6 = "manual_install";
                    packageInfo = packageManager.getPackageInfo(context2.getPackageName(), 0);
                    if (packageInfo != null) {
                        applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                        if (TextUtils.isEmpty(applicationLabel)) {
                            string = applicationLabel.toString();
                        } else {
                            string = "Unknown";
                        }
                        str = packageInfo.versionName;
                        i = packageInfo.versionCode;
                        jr5Var = jr5Var;
                        str2 = installerPackageName;
                    }
                } catch (PackageManager.NameNotFoundException unused5) {
                    string = "Unknown";
                }
                installerPackageName = str6;
                jr5Var2.f8651c = packageName;
                jr5Var2.f8654f = str2;
                jr5Var2.f8652d = str;
                jr5Var2.f8653e = i;
                jr5Var2.f8655v = string;
                jr5Var2.f8656w = 0L;
                iM4326g = gu5Var7.m4326g();
                if (iM4326g == 0) {
                    gu5.m4323m(cs5Var5);
                    cs5Var5.f3244C.m12035a("App measurement collection enabled");
                } else if (iM4326g == 1) {
                    gu5.m4323m(cs5Var5);
                    cs5Var5.f3242A.m12035a("App measurement deactivated via the manifest");
                } else if (iM4326g == 3) {
                    gu5.m4323m(cs5Var5);
                    cs5Var5.f3242A.m12035a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
                } else if (iM4326g == 4) {
                    gu5.m4323m(cs5Var5);
                    cs5Var5.f3242A.m12035a("App measurement disabled via the manifest");
                } else if (iM4326g == 6) {
                    gu5.m4323m(cs5Var5);
                    cs5Var5.f3253z.m12035a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
                } else if (iM4326g == 7) {
                    gu5.m4323m(cs5Var5);
                    cs5Var5.f3242A.m12035a("App measurement disabled via the global data collection setting");
                } else if (iM4326g != 8) {
                    gu5.m4323m(cs5Var5);
                    cs5Var5.f3242A.m12035a("App measurement disabled");
                    gu5.m4323m(cs5Var5);
                    cs5Var5.f3249v.m12035a("Invalid scion state in identity");
                } else {
                    gu5.m4323m(cs5Var5);
                    cs5Var5.f3242A.m12035a("App measurement disabled due to denied storage consent");
                }
                jr5Var2.f8647D = "";
                strM10781v = jr5Var2.f8645B;
                if (TextUtils.isEmpty(strM10781v)) {
                    strM10781v = vx5.m10781v(context2, gu5Var7.f6149E);
                }
                if (!TextUtils.isEmpty(strM10781v)) {
                    str4 = strM10781v;
                }
                jr5Var2.f8647D = str4;
                if (iM4326g == 0) {
                    gu5.m4323m(cs5Var5);
                    cs5Var5.f3244C.m12037c(jr5Var2.f8651c, jr5Var2.f8647D, "App measurement enabled for app package, google app id");
                }
                jr5Var2.f8659z = null;
                fh5 fh5Var3 = gu5Var7.f6168d;
                gu5Var = (gu5) fh5Var3.f19021a;
                lh0.m7225h("analytics.safelisted_events");
                bundleM3631a0 = fh5Var3.m3631a0();
                if (bundleM3631a0 != null) {
                    if (bundleM3631a0.containsKey("analytics.safelisted_events")) {
                        numValueOf = Integer.valueOf(bundleM3631a0.getInt("analytics.safelisted_events"));
                    }
                    if (numValueOf != null) {
                        stringArray = gu5Var.f6165a.getResources().getStringArray(numValueOf.intValue());
                        if (stringArray == null) {
                            listAsList = null;
                        } else {
                            listAsList = Arrays.asList(stringArray);
                        }
                    } else {
                        listAsList = null;
                    }
                    if (listAsList != null) {
                        jr5Var2.f8659z = listAsList;
                        break;
                    }
                    if (listAsList.isEmpty()) {
                        it = listAsList.iterator();
                        do {
                            if (it.hasNext()) {
                                jr5Var2.f8659z = listAsList;
                                break;
                            } else {
                                str3 = (String) it.next();
                                j46Var3 = gu5Var7.f6173x;
                                gu5.m4321k(j46Var3);
                            }
                        } while (j46Var3.m6280T0("safelisted event", str3));
                    } else {
                        gu5.m4323m(cs5Var5);
                        cs5Var5.f3253z.m12035a("Safelisted event list is empty. Ignoring");
                    }
                    if (packageManager != null) {
                        jr5Var2.f8646C = rx1.m9693f(context2) ? 1 : 0;
                    } else {
                        jr5Var2.f8646C = 0;
                    }
                    ((gu5) jr5Var2.f19021a).f6162R.incrementAndGet();
                    jr5Var2.f18511b = true;
                    ly5Var = new ly5(gu5Var5);
                    ly5Var.m11057Q();
                    gu5Var5.f6154J = ly5Var;
                    if (!ly5Var.f18511b) {
                        C0522cg.m1953m("Can't initialize twice");
                        return;
                    }
                    ly5Var.f10274c = (JobScheduler) ((gu5) ly5Var.f19021a).f6165a.getSystemService("jobscheduler");
                    ((gu5) ly5Var.f19021a).f6162R.incrementAndGet();
                    ly5Var.f18511b = true;
                    gu5.m4323m(cs5Var2);
                    zr5Var = cs5Var2.f3243B;
                    zr5Var2 = cs5Var2.f3242A;
                    zr5Var3 = cs5Var2.f3244C;
                    zr5Var4 = cs5Var2.f3248f;
                    fh5Var.m3625U();
                    zr5Var2.m12036b(161000L, "App measurement initialized, version");
                    gu5.m4323m(cs5Var2);
                    zr5Var2.m12035a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                    strM6579U = jr5Var.m6579U();
                    if (j46Var4.m6304u0(strM6579U, fh5Var.f5057c)) {
                        gu5.m4323m(cs5Var2);
                        zr5Var2.m12035a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                    } else {
                        gu5.m4323m(cs5Var2);
                        zr5Var2.m12035a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strM6579U)));
                    }
                    gu5.m4323m(cs5Var2);
                    zr5Var.m12035a("Debug-level message logging enabled");
                    i2 = gu5Var5.f6160P;
                    atomicInteger = gu5Var5.f6162R;
                    if (i2 != atomicInteger.get()) {
                        gu5.m4323m(cs5Var2);
                        zr5Var4.m12037c(Integer.valueOf(gu5Var5.f6160P), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                    }
                    gu5Var5.f6155K = true;
                    j = gu5Var5.f6163S;
                    zx5Var = gu5Var5.f6146B;
                    au5 au5Var4 = gu5Var5.f6171v;
                    gu5.m4323m(au5Var4);
                    au5Var4.mo1242N();
                    gu5.m4320j(gu5Var5.f6154J);
                    iM7352T = gu5Var5.f6154J.m7352T();
                    ze5.m11973a();
                    zM3630Z = fh5Var.m3630Z(null, tq5.f16368P0);
                    if (iM7352T == 2) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (zM3630Z) {
                        j46Var4.mo1242N();
                        if (j46Var4.m6300m0() == 1) {
                            j46Var4.mo1242N();
                            IntentFilter intentFilter7 = new IntentFilter();
                            intentFilter7.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                            intentFilter7.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                            z3 = z;
                            ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter7);
                            cs5 cs5Var19 = gu5Var6.f6170f;
                            gu5.m4323m(cs5Var19);
                            cs5Var19.f3243B.m12035a("Registered app receiver");
                            if (z3) {
                                gu5.m4320j(gu5Var5.f6154J);
                                gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
                            }
                        } else if (z) {
                            z = true;
                            j46Var4.mo1242N();
                            IntentFilter intentFilter8 = new IntentFilter();
                            intentFilter8.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                            intentFilter8.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                            z3 = z;
                            ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter8);
                            cs5 cs5Var110 = gu5Var6.f6170f;
                            gu5.m4323m(cs5Var110);
                            cs5Var110.f3243B.m12035a("Registered app receiver");
                            if (z3) {
                                gu5.m4320j(gu5Var5.f6154J);
                                gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
                            }
                        }
                    } else if (z) {
                        z = true;
                        j46Var4.mo1242N();
                        IntentFilter intentFilter9 = new IntentFilter();
                        intentFilter9.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                        intentFilter9.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        z3 = z;
                        ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter9);
                        cs5 cs5Var111 = gu5Var6.f6170f;
                        gu5.m4323m(cs5Var111);
                        cs5Var111.f3243B.m12035a("Registered app receiver");
                        if (z3) {
                            gu5.m4320j(gu5Var5.f6154J);
                            gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
                        }
                    }
                    u11Var = bt5Var.f1748v;
                    vv5VarM1643V = bt5Var.m1643V();
                    int i8 = vv5VarM1643V.f17898b;
                    pv5VarM3635e0 = fh5Var.m3635e0("google_analytics_default_allow_ad_storage", false);
                    pv5VarM3635e1 = fh5Var.m3635e0("google_analytics_default_allow_analytics_storage", false);
                    tv5Var = tv5.ANALYTICS_STORAGE;
                    pv5Var = pv5.UNINITIALIZED;
                    if (pv5VarM3635e0 == pv5Var) {
                        gu5Var2 = gu5Var5;
                        zr5Var5 = zr5Var4;
                        j46Var = j46Var4;
                        if (vv5.m10743l(-10, bt5Var.m1640S().getInt("consent_source", 100))) {
                            EnumMap enumMap5 = new EnumMap(tv5.class);
                            enumMap5.put(tv5.AD_STORAGE, pv5VarM3635e0);
                            enumMap5.put(tv5Var, pv5VarM3635e1);
                            vv5Var = new vv5(enumMap5, -10);
                        } else {
                            if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                                gu5.m4322l(zx5Var);
                                zx5Var.m12113k0(new vv5(-10), false);
                            }
                            vv5Var = null;
                        }
                    } else {
                        gu5Var2 = gu5Var5;
                        zr5Var5 = zr5Var4;
                        j46Var = j46Var4;
                        if (vv5.m10743l(-10, bt5Var.m1640S().getInt("consent_source", 100))) {
                            EnumMap enumMap6 = new EnumMap(tv5.class);
                            enumMap6.put(tv5.AD_STORAGE, pv5VarM3635e0);
                            enumMap6.put(tv5Var, pv5VarM3635e1);
                            vv5Var = new vv5(enumMap6, -10);
                        } else {
                            if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                                gu5.m4322l(zx5Var);
                                zx5Var.m12113k0(new vv5(-10), false);
                            }
                            vv5Var = null;
                        }
                    }
                    if (vv5Var != null) {
                        gu5.m4322l(zx5Var);
                        zx5Var.m12113k0(vv5Var, true);
                        vv5Var2 = vv5Var;
                    } else {
                        vv5Var2 = vv5VarM1643V;
                    }
                    gu5.m4322l(zx5Var);
                    gu5Var3 = (gu5) zx5Var.f19021a;
                    zx5Var.m12117o0(vv5Var2);
                    bt5Var.mo1242N();
                    int i9 = ik5.m4953b(bt5Var.m1640S().getString("dma_consent_settings", null)).f7282a;
                    pv5VarM3635e2 = fh5Var.m3635e0("google_analytics_default_allow_ad_personalization_signals", true);
                    if (pv5VarM3635e2 != pv5Var) {
                        gu5.m4323m(cs5Var2);
                        zr5Var3.m12036b(pv5VarM3635e2, "Default ad personalization consent from Manifest");
                    }
                    pv5VarM3635e3 = fh5Var.m3635e0("google_analytics_default_allow_ad_user_data", true);
                    if (pv5VarM3635e3 == pv5Var) {
                        if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                            gu5.m4322l(zx5Var);
                            zx5Var.m12112j0(new ik5((Boolean) null, -10, (Boolean) null, (String) null), true);
                        }
                    } else if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                        gu5.m4322l(zx5Var);
                        zx5Var.m12112j0(new ik5((Boolean) null, -10, (Boolean) null, (String) null), true);
                    }
                    boolM3632b0 = fh5Var.m3632b0("google_analytics_tcf_data_enabled");
                    if (boolM3632b0 != null) {
                        gu5.m4323m(cs5Var2);
                        zr5Var.m12035a("TCF client enabled.");
                        gu5.m4322l(zx5Var);
                        zx5Var.mo1242N();
                        cs5 cs5Var112 = gu5Var3.f6170f;
                        gu5.m4323m(cs5Var112);
                        cs5Var112.f3243B.m12035a("Register tcfPrefChangeListener.");
                        if (zx5Var.f20820I == null) {
                            zx5Var.f20821J = new fw5(zx5Var, gu5Var3, 2);
                            zx5Var.f20820I = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: ux5
                                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str7) {
                                    zx5 zx5Var2 = zx5Var;
                                    zx5Var2.getClass();
                                    if (Objects.equals(str7, "IABTCF_TCString") || Objects.equals(str7, "IABTCF_gdprApplies") || Objects.equals(str7, "IABTCF_EnableAdvertiserConsentMode")) {
                                        cs5 cs5Var113 = ((gu5) zx5Var2.f19021a).f6170f;
                                        gu5.m4323m(cs5Var113);
                                        cs5Var113.f3244C.m12035a("IABTCF_TCString change picked up in listener.");
                                        fw5 fw5Var = zx5Var2.f20821J;
                                        lh0.m7228k(fw5Var);
                                        fw5Var.m11325b(500L);
                                    }
                                }
                            };
                        }
                        bt5 bt5Var10 = gu5Var3.f6169e;
                        gu5.m4321k(bt5Var10);
                        bt5Var10.m1641T().registerOnSharedPreferenceChangeListener(zx5Var.f20820I);
                        gu5.m4322l(zx5Var);
                        zx5Var.m12097U();
                    } else {
                        gu5.m4323m(cs5Var2);
                        zr5Var.m12035a("TCF client enabled.");
                        gu5.m4322l(zx5Var);
                        zx5Var.mo1242N();
                        cs5 cs5Var113 = gu5Var3.f6170f;
                        gu5.m4323m(cs5Var113);
                        cs5Var113.f3243B.m12035a("Register tcfPrefChangeListener.");
                        if (zx5Var.f20820I == null) {
                            zx5Var.f20821J = new fw5(zx5Var, gu5Var3, 2);
                            zx5Var.f20820I = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: ux5
                                @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                                public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str7) {
                                    zx5 zx5Var2 = zx5Var;
                                    zx5Var2.getClass();
                                    if (Objects.equals(str7, "IABTCF_TCString") || Objects.equals(str7, "IABTCF_gdprApplies") || Objects.equals(str7, "IABTCF_EnableAdvertiserConsentMode")) {
                                        cs5 cs5Var114 = ((gu5) zx5Var2.f19021a).f6170f;
                                        gu5.m4323m(cs5Var114);
                                        cs5Var114.f3244C.m12035a("IABTCF_TCString change picked up in listener.");
                                        fw5 fw5Var = zx5Var2.f20821J;
                                        lh0.m7228k(fw5Var);
                                        fw5Var.m11325b(500L);
                                    }
                                }
                            };
                        }
                        bt5 bt5Var11 = gu5Var3.f6169e;
                        gu5.m4321k(bt5Var11);
                        bt5Var11.m1641T().registerOnSharedPreferenceChangeListener(zx5Var.f20820I);
                        gu5.m4322l(zx5Var);
                        zx5Var.m12097U();
                    }
                    ws5Var = bt5Var.f1747f;
                    if (ws5Var.m11090a() == 0) {
                        gu5.m4323m(cs5Var2);
                        zr5Var3.m12036b(Long.valueOf(j), "Persisting first open");
                        ws5Var.m11091b(j);
                    }
                    gu5.m4322l(zx5Var);
                    v45Var = zx5Var.f20817F;
                    if (v45Var.m10580i()) {
                        bt5 bt5Var12 = ((gu5) v45Var.f17465b).f6169e;
                        gu5.m4321k(bt5Var12);
                        bt5Var12.f1741L.m10238j(null);
                    }
                    if (gu5Var2.m4327h()) {
                        if (gu5Var2.m4325f()) {
                            j46Var2 = j46Var;
                            if (j46Var2.m6303s0("android.permission.INTERNET")) {
                                gu5.m4323m(cs5Var2);
                                zr5Var6 = zr5Var5;
                                zr5Var6.m12035a("App is missing INTERNET permission");
                            } else {
                                zr5Var6 = zr5Var5;
                            }
                            if (!j46Var2.m6303s0("android.permission.ACCESS_NETWORK_STATE")) {
                                gu5.m4323m(cs5Var2);
                                zr5Var6.m12035a("App is missing ACCESS_NETWORK_STATE permission");
                            }
                            gu5Var4 = gu5Var2;
                            context = gu5Var4.f6165a;
                            if (!cy4.m2831a(context).m11533c()) {
                                if (!j46.m6248K0(context)) {
                                    gu5.m4323m(cs5Var2);
                                    zr5Var6.m12035a("AppMeasurementReceiver not registered/enabled");
                                }
                                if (!j46.m6257j0(context)) {
                                    gu5.m4323m(cs5Var2);
                                    zr5Var6.m12035a("AppMeasurementService not registered/enabled");
                                }
                            }
                            gu5.m4323m(cs5Var2);
                            zr5Var6.m12035a("Uploading is not possible. App measurement disabled");
                        } else {
                            gu5Var4 = gu5Var2;
                            j46Var2 = j46Var;
                        }
                        cs5Var = cs5Var2;
                    } else {
                        gu5Var4 = gu5Var2;
                        j46Var2 = j46Var;
                        if (TextUtils.isEmpty(gu5Var4.m4333r().m6580V())) {
                            String strM6580V7 = gu5Var4.m4333r().m6580V();
                            bt5Var.mo1242N();
                            String string5 = bt5Var.m1640S().getString("gmp_app_id", null);
                            zIsEmpty = TextUtils.isEmpty(strM6580V7);
                            boolean zIsEmpty5 = TextUtils.isEmpty(string5);
                            if (zIsEmpty) {
                                u11Var2 = u11Var;
                            } else {
                                u11Var2 = u11Var;
                            }
                            String strM6580V8 = gu5Var4.m4333r().m6580V();
                            bt5Var.mo1242N();
                            SharedPreferences.Editor editorEdit7 = bt5Var.m1640S().edit();
                            editorEdit7.putString("gmp_app_id", strM6580V8);
                            editorEdit7.apply();
                        } else {
                            u11Var2 = u11Var;
                        }
                        if (!bt5Var.m1643V().m10746i(tv5Var)) {
                            u11Var2.m10238j(null);
                        }
                        gu5.m4322l(zx5Var);
                        zx5Var.f20827v.set(u11Var2.m10237i());
                        gu5Var6.f6165a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                        cs5Var = cs5Var2;
                        if (!TextUtils.isEmpty(gu5Var4.m4333r().m6580V())) {
                            zM4325f = gu5Var4.m4325f();
                            sharedPreferences = bt5Var.f1744c;
                            if (sharedPreferences == null) {
                                zContains = false;
                            } else {
                                zContains = sharedPreferences.contains("deferred_analytics_collection");
                            }
                            if (!zContains) {
                                bt5Var.m1644W(!zM4325f);
                            }
                            if (zM4325f) {
                                gu5.m4322l(zx5Var);
                                zx5Var.m12103a0();
                            }
                            f26 f26Var5 = gu5Var4.f6172w;
                            gu5.m4322l(f26Var5);
                            f26Var5.f4750e.m10574b();
                            gu5Var4.m4331p().m94S(new AtomicReference());
                            gu5Var4.m4331p().m95T(bt5Var.f1743N.m1703t());
                        }
                    }
                    ze5.m11973a();
                    if (fh5Var.m3630Z(null, tq5.f16368P0)) {
                        j46Var2.mo1242N();
                        if (j46Var2.m6300m0() == 1) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            long jIntValue5 = ((Integer) tq5.f16444w0.m9898a(null)).intValue();
                            long jNextInt5 = new Random().nextInt(5000);
                            gu5Var4.f6175z.getClass();
                            jMax = Math.max(500L, ((jIntValue5 * 1000) + jNextInt5) - SystemClock.elapsedRealtime());
                            if (jMax > 500) {
                                gu5.m4323m(cs5Var);
                                zr5Var3.m12036b(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                            }
                            gu5.m4322l(zx5Var);
                            zx5Var.mo1242N();
                            if (zx5Var.f20812A == null) {
                                zx5Var.f20812A = new fw5(zx5Var, gu5Var3, 0);
                            }
                            zx5Var.f20812A.m11325b(jMax);
                        }
                    }
                    bt5Var.f1733D.m10124b(true);
                }
                cs5 cs5Var114 = gu5Var.f6170f;
                gu5.m4323m(cs5Var114);
                cs5Var114.f3248f.m12035a("Failed to load metadata: Metadata bundle is null");
                numValueOf = null;
                if (numValueOf != null) {
                    stringArray = gu5Var.f6165a.getResources().getStringArray(numValueOf.intValue());
                    if (stringArray == null) {
                        listAsList = null;
                    } else {
                        listAsList = Arrays.asList(stringArray);
                    }
                } else {
                    listAsList = null;
                }
                if (listAsList != null) {
                    jr5Var2.f8659z = listAsList;
                    break;
                }
                if (listAsList.isEmpty()) {
                    it = listAsList.iterator();
                    do {
                        if (it.hasNext()) {
                            jr5Var2.f8659z = listAsList;
                            break;
                        } else {
                            str3 = (String) it.next();
                            j46Var3 = gu5Var7.f6173x;
                            gu5.m4321k(j46Var3);
                        }
                    } while (j46Var3.m6280T0("safelisted event", str3));
                } else {
                    gu5.m4323m(cs5Var5);
                    cs5Var5.f3253z.m12035a("Safelisted event list is empty. Ignoring");
                }
                if (packageManager != null) {
                    jr5Var2.f8646C = rx1.m9693f(context2) ? 1 : 0;
                } else {
                    jr5Var2.f8646C = 0;
                }
                ((gu5) jr5Var2.f19021a).f6162R.incrementAndGet();
                jr5Var2.f18511b = true;
                ly5Var = new ly5(gu5Var5);
                ly5Var.m11057Q();
                gu5Var5.f6154J = ly5Var;
                if (!ly5Var.f18511b) {
                    C0522cg.m1953m("Can't initialize twice");
                    return;
                }
                ly5Var.f10274c = (JobScheduler) ((gu5) ly5Var.f19021a).f6165a.getSystemService("jobscheduler");
                ((gu5) ly5Var.f19021a).f6162R.incrementAndGet();
                ly5Var.f18511b = true;
                gu5.m4323m(cs5Var2);
                zr5Var = cs5Var2.f3243B;
                zr5Var2 = cs5Var2.f3242A;
                zr5Var3 = cs5Var2.f3244C;
                zr5Var4 = cs5Var2.f3248f;
                fh5Var.m3625U();
                zr5Var2.m12036b(161000L, "App measurement initialized, version");
                gu5.m4323m(cs5Var2);
                zr5Var2.m12035a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
                strM6579U = jr5Var.m6579U();
                if (j46Var4.m6304u0(strM6579U, fh5Var.f5057c)) {
                    gu5.m4323m(cs5Var2);
                    zr5Var2.m12035a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
                } else {
                    gu5.m4323m(cs5Var2);
                    zr5Var2.m12035a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strM6579U)));
                }
                gu5.m4323m(cs5Var2);
                zr5Var.m12035a("Debug-level message logging enabled");
                i2 = gu5Var5.f6160P;
                atomicInteger = gu5Var5.f6162R;
                if (i2 != atomicInteger.get()) {
                    gu5.m4323m(cs5Var2);
                    zr5Var4.m12037c(Integer.valueOf(gu5Var5.f6160P), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
                }
                gu5Var5.f6155K = true;
                j = gu5Var5.f6163S;
                zx5Var = gu5Var5.f6146B;
                au5 au5Var5 = gu5Var5.f6171v;
                gu5.m4323m(au5Var5);
                au5Var5.mo1242N();
                gu5.m4320j(gu5Var5.f6154J);
                iM7352T = gu5Var5.f6154J.m7352T();
                ze5.m11973a();
                zM3630Z = fh5Var.m3630Z(null, tq5.f16368P0);
                if (iM7352T == 2) {
                    z = true;
                } else {
                    z = false;
                }
                if (zM3630Z) {
                    j46Var4.mo1242N();
                    if (j46Var4.m6300m0() == 1) {
                        j46Var4.mo1242N();
                        IntentFilter intentFilter10 = new IntentFilter();
                        intentFilter10.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                        intentFilter10.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        z3 = z;
                        ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter10);
                        cs5 cs5Var115 = gu5Var6.f6170f;
                        gu5.m4323m(cs5Var115);
                        cs5Var115.f3243B.m12035a("Registered app receiver");
                        if (z3) {
                            gu5.m4320j(gu5Var5.f6154J);
                            gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
                        }
                    } else if (z) {
                        z = true;
                        j46Var4.mo1242N();
                        IntentFilter intentFilter11 = new IntentFilter();
                        intentFilter11.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                        intentFilter11.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                        z3 = z;
                        ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter11);
                        cs5 cs5Var116 = gu5Var6.f6170f;
                        gu5.m4323m(cs5Var116);
                        cs5Var116.f3243B.m12035a("Registered app receiver");
                        if (z3) {
                            gu5.m4320j(gu5Var5.f6154J);
                            gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
                        }
                    }
                } else if (z) {
                    z = true;
                    j46Var4.mo1242N();
                    IntentFilter intentFilter12 = new IntentFilter();
                    intentFilter12.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    intentFilter12.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                    z3 = z;
                    ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter12);
                    cs5 cs5Var117 = gu5Var6.f6170f;
                    gu5.m4323m(cs5Var117);
                    cs5Var117.f3243B.m12035a("Registered app receiver");
                    if (z3) {
                        gu5.m4320j(gu5Var5.f6154J);
                        gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
                    }
                }
                u11Var = bt5Var.f1748v;
                vv5VarM1643V = bt5Var.m1643V();
                int i10 = vv5VarM1643V.f17898b;
                pv5VarM3635e0 = fh5Var.m3635e0("google_analytics_default_allow_ad_storage", false);
                pv5VarM3635e1 = fh5Var.m3635e0("google_analytics_default_allow_analytics_storage", false);
                tv5Var = tv5.ANALYTICS_STORAGE;
                pv5Var = pv5.UNINITIALIZED;
                if (pv5VarM3635e0 == pv5Var) {
                    gu5Var2 = gu5Var5;
                    zr5Var5 = zr5Var4;
                    j46Var = j46Var4;
                    if (vv5.m10743l(-10, bt5Var.m1640S().getInt("consent_source", 100))) {
                        EnumMap enumMap7 = new EnumMap(tv5.class);
                        enumMap7.put(tv5.AD_STORAGE, pv5VarM3635e0);
                        enumMap7.put(tv5Var, pv5VarM3635e1);
                        vv5Var = new vv5(enumMap7, -10);
                    } else {
                        if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                            gu5.m4322l(zx5Var);
                            zx5Var.m12113k0(new vv5(-10), false);
                        }
                        vv5Var = null;
                    }
                } else {
                    gu5Var2 = gu5Var5;
                    zr5Var5 = zr5Var4;
                    j46Var = j46Var4;
                    if (vv5.m10743l(-10, bt5Var.m1640S().getInt("consent_source", 100))) {
                        EnumMap enumMap8 = new EnumMap(tv5.class);
                        enumMap8.put(tv5.AD_STORAGE, pv5VarM3635e0);
                        enumMap8.put(tv5Var, pv5VarM3635e1);
                        vv5Var = new vv5(enumMap8, -10);
                    } else {
                        if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                            gu5.m4322l(zx5Var);
                            zx5Var.m12113k0(new vv5(-10), false);
                        }
                        vv5Var = null;
                    }
                }
                if (vv5Var != null) {
                    gu5.m4322l(zx5Var);
                    zx5Var.m12113k0(vv5Var, true);
                    vv5Var2 = vv5Var;
                } else {
                    vv5Var2 = vv5VarM1643V;
                }
                gu5.m4322l(zx5Var);
                gu5Var3 = (gu5) zx5Var.f19021a;
                zx5Var.m12117o0(vv5Var2);
                bt5Var.mo1242N();
                int i11 = ik5.m4953b(bt5Var.m1640S().getString("dma_consent_settings", null)).f7282a;
                pv5VarM3635e2 = fh5Var.m3635e0("google_analytics_default_allow_ad_personalization_signals", true);
                if (pv5VarM3635e2 != pv5Var) {
                    gu5.m4323m(cs5Var2);
                    zr5Var3.m12036b(pv5VarM3635e2, "Default ad personalization consent from Manifest");
                }
                pv5VarM3635e3 = fh5Var.m3635e0("google_analytics_default_allow_ad_user_data", true);
                if (pv5VarM3635e3 == pv5Var) {
                    if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                        gu5.m4322l(zx5Var);
                        zx5Var.m12112j0(new ik5((Boolean) null, -10, (Boolean) null, (String) null), true);
                    }
                } else if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                    gu5.m4322l(zx5Var);
                    zx5Var.m12112j0(new ik5((Boolean) null, -10, (Boolean) null, (String) null), true);
                }
                boolM3632b0 = fh5Var.m3632b0("google_analytics_tcf_data_enabled");
                if (boolM3632b0 != null) {
                    gu5.m4323m(cs5Var2);
                    zr5Var.m12035a("TCF client enabled.");
                    gu5.m4322l(zx5Var);
                    zx5Var.mo1242N();
                    cs5 cs5Var118 = gu5Var3.f6170f;
                    gu5.m4323m(cs5Var118);
                    cs5Var118.f3243B.m12035a("Register tcfPrefChangeListener.");
                    if (zx5Var.f20820I == null) {
                        zx5Var.f20821J = new fw5(zx5Var, gu5Var3, 2);
                        zx5Var.f20820I = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: ux5
                            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str7) {
                                zx5 zx5Var2 = zx5Var;
                                zx5Var2.getClass();
                                if (Objects.equals(str7, "IABTCF_TCString") || Objects.equals(str7, "IABTCF_gdprApplies") || Objects.equals(str7, "IABTCF_EnableAdvertiserConsentMode")) {
                                    cs5 cs5Var119 = ((gu5) zx5Var2.f19021a).f6170f;
                                    gu5.m4323m(cs5Var119);
                                    cs5Var119.f3244C.m12035a("IABTCF_TCString change picked up in listener.");
                                    fw5 fw5Var = zx5Var2.f20821J;
                                    lh0.m7228k(fw5Var);
                                    fw5Var.m11325b(500L);
                                }
                            }
                        };
                    }
                    bt5 bt5Var13 = gu5Var3.f6169e;
                    gu5.m4321k(bt5Var13);
                    bt5Var13.m1641T().registerOnSharedPreferenceChangeListener(zx5Var.f20820I);
                    gu5.m4322l(zx5Var);
                    zx5Var.m12097U();
                } else {
                    gu5.m4323m(cs5Var2);
                    zr5Var.m12035a("TCF client enabled.");
                    gu5.m4322l(zx5Var);
                    zx5Var.mo1242N();
                    cs5 cs5Var119 = gu5Var3.f6170f;
                    gu5.m4323m(cs5Var119);
                    cs5Var119.f3243B.m12035a("Register tcfPrefChangeListener.");
                    if (zx5Var.f20820I == null) {
                        zx5Var.f20821J = new fw5(zx5Var, gu5Var3, 2);
                        zx5Var.f20820I = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: ux5
                            @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                            public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str7) {
                                zx5 zx5Var2 = zx5Var;
                                zx5Var2.getClass();
                                if (Objects.equals(str7, "IABTCF_TCString") || Objects.equals(str7, "IABTCF_gdprApplies") || Objects.equals(str7, "IABTCF_EnableAdvertiserConsentMode")) {
                                    cs5 cs5Var1110 = ((gu5) zx5Var2.f19021a).f6170f;
                                    gu5.m4323m(cs5Var1110);
                                    cs5Var1110.f3244C.m12035a("IABTCF_TCString change picked up in listener.");
                                    fw5 fw5Var = zx5Var2.f20821J;
                                    lh0.m7228k(fw5Var);
                                    fw5Var.m11325b(500L);
                                }
                            }
                        };
                    }
                    bt5 bt5Var14 = gu5Var3.f6169e;
                    gu5.m4321k(bt5Var14);
                    bt5Var14.m1641T().registerOnSharedPreferenceChangeListener(zx5Var.f20820I);
                    gu5.m4322l(zx5Var);
                    zx5Var.m12097U();
                }
                ws5Var = bt5Var.f1747f;
                if (ws5Var.m11090a() == 0) {
                    gu5.m4323m(cs5Var2);
                    zr5Var3.m12036b(Long.valueOf(j), "Persisting first open");
                    ws5Var.m11091b(j);
                }
                gu5.m4322l(zx5Var);
                v45Var = zx5Var.f20817F;
                if (v45Var.m10580i()) {
                    bt5 bt5Var15 = ((gu5) v45Var.f17465b).f6169e;
                    gu5.m4321k(bt5Var15);
                    bt5Var15.f1741L.m10238j(null);
                }
                if (gu5Var2.m4327h()) {
                    if (gu5Var2.m4325f()) {
                        j46Var2 = j46Var;
                        if (j46Var2.m6303s0("android.permission.INTERNET")) {
                            gu5.m4323m(cs5Var2);
                            zr5Var6 = zr5Var5;
                            zr5Var6.m12035a("App is missing INTERNET permission");
                        } else {
                            zr5Var6 = zr5Var5;
                        }
                        if (!j46Var2.m6303s0("android.permission.ACCESS_NETWORK_STATE")) {
                            gu5.m4323m(cs5Var2);
                            zr5Var6.m12035a("App is missing ACCESS_NETWORK_STATE permission");
                        }
                        gu5Var4 = gu5Var2;
                        context = gu5Var4.f6165a;
                        if (!cy4.m2831a(context).m11533c()) {
                            if (!j46.m6248K0(context)) {
                                gu5.m4323m(cs5Var2);
                                zr5Var6.m12035a("AppMeasurementReceiver not registered/enabled");
                            }
                            if (!j46.m6257j0(context)) {
                                gu5.m4323m(cs5Var2);
                                zr5Var6.m12035a("AppMeasurementService not registered/enabled");
                            }
                        }
                        gu5.m4323m(cs5Var2);
                        zr5Var6.m12035a("Uploading is not possible. App measurement disabled");
                    } else {
                        gu5Var4 = gu5Var2;
                        j46Var2 = j46Var;
                    }
                    cs5Var = cs5Var2;
                } else {
                    gu5Var4 = gu5Var2;
                    j46Var2 = j46Var;
                    if (TextUtils.isEmpty(gu5Var4.m4333r().m6580V())) {
                        String strM6580V9 = gu5Var4.m4333r().m6580V();
                        bt5Var.mo1242N();
                        String string6 = bt5Var.m1640S().getString("gmp_app_id", null);
                        zIsEmpty = TextUtils.isEmpty(strM6580V9);
                        boolean zIsEmpty6 = TextUtils.isEmpty(string6);
                        if (zIsEmpty) {
                            u11Var2 = u11Var;
                        } else {
                            u11Var2 = u11Var;
                        }
                        String strM6580V10 = gu5Var4.m4333r().m6580V();
                        bt5Var.mo1242N();
                        SharedPreferences.Editor editorEdit8 = bt5Var.m1640S().edit();
                        editorEdit8.putString("gmp_app_id", strM6580V10);
                        editorEdit8.apply();
                    } else {
                        u11Var2 = u11Var;
                    }
                    if (!bt5Var.m1643V().m10746i(tv5Var)) {
                        u11Var2.m10238j(null);
                    }
                    gu5.m4322l(zx5Var);
                    zx5Var.f20827v.set(u11Var2.m10237i());
                    gu5Var6.f6165a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                    cs5Var = cs5Var2;
                    if (!TextUtils.isEmpty(gu5Var4.m4333r().m6580V())) {
                        zM4325f = gu5Var4.m4325f();
                        sharedPreferences = bt5Var.f1744c;
                        if (sharedPreferences == null) {
                            zContains = false;
                        } else {
                            zContains = sharedPreferences.contains("deferred_analytics_collection");
                        }
                        if (!zContains) {
                            bt5Var.m1644W(!zM4325f);
                        }
                        if (zM4325f) {
                            gu5.m4322l(zx5Var);
                            zx5Var.m12103a0();
                        }
                        f26 f26Var6 = gu5Var4.f6172w;
                        gu5.m4322l(f26Var6);
                        f26Var6.f4750e.m10574b();
                        gu5Var4.m4331p().m94S(new AtomicReference());
                        gu5Var4.m4331p().m95T(bt5Var.f1743N.m1703t());
                    }
                }
                ze5.m11973a();
                if (fh5Var.m3630Z(null, tq5.f16368P0)) {
                    j46Var2.mo1242N();
                    if (j46Var2.m6300m0() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        long jIntValue6 = ((Integer) tq5.f16444w0.m9898a(null)).intValue();
                        long jNextInt6 = new Random().nextInt(5000);
                        gu5Var4.f6175z.getClass();
                        jMax = Math.max(500L, ((jIntValue6 * 1000) + jNextInt6) - SystemClock.elapsedRealtime());
                        if (jMax > 500) {
                            gu5.m4323m(cs5Var);
                            zr5Var3.m12036b(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                        }
                        gu5.m4322l(zx5Var);
                        zx5Var.mo1242N();
                        if (zx5Var.f20812A == null) {
                            zx5Var.f20812A = new fw5(zx5Var, gu5Var3, 0);
                        }
                        zx5Var.f20812A.m11325b(jMax);
                    }
                }
                bt5Var.f1733D.m10124b(true);
            }
            gu5.m4323m(cs5Var5);
            cs5Var5.f3248f.m12036b(cs5.m2778W(packageName), "PackageManager is null, app identity information might be inaccurate. appId");
            strM10781v = jr5Var2.f8645B;
            if (TextUtils.isEmpty(strM10781v)) {
                strM10781v = vx5.m10781v(context2, gu5Var7.f6149E);
            }
            if (!TextUtils.isEmpty(strM10781v)) {
                str4 = strM10781v;
            }
            jr5Var2.f8647D = str4;
            if (iM4326g == 0) {
                gu5.m4323m(cs5Var5);
                cs5Var5.f3244C.m12037c(jr5Var2.f8651c, jr5Var2.f8647D, "App measurement enabled for app package, google app id");
            }
        } catch (IllegalStateException e2) {
            gu5.m4323m(cs5Var5);
            cs5Var5.f3248f.m12037c(cs5.m2778W(packageName), e2, "Fetching Google App Id failed with exception. appId");
        }
        string = "Unknown";
        str = string;
        str2 = installerPackageName;
        i = Integer.MIN_VALUE;
        jr5Var2.f8651c = packageName;
        jr5Var2.f8654f = str2;
        jr5Var2.f8652d = str;
        jr5Var2.f8653e = i;
        jr5Var2.f8655v = string;
        jr5Var2.f8656w = 0L;
        iM4326g = gu5Var7.m4326g();
        if (iM4326g == 0) {
            gu5.m4323m(cs5Var5);
            cs5Var5.f3244C.m12035a("App measurement collection enabled");
        } else if (iM4326g == 1) {
            gu5.m4323m(cs5Var5);
            cs5Var5.f3242A.m12035a("App measurement deactivated via the manifest");
        } else if (iM4326g == 3) {
            gu5.m4323m(cs5Var5);
            cs5Var5.f3242A.m12035a("App measurement disabled by setAnalyticsCollectionEnabled(false)");
        } else if (iM4326g == 4) {
            gu5.m4323m(cs5Var5);
            cs5Var5.f3242A.m12035a("App measurement disabled via the manifest");
        } else if (iM4326g == 6) {
            gu5.m4323m(cs5Var5);
            cs5Var5.f3253z.m12035a("App measurement deactivated via resources. This method is being deprecated. Please refer to https://firebase.google.com/support/guides/disable-analytics");
        } else if (iM4326g == 7) {
            gu5.m4323m(cs5Var5);
            cs5Var5.f3242A.m12035a("App measurement disabled via the global data collection setting");
        } else if (iM4326g != 8) {
            gu5.m4323m(cs5Var5);
            cs5Var5.f3242A.m12035a("App measurement disabled");
            gu5.m4323m(cs5Var5);
            cs5Var5.f3249v.m12035a("Invalid scion state in identity");
        } else {
            gu5.m4323m(cs5Var5);
            cs5Var5.f3242A.m12035a("App measurement disabled due to denied storage consent");
        }
        jr5Var2.f8647D = "";
        jr5Var2.f8659z = null;
        fh5 fh5Var4 = gu5Var7.f6168d;
        gu5Var = (gu5) fh5Var4.f19021a;
        lh0.m7225h("analytics.safelisted_events");
        bundleM3631a0 = fh5Var4.m3631a0();
        if (bundleM3631a0 != null) {
            if (bundleM3631a0.containsKey("analytics.safelisted_events")) {
                numValueOf = Integer.valueOf(bundleM3631a0.getInt("analytics.safelisted_events"));
            }
            if (numValueOf != null) {
                stringArray = gu5Var.f6165a.getResources().getStringArray(numValueOf.intValue());
                if (stringArray == null) {
                    listAsList = null;
                } else {
                    listAsList = Arrays.asList(stringArray);
                }
            } else {
                listAsList = null;
            }
            if (listAsList != null) {
                jr5Var2.f8659z = listAsList;
                break;
            }
            if (listAsList.isEmpty()) {
                it = listAsList.iterator();
                do {
                    if (it.hasNext()) {
                        jr5Var2.f8659z = listAsList;
                        break;
                    } else {
                        str3 = (String) it.next();
                        j46Var3 = gu5Var7.f6173x;
                        gu5.m4321k(j46Var3);
                    }
                } while (j46Var3.m6280T0("safelisted event", str3));
            } else {
                gu5.m4323m(cs5Var5);
                cs5Var5.f3253z.m12035a("Safelisted event list is empty. Ignoring");
            }
            if (packageManager != null) {
                jr5Var2.f8646C = rx1.m9693f(context2) ? 1 : 0;
            } else {
                jr5Var2.f8646C = 0;
            }
            ((gu5) jr5Var2.f19021a).f6162R.incrementAndGet();
            jr5Var2.f18511b = true;
            ly5Var = new ly5(gu5Var5);
            ly5Var.m11057Q();
            gu5Var5.f6154J = ly5Var;
            if (!ly5Var.f18511b) {
                C0522cg.m1953m("Can't initialize twice");
                return;
            }
            ly5Var.f10274c = (JobScheduler) ((gu5) ly5Var.f19021a).f6165a.getSystemService("jobscheduler");
            ((gu5) ly5Var.f19021a).f6162R.incrementAndGet();
            ly5Var.f18511b = true;
            gu5.m4323m(cs5Var2);
            zr5Var = cs5Var2.f3243B;
            zr5Var2 = cs5Var2.f3242A;
            zr5Var3 = cs5Var2.f3244C;
            zr5Var4 = cs5Var2.f3248f;
            fh5Var.m3625U();
            zr5Var2.m12036b(161000L, "App measurement initialized, version");
            gu5.m4323m(cs5Var2);
            zr5Var2.m12035a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
            strM6579U = jr5Var.m6579U();
            if (j46Var4.m6304u0(strM6579U, fh5Var.f5057c)) {
                gu5.m4323m(cs5Var2);
                zr5Var2.m12035a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
            } else {
                gu5.m4323m(cs5Var2);
                zr5Var2.m12035a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strM6579U)));
            }
            gu5.m4323m(cs5Var2);
            zr5Var.m12035a("Debug-level message logging enabled");
            i2 = gu5Var5.f6160P;
            atomicInteger = gu5Var5.f6162R;
            if (i2 != atomicInteger.get()) {
                gu5.m4323m(cs5Var2);
                zr5Var4.m12037c(Integer.valueOf(gu5Var5.f6160P), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
            }
            gu5Var5.f6155K = true;
            j = gu5Var5.f6163S;
            zx5Var = gu5Var5.f6146B;
            au5 au5Var6 = gu5Var5.f6171v;
            gu5.m4323m(au5Var6);
            au5Var6.mo1242N();
            gu5.m4320j(gu5Var5.f6154J);
            iM7352T = gu5Var5.f6154J.m7352T();
            ze5.m11973a();
            zM3630Z = fh5Var.m3630Z(null, tq5.f16368P0);
            if (iM7352T == 2) {
                z = true;
            } else {
                z = false;
            }
            if (zM3630Z) {
                j46Var4.mo1242N();
                if (j46Var4.m6300m0() == 1) {
                    j46Var4.mo1242N();
                    IntentFilter intentFilter13 = new IntentFilter();
                    intentFilter13.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    intentFilter13.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                    z3 = z;
                    ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter13);
                    cs5 cs5Var1110 = gu5Var6.f6170f;
                    gu5.m4323m(cs5Var1110);
                    cs5Var1110.f3243B.m12035a("Registered app receiver");
                    if (z3) {
                        gu5.m4320j(gu5Var5.f6154J);
                        gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
                    }
                } else if (z) {
                    z = true;
                    j46Var4.mo1242N();
                    IntentFilter intentFilter14 = new IntentFilter();
                    intentFilter14.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                    intentFilter14.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                    z3 = z;
                    ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter14);
                    cs5 cs5Var1111 = gu5Var6.f6170f;
                    gu5.m4323m(cs5Var1111);
                    cs5Var1111.f3243B.m12035a("Registered app receiver");
                    if (z3) {
                        gu5.m4320j(gu5Var5.f6154J);
                        gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
                    }
                }
            } else if (z) {
                z = true;
                j46Var4.mo1242N();
                IntentFilter intentFilter15 = new IntentFilter();
                intentFilter15.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                intentFilter15.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                z3 = z;
                ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter15);
                cs5 cs5Var1112 = gu5Var6.f6170f;
                gu5.m4323m(cs5Var1112);
                cs5Var1112.f3243B.m12035a("Registered app receiver");
                if (z3) {
                    gu5.m4320j(gu5Var5.f6154J);
                    gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
                }
            }
            u11Var = bt5Var.f1748v;
            vv5VarM1643V = bt5Var.m1643V();
            int i12 = vv5VarM1643V.f17898b;
            pv5VarM3635e0 = fh5Var.m3635e0("google_analytics_default_allow_ad_storage", false);
            pv5VarM3635e1 = fh5Var.m3635e0("google_analytics_default_allow_analytics_storage", false);
            tv5Var = tv5.ANALYTICS_STORAGE;
            pv5Var = pv5.UNINITIALIZED;
            if (pv5VarM3635e0 == pv5Var) {
                gu5Var2 = gu5Var5;
                zr5Var5 = zr5Var4;
                j46Var = j46Var4;
                if (vv5.m10743l(-10, bt5Var.m1640S().getInt("consent_source", 100))) {
                    EnumMap enumMap9 = new EnumMap(tv5.class);
                    enumMap9.put(tv5.AD_STORAGE, pv5VarM3635e0);
                    enumMap9.put(tv5Var, pv5VarM3635e1);
                    vv5Var = new vv5(enumMap9, -10);
                } else {
                    if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                        gu5.m4322l(zx5Var);
                        zx5Var.m12113k0(new vv5(-10), false);
                    }
                    vv5Var = null;
                }
            } else {
                gu5Var2 = gu5Var5;
                zr5Var5 = zr5Var4;
                j46Var = j46Var4;
                if (vv5.m10743l(-10, bt5Var.m1640S().getInt("consent_source", 100))) {
                    EnumMap enumMap10 = new EnumMap(tv5.class);
                    enumMap10.put(tv5.AD_STORAGE, pv5VarM3635e0);
                    enumMap10.put(tv5Var, pv5VarM3635e1);
                    vv5Var = new vv5(enumMap10, -10);
                } else {
                    if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                        gu5.m4322l(zx5Var);
                        zx5Var.m12113k0(new vv5(-10), false);
                    }
                    vv5Var = null;
                }
            }
            if (vv5Var != null) {
                gu5.m4322l(zx5Var);
                zx5Var.m12113k0(vv5Var, true);
                vv5Var2 = vv5Var;
            } else {
                vv5Var2 = vv5VarM1643V;
            }
            gu5.m4322l(zx5Var);
            gu5Var3 = (gu5) zx5Var.f19021a;
            zx5Var.m12117o0(vv5Var2);
            bt5Var.mo1242N();
            int i13 = ik5.m4953b(bt5Var.m1640S().getString("dma_consent_settings", null)).f7282a;
            pv5VarM3635e2 = fh5Var.m3635e0("google_analytics_default_allow_ad_personalization_signals", true);
            if (pv5VarM3635e2 != pv5Var) {
                gu5.m4323m(cs5Var2);
                zr5Var3.m12036b(pv5VarM3635e2, "Default ad personalization consent from Manifest");
            }
            pv5VarM3635e3 = fh5Var.m3635e0("google_analytics_default_allow_ad_user_data", true);
            if (pv5VarM3635e3 == pv5Var) {
                if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                    gu5.m4322l(zx5Var);
                    zx5Var.m12112j0(new ik5((Boolean) null, -10, (Boolean) null, (String) null), true);
                }
            } else if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                gu5.m4322l(zx5Var);
                zx5Var.m12112j0(new ik5((Boolean) null, -10, (Boolean) null, (String) null), true);
            }
            boolM3632b0 = fh5Var.m3632b0("google_analytics_tcf_data_enabled");
            if (boolM3632b0 != null) {
                gu5.m4323m(cs5Var2);
                zr5Var.m12035a("TCF client enabled.");
                gu5.m4322l(zx5Var);
                zx5Var.mo1242N();
                cs5 cs5Var1113 = gu5Var3.f6170f;
                gu5.m4323m(cs5Var1113);
                cs5Var1113.f3243B.m12035a("Register tcfPrefChangeListener.");
                if (zx5Var.f20820I == null) {
                    zx5Var.f20821J = new fw5(zx5Var, gu5Var3, 2);
                    zx5Var.f20820I = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: ux5
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str7) {
                            zx5 zx5Var2 = zx5Var;
                            zx5Var2.getClass();
                            if (Objects.equals(str7, "IABTCF_TCString") || Objects.equals(str7, "IABTCF_gdprApplies") || Objects.equals(str7, "IABTCF_EnableAdvertiserConsentMode")) {
                                cs5 cs5Var1114 = ((gu5) zx5Var2.f19021a).f6170f;
                                gu5.m4323m(cs5Var1114);
                                cs5Var1114.f3244C.m12035a("IABTCF_TCString change picked up in listener.");
                                fw5 fw5Var = zx5Var2.f20821J;
                                lh0.m7228k(fw5Var);
                                fw5Var.m11325b(500L);
                            }
                        }
                    };
                }
                bt5 bt5Var16 = gu5Var3.f6169e;
                gu5.m4321k(bt5Var16);
                bt5Var16.m1641T().registerOnSharedPreferenceChangeListener(zx5Var.f20820I);
                gu5.m4322l(zx5Var);
                zx5Var.m12097U();
            } else {
                gu5.m4323m(cs5Var2);
                zr5Var.m12035a("TCF client enabled.");
                gu5.m4322l(zx5Var);
                zx5Var.mo1242N();
                cs5 cs5Var1114 = gu5Var3.f6170f;
                gu5.m4323m(cs5Var1114);
                cs5Var1114.f3243B.m12035a("Register tcfPrefChangeListener.");
                if (zx5Var.f20820I == null) {
                    zx5Var.f20821J = new fw5(zx5Var, gu5Var3, 2);
                    zx5Var.f20820I = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: ux5
                        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                        public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str7) {
                            zx5 zx5Var2 = zx5Var;
                            zx5Var2.getClass();
                            if (Objects.equals(str7, "IABTCF_TCString") || Objects.equals(str7, "IABTCF_gdprApplies") || Objects.equals(str7, "IABTCF_EnableAdvertiserConsentMode")) {
                                cs5 cs5Var1115 = ((gu5) zx5Var2.f19021a).f6170f;
                                gu5.m4323m(cs5Var1115);
                                cs5Var1115.f3244C.m12035a("IABTCF_TCString change picked up in listener.");
                                fw5 fw5Var = zx5Var2.f20821J;
                                lh0.m7228k(fw5Var);
                                fw5Var.m11325b(500L);
                            }
                        }
                    };
                }
                bt5 bt5Var17 = gu5Var3.f6169e;
                gu5.m4321k(bt5Var17);
                bt5Var17.m1641T().registerOnSharedPreferenceChangeListener(zx5Var.f20820I);
                gu5.m4322l(zx5Var);
                zx5Var.m12097U();
            }
            ws5Var = bt5Var.f1747f;
            if (ws5Var.m11090a() == 0) {
                gu5.m4323m(cs5Var2);
                zr5Var3.m12036b(Long.valueOf(j), "Persisting first open");
                ws5Var.m11091b(j);
            }
            gu5.m4322l(zx5Var);
            v45Var = zx5Var.f20817F;
            if (v45Var.m10580i()) {
                bt5 bt5Var18 = ((gu5) v45Var.f17465b).f6169e;
                gu5.m4321k(bt5Var18);
                bt5Var18.f1741L.m10238j(null);
            }
            if (gu5Var2.m4327h()) {
                if (gu5Var2.m4325f()) {
                    j46Var2 = j46Var;
                    if (j46Var2.m6303s0("android.permission.INTERNET")) {
                        gu5.m4323m(cs5Var2);
                        zr5Var6 = zr5Var5;
                        zr5Var6.m12035a("App is missing INTERNET permission");
                    } else {
                        zr5Var6 = zr5Var5;
                    }
                    if (!j46Var2.m6303s0("android.permission.ACCESS_NETWORK_STATE")) {
                        gu5.m4323m(cs5Var2);
                        zr5Var6.m12035a("App is missing ACCESS_NETWORK_STATE permission");
                    }
                    gu5Var4 = gu5Var2;
                    context = gu5Var4.f6165a;
                    if (!cy4.m2831a(context).m11533c()) {
                        if (!j46.m6248K0(context)) {
                            gu5.m4323m(cs5Var2);
                            zr5Var6.m12035a("AppMeasurementReceiver not registered/enabled");
                        }
                        if (!j46.m6257j0(context)) {
                            gu5.m4323m(cs5Var2);
                            zr5Var6.m12035a("AppMeasurementService not registered/enabled");
                        }
                    }
                    gu5.m4323m(cs5Var2);
                    zr5Var6.m12035a("Uploading is not possible. App measurement disabled");
                } else {
                    gu5Var4 = gu5Var2;
                    j46Var2 = j46Var;
                }
                cs5Var = cs5Var2;
            } else {
                gu5Var4 = gu5Var2;
                j46Var2 = j46Var;
                if (TextUtils.isEmpty(gu5Var4.m4333r().m6580V())) {
                    String strM6580V11 = gu5Var4.m4333r().m6580V();
                    bt5Var.mo1242N();
                    String string7 = bt5Var.m1640S().getString("gmp_app_id", null);
                    zIsEmpty = TextUtils.isEmpty(strM6580V11);
                    boolean zIsEmpty7 = TextUtils.isEmpty(string7);
                    if (zIsEmpty) {
                        u11Var2 = u11Var;
                    } else {
                        u11Var2 = u11Var;
                    }
                    String strM6580V12 = gu5Var4.m4333r().m6580V();
                    bt5Var.mo1242N();
                    SharedPreferences.Editor editorEdit9 = bt5Var.m1640S().edit();
                    editorEdit9.putString("gmp_app_id", strM6580V12);
                    editorEdit9.apply();
                } else {
                    u11Var2 = u11Var;
                }
                if (!bt5Var.m1643V().m10746i(tv5Var)) {
                    u11Var2.m10238j(null);
                }
                gu5.m4322l(zx5Var);
                zx5Var.f20827v.set(u11Var2.m10237i());
                gu5Var6.f6165a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
                cs5Var = cs5Var2;
                if (!TextUtils.isEmpty(gu5Var4.m4333r().m6580V())) {
                    zM4325f = gu5Var4.m4325f();
                    sharedPreferences = bt5Var.f1744c;
                    if (sharedPreferences == null) {
                        zContains = false;
                    } else {
                        zContains = sharedPreferences.contains("deferred_analytics_collection");
                    }
                    if (!zContains) {
                        bt5Var.m1644W(!zM4325f);
                    }
                    if (zM4325f) {
                        gu5.m4322l(zx5Var);
                        zx5Var.m12103a0();
                    }
                    f26 f26Var7 = gu5Var4.f6172w;
                    gu5.m4322l(f26Var7);
                    f26Var7.f4750e.m10574b();
                    gu5Var4.m4331p().m94S(new AtomicReference());
                    gu5Var4.m4331p().m95T(bt5Var.f1743N.m1703t());
                }
            }
            ze5.m11973a();
            if (fh5Var.m3630Z(null, tq5.f16368P0)) {
                j46Var2.mo1242N();
                if (j46Var2.m6300m0() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    long jIntValue7 = ((Integer) tq5.f16444w0.m9898a(null)).intValue();
                    long jNextInt7 = new Random().nextInt(5000);
                    gu5Var4.f6175z.getClass();
                    jMax = Math.max(500L, ((jIntValue7 * 1000) + jNextInt7) - SystemClock.elapsedRealtime());
                    if (jMax > 500) {
                        gu5.m4323m(cs5Var);
                        zr5Var3.m12036b(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                    }
                    gu5.m4322l(zx5Var);
                    zx5Var.mo1242N();
                    if (zx5Var.f20812A == null) {
                        zx5Var.f20812A = new fw5(zx5Var, gu5Var3, 0);
                    }
                    zx5Var.f20812A.m11325b(jMax);
                }
            }
            bt5Var.f1733D.m10124b(true);
        }
        cs5 cs5Var1115 = gu5Var.f6170f;
        gu5.m4323m(cs5Var1115);
        cs5Var1115.f3248f.m12035a("Failed to load metadata: Metadata bundle is null");
        numValueOf = null;
        if (numValueOf != null) {
            stringArray = gu5Var.f6165a.getResources().getStringArray(numValueOf.intValue());
            if (stringArray == null) {
                listAsList = null;
            } else {
                listAsList = Arrays.asList(stringArray);
            }
        } else {
            listAsList = null;
        }
        if (listAsList != null) {
            jr5Var2.f8659z = listAsList;
            break;
        }
        if (listAsList.isEmpty()) {
            it = listAsList.iterator();
            do {
                if (it.hasNext()) {
                    jr5Var2.f8659z = listAsList;
                    break;
                } else {
                    str3 = (String) it.next();
                    j46Var3 = gu5Var7.f6173x;
                    gu5.m4321k(j46Var3);
                }
            } while (j46Var3.m6280T0("safelisted event", str3));
        } else {
            gu5.m4323m(cs5Var5);
            cs5Var5.f3253z.m12035a("Safelisted event list is empty. Ignoring");
        }
        if (packageManager != null) {
            jr5Var2.f8646C = rx1.m9693f(context2) ? 1 : 0;
        } else {
            jr5Var2.f8646C = 0;
        }
        ((gu5) jr5Var2.f19021a).f6162R.incrementAndGet();
        jr5Var2.f18511b = true;
        ly5Var = new ly5(gu5Var5);
        ly5Var.m11057Q();
        gu5Var5.f6154J = ly5Var;
        if (!ly5Var.f18511b) {
            C0522cg.m1953m("Can't initialize twice");
            return;
        }
        ly5Var.f10274c = (JobScheduler) ((gu5) ly5Var.f19021a).f6165a.getSystemService("jobscheduler");
        ((gu5) ly5Var.f19021a).f6162R.incrementAndGet();
        ly5Var.f18511b = true;
        gu5.m4323m(cs5Var2);
        zr5Var = cs5Var2.f3243B;
        zr5Var2 = cs5Var2.f3242A;
        zr5Var3 = cs5Var2.f3244C;
        zr5Var4 = cs5Var2.f3248f;
        fh5Var.m3625U();
        zr5Var2.m12036b(161000L, "App measurement initialized, version");
        gu5.m4323m(cs5Var2);
        zr5Var2.m12035a("To enable debug logging run: adb shell setprop log.tag.FA VERBOSE");
        strM6579U = jr5Var.m6579U();
        if (j46Var4.m6304u0(strM6579U, fh5Var.f5057c)) {
            gu5.m4323m(cs5Var2);
            zr5Var2.m12035a("Faster debug mode event logging enabled. To disable, run:\n  adb shell setprop debug.firebase.analytics.app .none.");
        } else {
            gu5.m4323m(cs5Var2);
            zr5Var2.m12035a("To enable faster debug mode event logging run:\n  adb shell setprop debug.firebase.analytics.app ".concat(String.valueOf(strM6579U)));
        }
        gu5.m4323m(cs5Var2);
        zr5Var.m12035a("Debug-level message logging enabled");
        i2 = gu5Var5.f6160P;
        atomicInteger = gu5Var5.f6162R;
        if (i2 != atomicInteger.get()) {
            gu5.m4323m(cs5Var2);
            zr5Var4.m12037c(Integer.valueOf(gu5Var5.f6160P), Integer.valueOf(atomicInteger.get()), "Not all components initialized");
        }
        gu5Var5.f6155K = true;
        j = gu5Var5.f6163S;
        zx5Var = gu5Var5.f6146B;
        au5 au5Var7 = gu5Var5.f6171v;
        gu5.m4323m(au5Var7);
        au5Var7.mo1242N();
        gu5.m4320j(gu5Var5.f6154J);
        iM7352T = gu5Var5.f6154J.m7352T();
        ze5.m11973a();
        zM3630Z = fh5Var.m3630Z(null, tq5.f16368P0);
        if (iM7352T == 2) {
            z = true;
        } else {
            z = false;
        }
        if (zM3630Z) {
            j46Var4.mo1242N();
            if (j46Var4.m6300m0() == 1) {
                j46Var4.mo1242N();
                IntentFilter intentFilter16 = new IntentFilter();
                intentFilter16.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                intentFilter16.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                z3 = z;
                ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter16);
                cs5 cs5Var1116 = gu5Var6.f6170f;
                gu5.m4323m(cs5Var1116);
                cs5Var1116.f3243B.m12035a("Registered app receiver");
                if (z3) {
                    gu5.m4320j(gu5Var5.f6154J);
                    gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
                }
            } else if (z) {
                z = true;
                j46Var4.mo1242N();
                IntentFilter intentFilter17 = new IntentFilter();
                intentFilter17.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
                intentFilter17.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
                z3 = z;
                ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter17);
                cs5 cs5Var1117 = gu5Var6.f6170f;
                gu5.m4323m(cs5Var1117);
                cs5Var1117.f3243B.m12035a("Registered app receiver");
                if (z3) {
                    gu5.m4320j(gu5Var5.f6154J);
                    gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
                }
            }
        } else if (z) {
            z = true;
            j46Var4.mo1242N();
            IntentFilter intentFilter18 = new IntentFilter();
            intentFilter18.addAction("com.google.android.gms.measurement.TRIGGERS_AVAILABLE");
            intentFilter18.addAction("com.google.android.gms.measurement.BATCHES_AVAILABLE");
            z3 = z;
            ym4.m11668A(gu5Var6.f6165a, new zzw(gu5Var6), intentFilter18);
            cs5 cs5Var1118 = gu5Var6.f6170f;
            gu5.m4323m(cs5Var1118);
            cs5Var1118.f3243B.m12035a("Registered app receiver");
            if (z3) {
                gu5.m4320j(gu5Var5.f6154J);
                gu5Var5.f6154J.m7351S(((Long) tq5.f16341C.m9898a(null)).longValue());
            }
        }
        u11Var = bt5Var.f1748v;
        vv5VarM1643V = bt5Var.m1643V();
        int i14 = vv5VarM1643V.f17898b;
        pv5VarM3635e0 = fh5Var.m3635e0("google_analytics_default_allow_ad_storage", false);
        pv5VarM3635e1 = fh5Var.m3635e0("google_analytics_default_allow_analytics_storage", false);
        tv5Var = tv5.ANALYTICS_STORAGE;
        pv5Var = pv5.UNINITIALIZED;
        if (pv5VarM3635e0 == pv5Var) {
            gu5Var2 = gu5Var5;
            zr5Var5 = zr5Var4;
            j46Var = j46Var4;
            if (vv5.m10743l(-10, bt5Var.m1640S().getInt("consent_source", 100))) {
                EnumMap enumMap11 = new EnumMap(tv5.class);
                enumMap11.put(tv5.AD_STORAGE, pv5VarM3635e0);
                enumMap11.put(tv5Var, pv5VarM3635e1);
                vv5Var = new vv5(enumMap11, -10);
            } else {
                if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                    gu5.m4322l(zx5Var);
                    zx5Var.m12113k0(new vv5(-10), false);
                }
                vv5Var = null;
            }
        } else {
            gu5Var2 = gu5Var5;
            zr5Var5 = zr5Var4;
            j46Var = j46Var4;
            if (vv5.m10743l(-10, bt5Var.m1640S().getInt("consent_source", 100))) {
                EnumMap enumMap12 = new EnumMap(tv5.class);
                enumMap12.put(tv5.AD_STORAGE, pv5VarM3635e0);
                enumMap12.put(tv5Var, pv5VarM3635e1);
                vv5Var = new vv5(enumMap12, -10);
            } else {
                if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                    gu5.m4322l(zx5Var);
                    zx5Var.m12113k0(new vv5(-10), false);
                }
                vv5Var = null;
            }
        }
        if (vv5Var != null) {
            gu5.m4322l(zx5Var);
            zx5Var.m12113k0(vv5Var, true);
            vv5Var2 = vv5Var;
        } else {
            vv5Var2 = vv5VarM1643V;
        }
        gu5.m4322l(zx5Var);
        gu5Var3 = (gu5) zx5Var.f19021a;
        zx5Var.m12117o0(vv5Var2);
        bt5Var.mo1242N();
        int i15 = ik5.m4953b(bt5Var.m1640S().getString("dma_consent_settings", null)).f7282a;
        pv5VarM3635e2 = fh5Var.m3635e0("google_analytics_default_allow_ad_personalization_signals", true);
        if (pv5VarM3635e2 != pv5Var) {
            gu5.m4323m(cs5Var2);
            zr5Var3.m12036b(pv5VarM3635e2, "Default ad personalization consent from Manifest");
        }
        pv5VarM3635e3 = fh5Var.m3635e0("google_analytics_default_allow_ad_user_data", true);
        if (pv5VarM3635e3 == pv5Var) {
            if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
                gu5.m4322l(zx5Var);
                zx5Var.m12112j0(new ik5((Boolean) null, -10, (Boolean) null, (String) null), true);
            }
        } else if (!TextUtils.isEmpty(gu5Var2.m4333r().m6580V())) {
            gu5.m4322l(zx5Var);
            zx5Var.m12112j0(new ik5((Boolean) null, -10, (Boolean) null, (String) null), true);
        }
        boolM3632b0 = fh5Var.m3632b0("google_analytics_tcf_data_enabled");
        if (boolM3632b0 != null) {
            gu5.m4323m(cs5Var2);
            zr5Var.m12035a("TCF client enabled.");
            gu5.m4322l(zx5Var);
            zx5Var.mo1242N();
            cs5 cs5Var1119 = gu5Var3.f6170f;
            gu5.m4323m(cs5Var1119);
            cs5Var1119.f3243B.m12035a("Register tcfPrefChangeListener.");
            if (zx5Var.f20820I == null) {
                zx5Var.f20821J = new fw5(zx5Var, gu5Var3, 2);
                zx5Var.f20820I = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: ux5
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str7) {
                        zx5 zx5Var2 = zx5Var;
                        zx5Var2.getClass();
                        if (Objects.equals(str7, "IABTCF_TCString") || Objects.equals(str7, "IABTCF_gdprApplies") || Objects.equals(str7, "IABTCF_EnableAdvertiserConsentMode")) {
                            cs5 cs5Var11110 = ((gu5) zx5Var2.f19021a).f6170f;
                            gu5.m4323m(cs5Var11110);
                            cs5Var11110.f3244C.m12035a("IABTCF_TCString change picked up in listener.");
                            fw5 fw5Var = zx5Var2.f20821J;
                            lh0.m7228k(fw5Var);
                            fw5Var.m11325b(500L);
                        }
                    }
                };
            }
            bt5 bt5Var19 = gu5Var3.f6169e;
            gu5.m4321k(bt5Var19);
            bt5Var19.m1641T().registerOnSharedPreferenceChangeListener(zx5Var.f20820I);
            gu5.m4322l(zx5Var);
            zx5Var.m12097U();
        } else {
            gu5.m4323m(cs5Var2);
            zr5Var.m12035a("TCF client enabled.");
            gu5.m4322l(zx5Var);
            zx5Var.mo1242N();
            cs5 cs5Var11110 = gu5Var3.f6170f;
            gu5.m4323m(cs5Var11110);
            cs5Var11110.f3243B.m12035a("Register tcfPrefChangeListener.");
            if (zx5Var.f20820I == null) {
                zx5Var.f20821J = new fw5(zx5Var, gu5Var3, 2);
                zx5Var.f20820I = new SharedPreferences.OnSharedPreferenceChangeListener() { // from class: ux5
                    @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
                    public final void onSharedPreferenceChanged(SharedPreferences sharedPreferences3, String str7) {
                        zx5 zx5Var2 = zx5Var;
                        zx5Var2.getClass();
                        if (Objects.equals(str7, "IABTCF_TCString") || Objects.equals(str7, "IABTCF_gdprApplies") || Objects.equals(str7, "IABTCF_EnableAdvertiserConsentMode")) {
                            cs5 cs5Var11111 = ((gu5) zx5Var2.f19021a).f6170f;
                            gu5.m4323m(cs5Var11111);
                            cs5Var11111.f3244C.m12035a("IABTCF_TCString change picked up in listener.");
                            fw5 fw5Var = zx5Var2.f20821J;
                            lh0.m7228k(fw5Var);
                            fw5Var.m11325b(500L);
                        }
                    }
                };
            }
            bt5 bt5Var110 = gu5Var3.f6169e;
            gu5.m4321k(bt5Var110);
            bt5Var110.m1641T().registerOnSharedPreferenceChangeListener(zx5Var.f20820I);
            gu5.m4322l(zx5Var);
            zx5Var.m12097U();
        }
        ws5Var = bt5Var.f1747f;
        if (ws5Var.m11090a() == 0) {
            gu5.m4323m(cs5Var2);
            zr5Var3.m12036b(Long.valueOf(j), "Persisting first open");
            ws5Var.m11091b(j);
        }
        gu5.m4322l(zx5Var);
        v45Var = zx5Var.f20817F;
        if (v45Var.m10580i()) {
            bt5 bt5Var111 = ((gu5) v45Var.f17465b).f6169e;
            gu5.m4321k(bt5Var111);
            bt5Var111.f1741L.m10238j(null);
        }
        if (gu5Var2.m4327h()) {
            if (gu5Var2.m4325f()) {
                j46Var2 = j46Var;
                if (j46Var2.m6303s0("android.permission.INTERNET")) {
                    gu5.m4323m(cs5Var2);
                    zr5Var6 = zr5Var5;
                    zr5Var6.m12035a("App is missing INTERNET permission");
                } else {
                    zr5Var6 = zr5Var5;
                }
                if (!j46Var2.m6303s0("android.permission.ACCESS_NETWORK_STATE")) {
                    gu5.m4323m(cs5Var2);
                    zr5Var6.m12035a("App is missing ACCESS_NETWORK_STATE permission");
                }
                gu5Var4 = gu5Var2;
                context = gu5Var4.f6165a;
                if (!cy4.m2831a(context).m11533c()) {
                    if (!j46.m6248K0(context)) {
                        gu5.m4323m(cs5Var2);
                        zr5Var6.m12035a("AppMeasurementReceiver not registered/enabled");
                    }
                    if (!j46.m6257j0(context)) {
                        gu5.m4323m(cs5Var2);
                        zr5Var6.m12035a("AppMeasurementService not registered/enabled");
                    }
                }
                gu5.m4323m(cs5Var2);
                zr5Var6.m12035a("Uploading is not possible. App measurement disabled");
            } else {
                gu5Var4 = gu5Var2;
                j46Var2 = j46Var;
            }
            cs5Var = cs5Var2;
        } else {
            gu5Var4 = gu5Var2;
            j46Var2 = j46Var;
            if (TextUtils.isEmpty(gu5Var4.m4333r().m6580V())) {
                String strM6580V13 = gu5Var4.m4333r().m6580V();
                bt5Var.mo1242N();
                String string8 = bt5Var.m1640S().getString("gmp_app_id", null);
                zIsEmpty = TextUtils.isEmpty(strM6580V13);
                boolean zIsEmpty8 = TextUtils.isEmpty(string8);
                if (zIsEmpty) {
                    u11Var2 = u11Var;
                } else {
                    u11Var2 = u11Var;
                }
                String strM6580V14 = gu5Var4.m4333r().m6580V();
                bt5Var.mo1242N();
                SharedPreferences.Editor editorEdit10 = bt5Var.m1640S().edit();
                editorEdit10.putString("gmp_app_id", strM6580V14);
                editorEdit10.apply();
            } else {
                u11Var2 = u11Var;
            }
            if (!bt5Var.m1643V().m10746i(tv5Var)) {
                u11Var2.m10238j(null);
            }
            gu5.m4322l(zx5Var);
            zx5Var.f20827v.set(u11Var2.m10237i());
            gu5Var6.f6165a.getClassLoader().loadClass("com.google.firebase.remoteconfig.FirebaseRemoteConfig");
            cs5Var = cs5Var2;
            if (!TextUtils.isEmpty(gu5Var4.m4333r().m6580V())) {
                zM4325f = gu5Var4.m4325f();
                sharedPreferences = bt5Var.f1744c;
                if (sharedPreferences == null) {
                    zContains = false;
                } else {
                    zContains = sharedPreferences.contains("deferred_analytics_collection");
                }
                if (!zContains) {
                    bt5Var.m1644W(!zM4325f);
                }
                if (zM4325f) {
                    gu5.m4322l(zx5Var);
                    zx5Var.m12103a0();
                }
                f26 f26Var8 = gu5Var4.f6172w;
                gu5.m4322l(f26Var8);
                f26Var8.f4750e.m10574b();
                gu5Var4.m4331p().m94S(new AtomicReference());
                gu5Var4.m4331p().m95T(bt5Var.f1743N.m1703t());
            }
        }
        ze5.m11973a();
        if (fh5Var.m3630Z(null, tq5.f16368P0)) {
            j46Var2.mo1242N();
            if (j46Var2.m6300m0() == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                long jIntValue8 = ((Integer) tq5.f16444w0.m9898a(null)).intValue();
                long jNextInt8 = new Random().nextInt(5000);
                gu5Var4.f6175z.getClass();
                jMax = Math.max(500L, ((jIntValue8 * 1000) + jNextInt8) - SystemClock.elapsedRealtime());
                if (jMax > 500) {
                    gu5.m4323m(cs5Var);
                    zr5Var3.m12036b(Long.valueOf(jMax), "Waiting to fetch trigger URIs until some time after boot. Delay in millis");
                }
                gu5.m4322l(zx5Var);
                zx5Var.mo1242N();
                if (zx5Var.f20812A == null) {
                    zx5Var.f20812A = new fw5(zx5Var, gu5Var3, 0);
                }
                zx5Var.f20812A.m11325b(jMax);
            }
        }
        bt5Var.f1733D.m10124b(true);
    }

    /* JADX INFO: renamed from: e */
    private final void m3430e() {
        IBinder iBinder = (IBinder) this.f4499c;
        s36 s36Var = (s36) this.f4498b;
        synchronized (s36Var) {
            if (iBinder == null) {
                s36Var.m9735b("Null service connection");
                return;
            }
            try {
                s36Var.f15174c = new se3(iBinder);
                s36Var.f15172a = 2;
                ((ScheduledExecutorService) s36Var.f15177f.f16850d).execute(new gv5(s36Var, 1));
            } catch (RemoteException e) {
                s36Var.m9735b(e.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private final void m3431f() {
        zx5 zx5Var = (zx5) this.f4499c;
        gu5 gu5Var = (gu5) zx5Var.f19021a;
        bt5 bt5Var = gu5Var.f6169e;
        cs5 cs5Var = gu5Var.f6170f;
        gu5.m4321k(bt5Var);
        bt5Var.mo1242N();
        bt5Var.mo1242N();
        ik5 ik5VarM4953b = ik5.m4953b(bt5Var.m1640S().getString("dma_consent_settings", null));
        ik5 ik5Var = (ik5) this.f4498b;
        int i = ik5Var.f7282a;
        if (!vv5.m10743l(i, ik5VarM4953b.f7282a)) {
            gu5.m4323m(cs5Var);
            cs5Var.f3242A.m12036b(Integer.valueOf(i), "Lower precedence consent source ignored, proposed source");
            return;
        }
        SharedPreferences.Editor editorEdit = bt5Var.m1640S().edit();
        editorEdit.putString("dma_consent_settings", ik5Var.f7283b);
        editorEdit.apply();
        gu5.m4323m(cs5Var);
        cs5Var.f3244C.m12036b(ik5Var, "Setting DMA consent(FE)");
        gu5 gu5Var2 = (gu5) zx5Var.f19021a;
        if (gu5Var2.m4331p().m100Y()) {
            a16 a16VarM4331p = gu5Var2.m4331p();
            a16VarM4331p.mo1242N();
            a16VarM4331p.m11056P();
            a16VarM4331p.m104c0(new o06(a16VarM4331p, 1));
            return;
        }
        a16 a16VarM4331p2 = gu5Var2.m4331p();
        a16VarM4331p2.mo1242N();
        a16VarM4331p2.m11056P();
        if (a16VarM4331p2.m99X()) {
            a16VarM4331p2.m104c0(new lz5(a16VarM4331p2, a16VarM4331p2.m106e0(false)));
        }
    }

    /* JADX WARN: Code duplicated, block: B:91:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x00c9 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:101:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0049, code lost:
    
        if (r0 == false) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0052, code lost:
    
        r0 = r0 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0053, code lost:
    
        ((java.lang.Runnable) r12.f4498b).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005f, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0061, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0062, code lost:
    
        p000.vw3.f17907f.m3558a().log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r12.f4498b), (java.lang.Throwable) r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0083, code lost:
    
        r12.f4498b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0085, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d0, code lost:
    
        if (r0 == false) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d9, code lost:
    
        r0 = r0 | java.lang.Thread.interrupted();
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00da, code lost:
    
        ((java.lang.Runnable) r12.f4498b).run();
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00e6, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x00e8, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00e9, code lost:
    
        p000.uw3.f17309f.log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + ((java.lang.Runnable) r12.f4498b), (java.lang.Throwable) r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0106, code lost:
    
        r12.f4498b = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0108, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:?, code lost:
    
        return;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m3432g() {
        /*
            Method dump skipped, instruction units count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.eo3.m3432g():void");
    }

    /* JADX WARN: Code duplicated, block: B:153:0x035a A[Catch: all -> 0x0358, TryCatch #13 {all -> 0x0358, blocks: (B:139:0x033a, B:141:0x033e, B:143:0x0342, B:148:0x034f, B:153:0x035a, B:154:0x0363), top: B:321:0x033a }] */
    /* JADX WARN: Code duplicated, block: B:26:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:281:0x0643 A[Catch: all -> 0x0640, TryCatch #0 {all -> 0x0640, blocks: (B:265:0x05e5, B:286:0x0676, B:268:0x05f3, B:270:0x0613, B:272:0x061f, B:277:0x062d, B:281:0x0643, B:285:0x0669, B:284:0x0652), top: B:300:0x05e5 }] */
    /* JADX WARN: Code duplicated, block: B:283:0x0651  */
    /* JADX WARN: Code duplicated, block: B:284:0x0652 A[Catch: all -> 0x0640, TryCatch #0 {all -> 0x0640, blocks: (B:265:0x05e5, B:286:0x0676, B:268:0x05f3, B:270:0x0613, B:272:0x061f, B:277:0x062d, B:281:0x0643, B:285:0x0669, B:284:0x0652), top: B:300:0x05e5 }] */
    /* JADX WARN: Code duplicated, block: B:308:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    public final void run() throws zm0 {
        gq3 gq3Var;
        xj1 xj1Var;
        boolean z;
        boolean z2;
        xj1 j76Var;
        Long lValueOf;
        int i = 3;
        int i2 = 4;
        pe6 pe6Var = null;
        boolean z3 = false;
        boolean z4 = true;
        switch (this.f4497a) {
            case 0:
                ((j51) this.f4498b).accept(this.f4499c);
                return;
            case 1:
                ((C2891uv) this.f4499c).m10470A((cu0) this.f4498b, Unit.INSTANCE);
                return;
            case 2:
                synchronized (((uf2) ((eo3) this.f4499c).f4499c).f16970i) {
                    try {
                        eo3 eo3Var = (eo3) this.f4499c;
                        if (!((pe6) eo3Var.f4498b).f13393a) {
                            uf2 uf2Var = (uf2) eo3Var.f4499c;
                            uf2Var.f16976o = uf2Var.f16976o.m4264a((jq3) this.f4498b);
                            uf2 uf2Var2 = (uf2) ((eo3) this.f4499c).f4499c;
                            if (uf2Var2.m10388t(uf2Var2.f16976o)) {
                                kq3 kq3Var = ((uf2) ((eo3) this.f4499c).f4499c).f16974m;
                                if (kq3Var != null) {
                                    if (kq3Var.f9411d.get() <= kq3Var.f9409b) {
                                        z4 = false;
                                    }
                                    if (!z4) {
                                        uf2 uf2Var3 = (uf2) ((eo3) this.f4499c).f4499c;
                                        gq3Var = uf2Var3.f16976o;
                                        if (gq3Var.f6087h) {
                                            gq3Var = new gq3(gq3Var.f6081b, gq3Var.f6082c, gq3Var.f6083d, gq3Var.f6085f, gq3Var.f6086g, gq3Var.f6080a, true, gq3Var.f6084e);
                                        }
                                        uf2Var3.f16976o = gq3Var;
                                        ((uf2) ((eo3) this.f4499c).f4499c).f16984w = null;
                                    }
                                }
                                uf2 uf2Var4 = (uf2) ((eo3) this.f4499c).f4499c;
                                pe6Var = new pe6(uf2Var4.f16970i);
                                uf2Var4.f16984w = pe6Var;
                            } else {
                                uf2 uf2Var5 = (uf2) ((eo3) this.f4499c).f4499c;
                                gq3Var = uf2Var5.f16976o;
                                if (gq3Var.f6087h) {
                                    gq3Var = new gq3(gq3Var.f6081b, gq3Var.f6082c, gq3Var.f6083d, gq3Var.f6085f, gq3Var.f6086g, gq3Var.f6080a, true, gq3Var.f6084e);
                                }
                                uf2Var5.f16976o = gq3Var;
                                ((uf2) ((eo3) this.f4499c).f4499c).f16984w = null;
                            }
                            z4 = false;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (z4) {
                    jq3 jq3Var = (jq3) this.f4498b;
                    jq3Var.f8622a.mo3251m(new wx4((uf2) ((eo3) this.f4499c).f4499c, jq3Var, 14, z3));
                    ((jq3) this.f4498b).f8622a.mo1517f(j64.f8218f.m6334h("Unneeded hedging"));
                    return;
                } else {
                    if (pe6Var != null) {
                        uf2 uf2Var6 = (uf2) ((eo3) this.f4499c).f4499c;
                        pe6Var.m8890a(uf2Var6.f16965d.schedule(new eo3(uf2Var6, pe6Var, i, z3), uf2Var6.f16968g.f13425b, TimeUnit.NANOSECONDS));
                    }
                    ((uf2) ((eo3) this.f4499c).f4499c).m10386r((jq3) this.f4498b);
                    return;
                }
            case 3:
                uf2 uf2Var7 = (uf2) this.f4499c;
                jq3 jq3VarM10384p = uf2Var7.m10384p(uf2Var7.f16976o.f6084e, false);
                if (jq3VarM10384p == null) {
                    return;
                }
                ((uf2) this.f4499c).f16963b.execute(new eo3(this, jq3VarM10384p, 2, z3));
                return;
            case 4:
                ((uf2) ((wx4) this.f4499c).f18596c).f16982u.mo1547a((fl2) this.f4498b);
                return;
            case 5:
                ((uf2) ((wx4) this.f4499c).f18596c).f16982u.mo1549c((kl5) this.f4498b);
                return;
            case 6:
                try {
                    m3432g();
                    return;
                } catch (Error e) {
                    synchronized (((uw3) this.f4499c).f17311b) {
                        ((uw3) this.f4499c).f17312c = 1;
                        throw e;
                    }
                }
            case 7:
                try {
                    m3432g();
                    return;
                } catch (Error e2) {
                    synchronized (((vw3) this.f4499c).f17909b) {
                        ((vw3) this.f4499c).f17910c = 1;
                        throw e2;
                    }
                }
            case 8:
                m3426a();
                return;
            case 9:
                m3427b();
                return;
            case 10:
                if (((ex4) this.f4499c).f4649a.f17384a instanceof C3068z) {
                    return;
                }
                try {
                    s51 s51Var = (s51) ((b04) this.f4498b).get();
                    if (s51Var == null) {
                        throw new IllegalStateException("Worker was marked important (" + ((ex4) this.f4499c).f4651c.f16561c + ") but did not provide ForegroundInfo");
                    }
                    xc2.m11246h().m11249c(ex4.f4648v, "Updating notification for " + ((ex4) this.f4499c).f4651c.f16561c);
                    ex4 ex4Var = (ex4) this.f4499c;
                    b04 b04Var = ex4Var.f4649a;
                    fx4 fx4Var = ex4Var.f4653e;
                    Context context = ex4Var.f4650b;
                    UUID uuid = ex4Var.f4652d.f17530b.f991a;
                    fx4Var.getClass();
                    b04 b04Var2 = new b04();
                    fx4Var.f5444a.m6477d(new vp3(fx4Var, b04Var2, uuid, s51Var, context, 1));
                    b04Var.m1306k(b04Var2);
                    return;
                } catch (Throwable th2) {
                    ((ex4) this.f4499c).f4649a.m1305j(th2);
                    return;
                }
            case 11:
                if (((by4) this.f4499c).f1872E.f17384a instanceof C3068z) {
                    return;
                }
                try {
                    ((ListenableFuture) this.f4498b).get();
                    xc2.m11246h().m11249c(by4.f1867G, "Starting work for " + ((by4) this.f4499c).f1877d.f16561c);
                    by4 by4Var = (by4) this.f4499c;
                    by4Var.f1872E.m1306k(by4Var.f1878e.mo1169d());
                    return;
                } catch (Throwable th3) {
                    ((by4) this.f4499c).f1872E.m1305j(th3);
                    return;
                }
            case 12:
                String str = (String) this.f4498b;
                by4 by4Var2 = (by4) this.f4499c;
                tx4 tx4Var = by4Var2.f1877d;
                try {
                    try {
                        u82 u82Var = (u82) by4Var2.f1872E.get();
                        if (u82Var == null) {
                            xc2.m11246h().m11250d(by4.f1867G, tx4Var.f16561c + " returned a null result. Treating it as a failure.");
                        } else {
                            xc2.m11246h().m11249c(by4.f1867G, tx4Var.f16561c + " returned a " + u82Var + ".");
                            by4Var2.f1880v = u82Var;
                        }
                    } catch (Throwable th4) {
                        by4Var2.m1711b();
                        throw th4;
                    }
                    break;
                } catch (InterruptedException e3) {
                    e = e3;
                    xc2.m11246h().m11251f(by4.f1867G, str + " failed because it threw an exception/error", e);
                } catch (CancellationException e4) {
                    xc2 xc2VarM11246h = xc2.m11246h();
                    String str2 = by4.f1867G;
                    String str3 = str + " was cancelled";
                    if (xc2VarM11246h.f18893b <= 4) {
                        Log.i(str2, str3, e4);
                    }
                } catch (ExecutionException e5) {
                    e = e5;
                    xc2.m11246h().m11251f(by4.f1867G, str + " failed because it threw an exception/error", e);
                }
                by4Var2.m1711b();
                return;
            case 13:
                n60 n60Var = (n60) this.f4498b;
                n35 n35Var = (n35) this.f4499c;
                he1 he1Var = n35Var.f10957f;
                od1 od1Var = n35Var.f10952a;
                l35 l35Var = (l35) he1Var.f6567y.get(n35Var.f10953b);
                if (l35Var == null) {
                    return;
                }
                if (!n60Var.m7672j()) {
                    l35Var.m7085n(n60Var, null);
                    return;
                }
                n35Var.f10956e = true;
                if (od1Var.mo9928t()) {
                    if (!n35Var.f10956e || (xj1Var = n35Var.f10954c) == null) {
                        return;
                    }
                    od1Var.m11716k(xj1Var, n35Var.f10955d);
                    return;
                }
                try {
                    od1Var.m11716k(null, od1Var.mo9928t() ? od1Var.f11742E : Collections.EMPTY_SET);
                    return;
                } catch (SecurityException e6) {
                    Log.e("GoogleApiManager", "Failed to get service from broker. ", e6);
                    od1Var.m11715e("Failed to get service from broker.");
                    l35Var.m7085n(new n60(10, null, null), null);
                    return;
                }
            case 14:
                x82 x82Var = (x82) this.f4498b;
                m75 m75Var = (m75) this.f4499c;
                w82 w82Var = x82Var.f18791b;
                if (w82Var == null) {
                    return;
                }
                kx4 kx4Var = w82Var.f18146a;
                try {
                    byte[] bArr = (byte[]) m75Var.f10401b;
                    o95 o95Var = o95.f11676a;
                    int i3 = q85.f13994a;
                    e46 e46VarM3304u = e46.m3304u(bArr, o95.f11677b);
                    boolean z5 = false;
                    for (n36 n36Var : ((y46) kx4Var.f9528b).f19395f) {
                        List listM3305t = e46VarM3304u.m3305t();
                        n36Var.getClass();
                        v45 v45Var = z36.f20279i;
                        v45Var.getClass();
                        if (listM3305t == null || listM3305t.isEmpty()) {
                            z = false;
                        } else {
                            Iterator it = listM3305t.iterator();
                            z = false;
                            while (it.hasNext()) {
                                b36 b36Var = (b36) ((ConcurrentHashMap) v45Var.f17465b).get((String) it.next());
                                if (b36Var != null) {
                                    z36 z36Var = b36Var.f1289a;
                                    if (z36Var.f20285e) {
                                        C2635p c2635p = z36Var.f20281a;
                                        if (c2635p != null && (c2635p.f13038a || ((tj3) c2635p.f13042e).f16147b == 3 || z36Var.f20288h.m6313b())) {
                                            synchronized (z36Var) {
                                                try {
                                                    C2635p c2635p2 = z36Var.f20281a;
                                                    if (c2635p2 != null) {
                                                        if (c2635p2.f13038a) {
                                                            z36Var.f20281a = null;
                                                            z36Var.f20287g.f13396a.incrementAndGet();
                                                        } else if ((((tj3) c2635p2.f13042e).f16147b == 3) || z36Var.f20288h.m6313b()) {
                                                            z36Var.f20281a = null;
                                                            z36Var.f20287g.f13396a.incrementAndGet();
                                                        }
                                                    }
                                                } catch (Throwable th5) {
                                                    throw th5;
                                                }
                                            }
                                        }
                                        z2 = false;
                                    } else {
                                        z2 = true;
                                    }
                                    z |= z2;
                                }
                            }
                        }
                        if (z && !z5) {
                            ((f56) kx4Var.f9527a).zza();
                            z5 = true;
                        }
                    }
                    return;
                } catch (pa5 unused) {
                    return;
                }
            case 15:
                z35 z35Var = (z35) this.f4499c;
                p45 p45Var = (p45) this.f4498b;
                z35Var.getClass();
                n60 n60Var2 = p45Var.f13138b;
                if (n60Var2.m7672j()) {
                    a55 a55Var = p45Var.f13139c;
                    lh0.m7228k(a55Var);
                    n60 n60Var3 = a55Var.f101c;
                    if (!n60Var3.m7672j()) {
                        Log.wtf("SignInCoordinator", "Sign-in succeeded with resolve account failure: ".concat(String.valueOf(n60Var3)), new Exception());
                        z35Var.f20278s.m7649b(n60Var3);
                        z35Var.f20277r.m11714d();
                        return;
                    }
                    n35 n35Var2 = z35Var.f20278s;
                    IBinder iBinder = a55Var.f100b;
                    if (iBinder == null) {
                        j76Var = null;
                    } else {
                        int i4 = AbstractBinderC2351j3.f8135b;
                        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.common.internal.IAccountAccessor");
                        j76Var = iInterfaceQueryLocalInterface instanceof xj1 ? (xj1) iInterfaceQueryLocalInterface : new j76(iBinder, "com.google.android.gms.common.internal.IAccountAccessor", 3);
                    }
                    Set set = z35Var.f20275e;
                    n35Var2.getClass();
                    if (j76Var == null || set == null) {
                        Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
                        n35Var2.m7649b(new n60(4, null, null));
                    } else {
                        n35Var2.f10954c = j76Var;
                        n35Var2.f10955d = set;
                        if (n35Var2.f10956e) {
                            n35Var2.f10952a.m11716k(j76Var, set);
                        }
                    }
                } else {
                    z35Var.f20278s.m7649b(n60Var2);
                }
                z35Var.f20277r.m11714d();
                return;
            case 16:
                m3428c();
                return;
            case 17:
                C0535a c0535a = (C0535a) this.f4498b;
                String str4 = (String) this.f4499c;
                vc5 vc5Var = (vc5) c0535a.f2447c.get(str4);
                if (vc5Var == null) {
                    return;
                }
                if (!vc5Var.f17591i) {
                    c0535a.m2048g(str4);
                }
                c0535a.m2046e(str4);
                return;
            case 18:
                C0618a c0618aM2197f = C0618a.m2197f((String) this.f4498b);
                ((h95) c0618aM2197f.m2202c(h95.class)).getClass();
                FirebaseAuth firebaseAuth = FirebaseAuth.getInstance(c0618aM2197f);
                if (firebaseAuth.m2218d() != null) {
                    Task taskMo2217c = firebaseAuth.mo2217c(true);
                    fj5.f5097f.m11953e("Token refreshing started", new Object[0]);
                    taskMo2217c.addOnFailureListener(new m75(this, i2));
                    return;
                }
                return;
            case 19:
                nv5 nv5Var = (nv5) this.f4498b;
                nv5Var.mo2080a();
                if (sl4.m9864e()) {
                    nv5Var.mo2084c().m1249X(this);
                    return;
                }
                xj5 xj5Var = (xj5) this.f4499c;
                z3 = xj5Var.f19030c != 0;
                xj5Var.f19030c = 0L;
                if (z3) {
                    xj5Var.mo3971a();
                    return;
                }
                return;
            case 20:
                ((pc5) this.f4498b).onVerificationFailed((a11) this.f4499c);
                return;
            case 21:
                ct5 ct5Var = (ct5) this.f4499c;
                gu5 gu5Var = (gu5) ct5Var.f3262b.f9750b;
                au5 au5Var = gu5Var.f6171v;
                gu5.m4323m(au5Var);
                au5Var.mo1242N();
                Bundle bundle = new Bundle();
                bundle.putString("package_name", ct5Var.f3261a);
                try {
                    cl5 cl5Var = (cl5) ((hl5) this.f4498b);
                    Parcel parcelM7045S = cl5Var.m7045S();
                    zk5.m12012b(parcelM7045S, bundle);
                    Parcel parcelM7044R = cl5Var.m7044R(parcelM7045S, 1);
                    Bundle bundle2 = (Bundle) zk5.m12011a(parcelM7044R, Bundle.CREATOR);
                    parcelM7044R.recycle();
                    if (bundle2 == null) {
                        cs5 cs5Var = gu5Var.f6170f;
                        gu5.m4323m(cs5Var);
                        cs5Var.f3248f.m12035a("Install Referrer Service returned a null response");
                    }
                    break;
                } catch (Exception e7) {
                    cs5 cs5Var2 = gu5Var.f6170f;
                    gu5.m4323m(cs5Var2);
                    cs5Var2.f3248f.m12036b(e7.getMessage(), "Exception occurred while retrieving the Install Referrer");
                }
                au5 au5Var2 = gu5Var.f6171v;
                gu5.m4323m(au5Var2);
                au5Var2.mo1242N();
                throw new IllegalStateException("Unexpected call on client side");
            case 22:
                m3429d();
                return;
            case 23:
                iv5 iv5Var = (iv5) this.f4499c;
                iv5Var.f7556a.m2076W();
                kd5 kd5Var = (kd5) this.f4498b;
                Object objM3542i = kd5Var.f9121c.m3542i();
                C0538b c0538b = iv5Var.f7556a;
                if (objM3542i == null) {
                    c0538b.getClass();
                    String str5 = kd5Var.f9119a;
                    lh0.m7228k(str5);
                    t56 t56VarM2074Q = c0538b.m2074Q(str5);
                    if (t56VarM2074Q != null) {
                        c0538b.m2083b0(kd5Var, t56VarM2074Q);
                        return;
                    }
                    return;
                }
                c0538b.getClass();
                String str6 = kd5Var.f9119a;
                lh0.m7228k(str6);
                t56 t56VarM2074Q2 = c0538b.m2074Q(str6);
                if (t56VarM2074Q2 != null) {
                    c0538b.m2081a0(kd5Var, t56VarM2074Q2);
                    return;
                }
                return;
            case 24:
                gq1 gq1Var = (gq1) this.f4498b;
                IdTokenChannelStreamHandler.onListen$lambda$0(gq1Var.f6077a, gq1Var.f6078b, gq1Var.f6079c, (FirebaseAuth) this.f4499c);
                return;
            case 25:
                m3430e();
                return;
            case 26:
                tm5 tm5Var = (tm5) this.f4498b;
                zx5 zx5Var = (zx5) this.f4499c;
                f26 f26Var = ((gu5) zx5Var.f19021a).f6172w;
                gu5.m4322l(f26Var);
                gu5 gu5Var2 = (gu5) f26Var.f19021a;
                bt5 bt5Var = gu5Var2.f6169e;
                bt5 bt5Var2 = gu5Var2.f6169e;
                gu5.m4321k(bt5Var);
                if (bt5Var.m1643V().m10746i(tv5.ANALYTICS_STORAGE)) {
                    gu5.m4321k(bt5Var2);
                    gu5Var2.f6175z.getClass();
                    if (!bt5Var2.m1645X(System.currentTimeMillis())) {
                        gu5.m4321k(bt5Var2);
                        if (bt5Var2.f1735F.m11090a() != 0) {
                            gu5.m4321k(bt5Var2);
                            lValueOf = Long.valueOf(bt5Var2.f1735F.m11090a());
                        }
                    }
                    if (lValueOf == null) {
                        j46 j46Var = ((gu5) zx5Var.f19021a).f6173x;
                        gu5.m4321k(j46Var);
                        j46Var.m6267D0(tm5Var, lValueOf.longValue());
                        return;
                    } else {
                        try {
                            tm5Var.mo7538J(null);
                            return;
                        } catch (RemoteException e8) {
                            cs5 cs5Var3 = ((gu5) zx5Var.f19021a).f6170f;
                            gu5.m4323m(cs5Var3);
                            cs5Var3.f3248f.m12036b(e8, "getSessionId failed with exception");
                            return;
                        }
                    }
                }
                cs5 cs5Var4 = gu5Var2.f6170f;
                gu5.m4323m(cs5Var4);
                cs5Var4.f3253z.m12035a("Analytics storage consent denied; will not get session id");
                lValueOf = null;
                if (lValueOf == null) {
                    tm5Var.mo7538J(null);
                    return;
                }
                j46 j46Var2 = ((gu5) zx5Var.f19021a).f6173x;
                gu5.m4321k(j46Var2);
                j46Var2.m6267D0(tm5Var, lValueOf.longValue());
                return;
            case 27:
                ((zx5) this.f4499c).m12108f0((Boolean) this.f4498b, true);
                return;
            case 28:
                m3431f();
                return;
            default:
                zx5 zx5Var2 = ((AppMeasurementDynamiteService) this.f4499c).f2453a.f6146B;
                gu5.m4322l(zx5Var2);
                wx4 wx4Var = (wx4) this.f4498b;
                zx5Var2.mo1242N();
                zx5Var2.m11056P();
                wx4 wx4Var2 = zx5Var2.f20824d;
                if (wx4Var != wx4Var2) {
                    lh0.m7231n(wx4Var2 == null, "EventInterceptor already set.");
                }
                zx5Var2.f20824d = wx4Var;
                return;
        }
    }

    public String toString() {
        String str = "IDLE";
        switch (this.f4497a) {
            case 6:
                Runnable runnable = (Runnable) this.f4498b;
                if (runnable != null) {
                    return "SequentialExecutorWorker{running=" + runnable + "}";
                }
                StringBuilder sb = new StringBuilder("SequentialExecutorWorker{state=");
                int i = ((uw3) this.f4499c).f17312c;
                if (i != 1) {
                    if (i == 2) {
                        str = "QUEUING";
                    } else if (i != 3) {
                        str = i != 4 ? "null" : "RUNNING";
                    } else {
                        str = "QUEUED";
                    }
                }
                sb.append(str);
                sb.append("}");
                return sb.toString();
            case 7:
                Runnable runnable2 = (Runnable) this.f4498b;
                if (runnable2 != null) {
                    return "SequentialExecutorWorker{running=" + runnable2 + "}";
                }
                StringBuilder sb2 = new StringBuilder("SequentialExecutorWorker{state=");
                int i2 = ((vw3) this.f4499c).f17910c;
                if (i2 != 1) {
                    if (i2 == 2) {
                        str = "QUEUING";
                    } else if (i2 != 3) {
                        str = i2 != 4 ? "null" : "RUNNING";
                    } else {
                        str = "QUEUED";
                    }
                }
                sb2.append(str);
                sb2.append("}");
                return sb2.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ eo3(int i, Object obj, Object obj2) {
        this.f4497a = i;
        this.f4498b = obj;
        this.f4499c = obj2;
    }

    public /* synthetic */ eo3(int i, Executor executor) {
        this.f4497a = i;
        this.f4499c = executor;
    }

    public /* synthetic */ eo3(Object obj, Object obj2, int i, boolean z) {
        this.f4497a = i;
        this.f4499c = obj;
        this.f4498b = obj2;
    }

    public /* synthetic */ eo3(int i) {
        this.f4497a = i;
    }

    public eo3(fj5 fj5Var, String str) {
        this.f4497a = 18;
        this.f4499c = fj5Var;
        lh0.m7225h(str);
        this.f4498b = str;
    }

    public eo3(ct5 ct5Var, hl5 hl5Var, ct5 ct5Var2) {
        this.f4497a = 21;
        this.f4498b = hl5Var;
        this.f4499c = ct5Var;
    }

    public eo3(zx5 zx5Var, tm5 tm5Var) {
        this.f4497a = 26;
        this.f4498b = tm5Var;
        Objects.requireNonNull(zx5Var);
        this.f4499c = zx5Var;
    }
}
