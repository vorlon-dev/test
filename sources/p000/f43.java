package p000;

import android.content.Context;
import android.os.Build;
import android.os.Looper;
import android.os.UserManager;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.CoreModule;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import com.onesignal.session.SessionModule;
import com.onesignal.user.UserModule;
import io.flutter.plugins.firebase.auth.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.AbstractC2425a;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class f43 implements ao1, zo1 {

    /* JADX INFO: renamed from: a */
    public volatile e40 f4766a = tx3.m10176a();

    /* JADX INFO: renamed from: b */
    public volatile tw1 f4767b = tw1.NOT_STARTED;

    /* JADX INFO: renamed from: c */
    public IllegalStateException f4768c;

    /* JADX INFO: renamed from: d */
    public hd2 f4769d;

    /* JADX INFO: renamed from: e */
    public final jh0 f4770e;

    /* JADX INFO: renamed from: f */
    public final bb4 f4771f;

    /* JADX INFO: renamed from: g */
    public final bb4 f4772g;

    /* JADX INFO: renamed from: h */
    public final bb4 f4773h;

    /* JADX INFO: renamed from: i */
    public final bb4 f4774i;

    /* JADX INFO: renamed from: j */
    public final bb4 f4775j;

    /* JADX INFO: renamed from: k */
    public final bb4 f4776k;

    /* JADX INFO: renamed from: l */
    public final bb4 f4777l;

    /* JADX INFO: renamed from: m */
    public final List f4778m;

    /* JADX INFO: renamed from: n */
    public final wx3 f4779n;

    /* JADX INFO: renamed from: o */
    public final bb4 f4780o;

    /* JADX INFO: renamed from: p */
    public Boolean f4781p;

    /* JADX INFO: renamed from: q */
    public Boolean f4782q;

    /* JADX INFO: renamed from: r */
    public final Object f4783r;

    /* JADX INFO: renamed from: s */
    public final Object f4784s;

    /* JADX INFO: renamed from: t */
    public final Object f4785t;

    /* JADX INFO: renamed from: u */
    public volatile boolean f4786u;

    /* JADX INFO: renamed from: v */
    public final bb4 f4787v;

    /* JADX INFO: renamed from: w */
    public final bb4 f4788w;

    /* JADX INFO: renamed from: x */
    public final bb4 f4789x;

    /* JADX INFO: renamed from: f43$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1415a extends o52 implements l91 {
        public C1415a() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return (e60) ((g60) f43.this.f4779n.mo3527a(g60.class)).m10556a();
        }
    }

    /* JADX INFO: renamed from: f43$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1416b extends o52 implements l91 {
        public C1416b() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return (mq1) f43.this.f4779n.mo3527a(mq1.class);
        }
    }

    /* JADX INFO: renamed from: f43$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1417c extends o52 implements l91 {
        public C1417c() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return (rq1) f43.this.f4779n.mo3527a(rq1.class);
        }
    }

    /* JADX INFO: renamed from: f43$d */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1418d extends o52 implements l91 {
        public C1418d() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return (a42) f43.this.f4779n.mo3527a(a42.class);
        }
    }

    /* JADX INFO: renamed from: f43$e */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1419e extends o52 implements l91 {
        public C1419e() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            f43 f43Var = f43.this;
            return new sd2((mq1) f43Var.f4772g.getValue(), (yp4) f43Var.f4787v.getValue(), (co1) f43Var.f4771f.getValue(), f43Var.m3531f(), (a42) f43Var.f4776k.getValue(), f43Var.f4784s, (c94) f43Var.f4774i.getValue());
        }
    }

    /* JADX INFO: renamed from: f43$f */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1420f extends o52 implements l91 {
        public C1420f() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            f43 f43Var = f43.this;
            return new ie2((mq1) f43Var.f4772g.getValue(), (yp4) f43Var.f4787v.getValue(), (co1) f43Var.f4771f.getValue(), f43Var.m3531f(), (c94) f43Var.f4774i.getValue(), (rq1) f43Var.f4777l.getValue(), f43Var.f4784s);
        }
    }

    /* JADX INFO: renamed from: f43$g */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1421g extends o52 implements l91 {
        public C1421g() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return (co1) f43.this.f4779n.mo3527a(co1.class);
        }
    }

    /* JADX INFO: renamed from: f43$h */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1422h extends o52 implements l91 {
        public C1422h() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return (lo1) f43.this.f4779n.mo3527a(lo1.class);
        }
    }

    /* JADX INFO: renamed from: f43$i */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1423i extends o52 implements l91 {
        public C1423i() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return (xg3) f43.this.f4779n.mo3527a(xg3.class);
        }
    }

    /* JADX INFO: renamed from: f43$j */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1424j extends o52 implements l91 {
        public C1424j() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            return (c94) f43.this.f4779n.mo3527a(c94.class);
        }
    }

    /* JADX INFO: renamed from: f43$k */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1425k extends o52 implements l91 {
        public C1425k() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            f43 f43Var = f43.this;
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ((ck1) f43Var.f4779n.mo3527a(ck1.class))).f3046e;
            context.getClass();
            mq1 mq1Var = (mq1) f43Var.f4772g.getValue();
            xg3 xg3Var = (xg3) f43Var.f4773h.getValue();
            c94 c94Var = (c94) f43Var.f4774i.getValue();
            e60 e60VarM3531f = f43Var.m3531f();
            km0.f9341a.getClass();
            return new yp4((lo1) f43Var.f4775j.getValue(), (co1) f43Var.f4771f.getValue(), f43Var.f4779n, null, mq1Var, xg3Var, c94Var, e60VarM3531f, null, km0.m6879a(context), Build.VERSION.RELEASE, null, new r43(context), 2312, null);
        }
    }

    public f43() throws IllegalAccessException, InstantiationException {
        o53.f11607a.getClass();
        o53.m7961a();
        this.f4770e = new jh0();
        this.f4771f = new bb4(new C1421g());
        this.f4772g = new bb4(new C1416b());
        this.f4773h = new bb4(new C1423i());
        this.f4774i = new bb4(new C1424j());
        this.f4775j = new bb4(new C1422h());
        this.f4776k = new bb4(new C1418d());
        this.f4777l = new bb4(new C1417c());
        List listM4763p0 = i10.m4763p0("com.onesignal.notifications.NotificationsModule", "com.onesignal.inAppMessages.InAppMessagesModule", "com.onesignal.location.LocationModule");
        this.f4778m = listM4763p0;
        qx3 qx3Var = new qx3();
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CoreModule());
        arrayList.add(new SessionModule());
        arrayList.add(new UserModule());
        Iterator it = listM4763p0.iterator();
        while (it.hasNext()) {
            try {
                Object objNewInstance = Class.forName((String) it.next()).newInstance();
                objNewInstance.getClass();
                arrayList.add((qm1) objNewInstance);
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((qm1) it2.next()).mo2601a(qx3Var);
        }
        this.f4779n = new wx3(qx3Var.f14444a);
        this.f4780o = new bb4(new C1415a());
        this.f4783r = new Object();
        this.f4784s = new Object();
        this.f4785t = new Object();
        this.f4787v = new bb4(new C1425k());
        this.f4788w = new bb4(new C1419e());
        this.f4789x = new bb4(new C1420f());
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m3526b(f43 f43Var, Context context, String str) {
        wx3 wx3Var = f43Var.f4779n;
        try {
            AndroidUtils.f3031a.getClass();
            context.getClass();
            Object systemService = context.getSystemService(Constants.USER);
            UserManager userManager = systemService instanceof UserManager ? (UserManager) systemService : null;
            if (!(userManager != null ? userManager.isUserUnlocked() : true)) {
                qd2.m9189d("initWithContext called when device storage is locked, no user data is accessible!");
                f43Var.m3529d(tw1.FAILED);
                return false;
            }
            f43Var.m3532g(context);
            z54 z54Var = new z54(wx3Var);
            Iterator it = z54Var.f20348a.m11107b(ik1.class).iterator();
            while (it.hasNext()) {
                ((ik1) it.next()).mo4952i();
            }
            hd2 hd2Var = f43Var.f4769d;
            if (hd2Var != null) {
                ((g60) wx3Var.mo3527a(g60.class)).f17448b.mo237d(hd2Var);
            }
            zn1 zn1Var = (zn1) wx3Var.m11108c(zn1.class);
            if (zn1Var != null) {
                hd2 hd2Var2 = f43Var.f4769d;
                if (hd2Var2 != null) {
                    hd2Var2.m4489c(zn1Var);
                }
            } else {
                qd2.m9189d("OneSignal: event recorder unavailable, observability events will not ship");
            }
            C2953wc c2953wcM4032r = g36.m4032r(str, f43Var.m3531f(), (lo1) f43Var.f4775j.getValue());
            if (c2953wcM4032r.f18222c) {
                IllegalStateException illegalStateException = new IllegalStateException("suspendInitInternal: no appId provided or found in local storage. Please pass a valid appId to initWithContext().");
                IllegalStateException illegalStateException2 = f43Var.f4768c;
                if (illegalStateException2 != null) {
                    dc0.m2966G(illegalStateException2, illegalStateException);
                }
                qd2.m9189d("suspendInitInternal: no appId provided or found in local storage. Please pass a valid appId to initWithContext().");
                f43Var.m3529d(tw1.FAILED);
                return false;
            }
            e60 e60VarM3531f = f43Var.m3531f();
            String str2 = c2953wcM4032r.f18220a;
            str2.getClass();
            e60VarM3531f.getClass();
            fm2.m3679E(e60VarM3531f, "appId", str2, 12);
            boolean z = c2953wcM4032r.f18221b;
            if (f43Var.f4781p != null) {
                e60 e60VarM3531f2 = f43Var.m3531f();
                Boolean bool = f43Var.f4781p;
                bool.getClass();
                e60VarM3531f2.getClass();
                fm2.m3676B(e60VarM3531f2, "consentRequired", bool);
            }
            if (f43Var.f4782q != null) {
                e60 e60VarM3531f3 = f43Var.m3531f();
                Boolean bool2 = f43Var.f4782q;
                bool2.getClass();
                e60VarM3531f3.getClass();
                fm2.m3676B(e60VarM3531f3, "consentGiven", bool2);
            }
            ((yp4) f43Var.f4787v.getValue()).m11734b(z);
            b43 b43Var = b43.f1297a;
            y54 y54Var = new y54(z54Var, null);
            b43Var.getClass();
            b43.m1325b(y54Var);
            f43Var.m3529d(tw1.SUCCESS);
            return true;
        } catch (Exception e) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.ERROR, "OneSignal: internalInit threw unexpectedly; marking init FAILED", e);
            IllegalStateException illegalStateException3 = f43Var.f4768c;
            if (illegalStateException3 != null) {
                dc0.m2966G(illegalStateException3, e);
            }
            f43Var.m3529d(tw1.FAILED);
            return false;
        }
    }

    @Override // p000.zo1
    /* JADX INFO: renamed from: a */
    public final Object mo3527a(Class cls) {
        return this.f4779n.mo3527a(cls);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m3528c(e40 e40Var, String str, z80 z80Var) {
        e43 e43Var;
        f43 f43Var;
        long j;
        String strM7631g;
        if (z80Var instanceof e43) {
            e43Var = (e43) z80Var;
            int i = e43Var.f4071f;
            if ((i & Integer.MIN_VALUE) != 0) {
                e43Var.f4071f = i - Integer.MIN_VALUE;
            } else {
                e43Var = new e43(this, z80Var);
            }
        } else {
            e43Var = new e43(this, z80Var);
        }
        Object obj = e43Var.f4069d;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = e43Var.f4071f;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.DEBUG, "Waiting for init to complete...", null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            e43Var.f4066a = this;
            e43Var.f4067b = str;
            e43Var.f4068c = jCurrentTimeMillis;
            e43Var.f4071f = 1;
            if (e40Var.await(e43Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
            f43Var = this;
            j = jCurrentTimeMillis;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = e43Var.f4068c;
            str = e43Var.f4067b;
            f43Var = e43Var.f4066a;
            AbstractC2425a.m6890b(obj);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j;
        if (str != null) {
            strM7631g = "OneSignalImp initialization completed before '" + str + "' (took " + jCurrentTimeMillis2 + "ms)";
        } else {
            strM7631g = n32.m7631g(jCurrentTimeMillis2, "OneSignalImp initialization completed (took ", "ms)");
        }
        qd2 qd2Var2 = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, strM7631g, null);
        if (f43Var.f4767b != tw1.FAILED) {
            return Unit.INSTANCE;
        }
        IllegalStateException illegalStateException = f43Var.f4768c;
        if (illegalStateException != null) {
            throw illegalStateException;
        }
        throw new IllegalStateException("Initialization failed. Cannot proceed.");
    }

    /* JADX INFO: renamed from: d */
    public final void m3529d(tw1 tw1Var) {
        if (tw1Var != tw1.SUCCESS && tw1Var != tw1.FAILED) {
            xh2.m11309o(tw1Var, "completeInit requires a terminal state, got ");
            return;
        }
        a64 a64Var = a64.f110a;
        String lowerCase = tw1Var.name().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        a64Var.getClass();
        if (a64.f121l.compareAndSet(-1L, a64.m180d())) {
            a64.f122m = lowerCase;
        }
        synchronized (this.f4783r) {
            this.f4767b = tw1Var;
            this.f4766a.m1801z(Unit.INSTANCE);
        }
        try {
            if (a64.f123n.compareAndSet(false, true)) {
                String strConcat = "OneSignal: ".concat(a64.m181e());
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.INFO, strConcat, null);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m3530e(Context context) {
        if (this.f4786u) {
            return;
        }
        synchronized (this.f4785t) {
            if (this.f4786u) {
                return;
            }
            ck1 ck1Var = (ck1) this.f4779n.mo3527a(ck1.class);
            ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).m2611h(context);
            qd2.f14085a.getClass();
            qd2.f14086b = ck1Var;
            this.f4786u = true;
            Unit unit = Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: f */
    public final e60 m3531f() {
        return (e60) this.f4780o.getValue();
    }

    /* JADX INFO: renamed from: g */
    public final void m3532g(Context context) {
        Context applicationContext;
        String str;
        File[] fileArrListFiles;
        C2829tc.f16030a.getClass();
        context.getClass();
        if (C2829tc.f16031b == null) {
            try {
                applicationContext = context.getApplicationContext();
            } catch (Throwable unused) {
                applicationContext = null;
            }
            C2829tc.f16031b = applicationContext;
        }
        hd2 hd2Var = new hd2(context, new h43(this), null, null, null, null, null, null, 252, null);
        y13.f19326a.getClass();
        if (y13.f19327b) {
            try {
                boolean zBooleanValue = ((Boolean) ((ld2) hd2Var.m4492f()).f9828w.getValue()).booleanValue();
                gc2.C1476a c1476a = gc2.Companion;
                String str2 = (String) ((ld2) hd2Var.m4492f()).f9829x.getValue();
                c1476a.getClass();
                p13 p13Var = new p13(zBooleanValue, gc2.C1476a.m4140a(str2));
                synchronized (hd2Var.f6526x) {
                    r13 r13Var = r13.f14517a;
                    p13 p13Var2 = hd2Var.f6516F;
                    r13Var.getClass();
                    hd2Var.m4488a(r13.m9438a(p13Var2, p13Var), p13Var);
                    Unit unit = Unit.INSTANCE;
                }
            } catch (Throwable th) {
                String strM7638n = n32.m7638n(th, new StringBuilder("OneSignal: Failed to initialize logger module from cached config: "));
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.WARN, strM7638n, th);
            }
        } else {
            qd2 qd2Var2 = qd2.f14085a;
            qd2.m9188c(gc2.INFO, "OneSignal: Device SDK < 21, logger module not supported — skipping", null);
        }
        this.f4769d = hd2Var;
        try {
            str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Throwable unused2) {
            str = "unknown";
        }
        try {
            StringBuilder sb = new StringBuilder("OneSignal init: sdkVersion=");
            o53.f11607a.getClass();
            sb.append(o53.m7961a());
            sb.append(" observabilityModule=logger kmpVersion=v0.6.0 os=Android/");
            sb.append(Build.VERSION.RELEASE);
            sb.append("(API ");
            sb.append(Build.VERSION.SDK_INT);
            sb.append(") device=");
            sb.append(Build.MANUFACTURER);
            sb.append('/');
            sb.append(Build.MODEL);
            sb.append(" app=");
            sb.append(context.getPackageName());
            sb.append('@');
            sb.append(str);
            sb.append(" crashDir=");
            sb.append(pd6.m8882u(context));
            qd2.m9189d(sb.toString());
        } catch (Throwable th2) {
            String strM7638n2 = n32.m7638n(th2, new StringBuilder("OneSignal init: startup diagnostics failed: "));
            qd2 qd2Var3 = qd2.f14085a;
            qd2.m9188c(gc2.WARN, strM7638n2, th2);
        }
        we3.f18275a.getClass();
        try {
            File file = new File(context.getDataDir(), "shared_prefs");
            File file2 = new File(file, "OneSignal.xml");
            if (file.exists() && file.isDirectory() && !file2.exists() && (fileArrListFiles = file.listFiles()) != null) {
                for (File file3 : fileArrListFiles) {
                    file3.getClass();
                    String name = file3.getName();
                    name.getClass();
                    int iM7987h1 = o74.m7987h1(6, name, ".");
                    if (iM7987h1 != -1) {
                        name = name.substring(0, iM7987h1);
                    }
                    if (context.getSharedPreferences(name, 0).contains("GT_PLAYER_ID")) {
                        file3.renameTo(file2);
                        break;
                    }
                }
            }
        } catch (Throwable th3) {
            qd2.m9188c(gc2.ERROR, "error attempting to fix obfuscated preference store", th3);
        }
        m3530e(context);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00aa, code lost:
    
        if (r7.await(r0) == r1) goto L47;
     */
    /* JADX INFO: renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m3533h(android.content.Context r11, p000.z80 r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.f43.m3533h(android.content.Context, z80):java.lang.Object");
    }

    /* JADX INFO: renamed from: i */
    public final void m3534i(String str, String str2) {
        sd2.C2789b c2789b;
        gc2 gc2Var = gc2.DEBUG;
        StringBuilder sbM7642r = n32.m7642r("Calling deprecated login(externalId: ", str, ", jwtBearerToken: ...");
        sbM7642r.append(str2 != null ? o74.m7973F1(8, str2) : null);
        sbM7642r.append(')');
        qd2.m9187b(gc2Var, sbM7642r.toString());
        m3535j("login");
        if (im4.m4997p(str, "login: externalId")) {
            return;
        }
        sd2 sd2Var = (sd2) this.f4788w.getValue();
        sd2Var.getClass();
        if (str2 == null || str2.length() == 0) {
            str2 = null;
        }
        synchronized (sd2Var.f15377f) {
            try {
                String externalId = ((lq1) sd2Var.f15372a.m10556a()).getExternalId();
                String onesignalId = ((lq1) sd2Var.f15372a.m10556a()).getOnesignalId();
                if (nz1.m7903b(externalId, str)) {
                    if (str2 != null) {
                        sd2Var.f15376e.m160c(str, str2);
                        ((z53) sd2Var.f15374c).m11889g();
                    }
                    tk1.f16166a.getClass();
                    c2789b = new sd2.C2789b(!tk1.m10067b(onesignalId) ? null : new sd2.C2788a(sd2Var.f15375d.getAppId(), onesignalId, str, null), onesignalId);
                } else {
                    sd2Var.f15376e.m160c(str, str2);
                    yp4.m11733a(sd2Var.f15373b, false, new ud2(str), 1);
                    String onesignalId2 = ((lq1) sd2Var.f15372a.m10556a()).getOnesignalId();
                    if (sd2Var.f15375d.getUseIdentityVerification$com_onesignal_core() == w32.REQUIRED || externalId != null) {
                        onesignalId = null;
                    }
                    c2789b = new sd2.C2789b(new sd2.C2788a(sd2Var.f15375d.getAppId(), onesignalId2, str, onesignalId), onesignalId2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        sd2.C2788a c2788a = c2789b.f15382a;
        if (c2788a == null) {
            return;
        }
        xd4.m11264f(true, new m43(this, c2788a, null));
    }

    /* JADX INFO: renamed from: j */
    public final void m3535j(String str) {
        boolean zM7903b;
        if (this.f4767b == tw1.SUCCESS) {
            return;
        }
        t43 t43Var = new t43(this, str);
        if (this.f4767b != tw1.IN_PROGRESS) {
            t43Var.invoke();
            return;
        }
        a64.f110a.getClass();
        try {
            zM7903b = nz1.m7903b(Looper.myLooper(), Looper.getMainLooper());
        } catch (RuntimeException unused) {
            zM7903b = false;
        }
        if (zM7903b) {
            a64.f124o.m184b(t43Var);
        } else {
            t43Var.invoke();
        }
    }
}
