package p000;

import android.app.Activity;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.onesignal.common.AndroidUtils;
import com.onesignal.core.activities.PermissionsActivity;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import com.zen.music.zenmusic.C1261R;
import kotlin.AbstractC2425a;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class iy2 implements vo1, ln1 {
    public static final C2136b Companion = new C2136b(null);

    /* JADX INFO: renamed from: A */
    public volatile boolean f7616A;

    /* JADX INFO: renamed from: B */
    public final bb4 f7617B;

    /* JADX INFO: renamed from: C */
    public final boolean f7618C;

    /* JADX INFO: renamed from: a */
    public final ck1 f7619a;

    /* JADX INFO: renamed from: b */
    public final wo1 f7620b;

    /* JADX INFO: renamed from: c */
    public final ck1 f7621c;

    /* JADX INFO: renamed from: d */
    public final lo1 f7622d;

    /* JADX INFO: renamed from: e */
    public final g60 f7623e;

    /* JADX INFO: renamed from: f */
    public final pt4 f7624f;

    /* JADX INFO: renamed from: v */
    public final bw1 f7625v;

    /* JADX INFO: renamed from: w */
    public final nt4 f7626w;

    /* JADX INFO: renamed from: x */
    public long f7627x;

    /* JADX INFO: renamed from: y */
    public final qt0 f7628y;

    /* JADX INFO: renamed from: z */
    public boolean f7629z;

    /* JADX INFO: renamed from: iy2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2135a extends pa4 implements n91 {

        /* JADX INFO: renamed from: a */
        public int f7630a;

        public C2135a(Continuation<? super C2135a> continuation) {
            super(1, continuation);
        }

        @Override // p000.AbstractC2620on
        public final Continuation create(Continuation continuation) {
            return iy2.this.new C2135a(continuation);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            return ((C2135a) create((Continuation) obj)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.f7630a;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                this.f7630a = 1;
                if (iy2.m5803e(iy2.this, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: iy2$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2137c extends o52 implements l91 {
        public C2137c() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            Object objM1370i;
            iy2 iy2Var = iy2.this;
            Boolean bool = (Boolean) ((jf3) iy2Var.f7622d).m6470a("OneSignal", "NOTIFICATION_SETTINGS_FALLBACK_ALLOWED", Boolean.TYPE, Boolean.FALSE);
            Boolean bool2 = Boolean.TRUE;
            boolean zM7903b = nz1.m7903b(bool, bool2);
            if (!zM7903b) {
                ((jf3) iy2Var.f7622d).m6472c("OneSignal", "NOTIFICATION_SETTINGS_FALLBACK_ALLOWED", bool2);
            }
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) iy2Var.f7619a).f3046e;
            context.getClass();
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
                objM1370i = Result.m12273constructorimpl(Boolean.valueOf(packageInfo.firstInstallTime == packageInfo.lastUpdateTime));
            } catch (Throwable th) {
                objM1370i = ba0.m1370i(th);
            }
            Boolean bool3 = Boolean.TRUE;
            if (Result.m12279isFailureimpl(objM1370i)) {
                objM1370i = bool3;
            }
            return Boolean.valueOf(!zM7903b && ((Boolean) objM1370i).booleanValue());
        }
    }

    public iy2(ck1 ck1Var, wo1 wo1Var, ck1 ck1Var2, lo1 lo1Var, g60 g60Var) {
        int i;
        ck1Var.getClass();
        wo1Var.getClass();
        ck1Var2.getClass();
        lo1Var.getClass();
        g60Var.getClass();
        this.f7619a = ck1Var;
        this.f7620b = wo1Var;
        this.f7621c = ck1Var2;
        this.f7622d = lo1Var;
        this.f7623e = g60Var;
        this.f7624f = new pt4();
        this.f7625v = new bw1();
        this.f7626w = new nt4();
        this.f7628y = new qt0();
        this.f7617B = new bb4(new C2137c());
        boolean zM5806f = m5806f();
        this.f7629z = zM5806f;
        this.f7616A = zM5806f;
        ((ko3) wo1Var).f9365e.put("NOTIFICATION", this);
        this.f7627x = ((e60) g60Var.m10556a()).getBackgroundFetchNotificationPermissionInterval();
        ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var2).m2605b(new ry2(this));
        xd4.m11260b(new C2135a(null));
        boolean z = false;
        if (Build.VERSION.SDK_INT > 32) {
            AndroidUtils androidUtils = AndroidUtils.f3031a;
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) ck1Var).f3046e;
            context.getClass();
            androidUtils.getClass();
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
                applicationInfo.getClass();
                i = applicationInfo.targetSdkVersion;
            } catch (PackageManager.NameNotFoundException e) {
                e.printStackTrace();
                i = 21;
            }
            if (i > 32) {
                z = true;
            }
        }
        this.f7618C = z;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: e */
    public static final Object m5803e(iy2 iy2Var, z80 z80Var) {
        ky2 ky2Var;
        long j;
        my2 my2Var;
        iy2Var.getClass();
        if (z80Var instanceof ky2) {
            ky2Var = (ky2) z80Var;
            int i = ky2Var.f9538d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ky2Var.f9538d = i - Integer.MIN_VALUE;
            } else {
                ky2Var = new ky2(iy2Var, z80Var);
            }
        } else {
            ky2Var = new ky2(iy2Var, z80Var);
        }
        Object obj = ky2Var.f9536b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ky2Var.f9538d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            if (((Boolean) iy2Var.f7617B.getValue()).booleanValue()) {
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.DEBUG, "NotificationPermissionController: first session, settings fallback may be deferred if notifications stay disabled", null);
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            iy2Var = ky2Var.f9535a;
            AbstractC2425a.m6890b(obj);
        }
        do {
            boolean zM5806f = iy2Var.m5806f();
            if (zM5806f) {
                iy2Var.f7616A = true;
            }
            if (iy2Var.f7629z != zM5806f) {
                iy2Var.f7629z = zM5806f;
                iy2Var.f7628y.m9398a(new ly2(zM5806f));
            }
            j = iy2Var.f7627x;
            my2Var = new my2(iy2Var, null);
            ky2Var.f9535a = iy2Var;
            ky2Var.f9538d = 1;
        } while (q65.m9064D(j, my2Var, ky2Var) != coroutine_suspended);
        return coroutine_suspended;
    }

    @Override // p000.vo1
    /* JADX INFO: renamed from: a */
    public final void mo5804a() throws Exception {
        m5807i(true);
    }

    @Override // p000.vo1
    /* JADX INFO: renamed from: b */
    public final void mo5805b(boolean z) throws Exception {
        if (!z) {
            m5807i(false);
            return;
        }
        ViewTreeObserverOnGlobalLayoutListenerC1093a viewTreeObserverOnGlobalLayoutListenerC1093a = (ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f7619a;
        Activity activity = viewTreeObserverOnGlobalLayoutListenerC1093a.f3047f;
        if (activity == null || (activity instanceof PermissionsActivity)) {
            viewTreeObserverOnGlobalLayoutListenerC1093a.m2604a(new sy2(this));
            return;
        }
        C1304d8 c1304d8 = C1304d8.f3501a;
        String string = activity.getString(C1261R.string.notification_permission_name_for_title);
        string.getClass();
        String string2 = activity.getString(C1261R.string.notification_permission_settings_message);
        string2.getClass();
        uy2 uy2Var = new uy2(this, activity);
        c1304d8.getClass();
        C1304d8.m2926a(activity, string, string2, uy2Var);
    }

    @Override // p000.al1
    /* JADX INFO: renamed from: d */
    public final void mo237d(Object obj) {
        this.f7628y.mo237d((kn1) obj);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m5806f() {
        mw2 mw2Var = mw2.f10847a;
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f7619a).f3046e;
        context.getClass();
        mw2Var.getClass();
        return mw2.m7588a(context, null);
    }

    /* JADX INFO: renamed from: i */
    public final void m5807i(boolean z) throws Exception {
        this.f7629z = z;
        this.f7624f.m8987a(Boolean.valueOf(z));
        this.f7628y.m9398a(new jy2(z));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m5808j(boolean z, z80 z80Var) {
        ny2 ny2Var;
        if (z80Var instanceof ny2) {
            ny2Var = (ny2) z80Var;
            int i = ny2Var.f11463e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ny2Var.f11463e = i - Integer.MIN_VALUE;
            } else {
                ny2Var = new ny2(this, z80Var);
            }
        } else {
            ny2Var = new ny2(this, z80Var);
        }
        Object obj = ny2Var.f11461c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ny2Var.f11463e;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            ny2Var.f11459a = this;
            ny2Var.f11460b = z;
            ny2Var.f11463e = 1;
            if (lh0.m7215P(ny2Var) != coroutine_suspended) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        z = ny2Var.f11460b;
        this = ny2Var.f11459a;
        AbstractC2425a.m6890b(obj);
        if (this.m5806f()) {
            this.f7616A = true;
            return Boolean.TRUE;
        }
        boolean z2 = this.f7618C;
        if (!z2 && !z) {
            return Boolean.FALSE;
        }
        if (!z2 && ((Boolean) this.f7617B.getValue()).booleanValue() && !this.f7616A) {
            qd2 qd2Var = qd2.f14085a;
            qd2.m9188c(gc2.INFO, "NotificationPermissionController: notifications never seen enabled this session, settings fallback deferred", null);
            return Boolean.FALSE;
        }
        bw1 bw1Var = this.f7625v;
        Boolean bool = Boolean.FALSE;
        oy2 oy2Var = new oy2(this, z, null);
        ny2Var.f11459a = null;
        ny2Var.f11463e = 2;
        Object objM1664a = bw1Var.m1664a(bool, oy2Var, ny2Var);
        return objM1664a == coroutine_suspended ? coroutine_suspended : objM1664a;
    }

    /* JADX INFO: renamed from: iy2$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2136b {
        public /* synthetic */ C2136b(si0 si0Var) {
            this();
        }

        private C2136b() {
        }
    }
}
