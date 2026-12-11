package p000;

import android.os.Build;
import android.util.Log;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qn3 implements i04 {
    private static final on3 Companion = new on3();

    /* JADX INFO: renamed from: g */
    public static final int f14263g;

    /* JADX INFO: renamed from: h */
    public static final rm3 f14264h;

    /* JADX INFO: renamed from: a */
    public final ue4 f14265a;

    /* JADX INFO: renamed from: b */
    public final m11 f14266b;

    /* JADX INFO: renamed from: c */
    public final C3086zc f14267c;

    /* JADX INFO: renamed from: d */
    public final tn3 f14268d;

    /* JADX INFO: renamed from: e */
    public final h04 f14269e;

    /* JADX INFO: renamed from: f */
    public final fr2 f14270f;

    static {
        zo0 zo0Var = ap0.Companion;
        f14263g = (int) ap0.m1205h(q65.m9061A(24, dp0.HOURS), dp0.SECONDS);
        f14264h = new rm3("com/google/firebase/sessions//");
    }

    public qn3(ue4 ue4Var, m11 m11Var, C3086zc c3086zc, tn3 tn3Var, h04 h04Var) {
        ue4Var.getClass();
        m11Var.getClass();
        c3086zc.getClass();
        tn3Var.getClass();
        h04Var.getClass();
        this.f14265a = ue4Var;
        this.f14266b = m11Var;
        this.f14267c = c3086zc;
        this.f14268d = tn3Var;
        this.f14269e = h04Var;
        this.f14270f = new fr2();
    }

    @Override // p000.i04
    /* JADX INFO: renamed from: a */
    public final Boolean mo4757a() {
        return this.f14269e.m4353a().f3970a;
    }

    @Override // p000.i04
    /* JADX INFO: renamed from: b */
    public final ap0 mo4758b() {
        Integer num = this.f14269e.m4353a().f3972c;
        if (num == null) {
            return null;
        }
        zo0 zo0Var = ap0.Companion;
        return new ap0(q65.m9061A(num.intValue(), dp0.SECONDS));
    }

    @Override // p000.i04
    /* JADX INFO: renamed from: c */
    public final Double mo4759c() {
        return this.f14269e.m4353a().f3971b;
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00af A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #1 {all -> 0x004e, blocks: (B:21:0x004a, B:46:0x00a5, B:48:0x00af, B:51:0x00bc, B:54:0x0146), top: B:64:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00bc A[Catch: all -> 0x004e, TRY_ENTER, TryCatch #1 {all -> 0x004e, blocks: (B:21:0x004a, B:46:0x00a5, B:48:0x00af, B:51:0x00bc, B:54:0x0146), top: B:64:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:53:0x0145  */
    /* JADX WARN: Code duplicated, block: B:54:0x0146 A[Catch: all -> 0x004e, TRY_LEAVE, TryCatch #1 {all -> 0x004e, blocks: (B:21:0x004a, B:46:0x00a5, B:48:0x00af, B:51:0x00bc, B:54:0x0146), top: B:64:0x004a }] */
    /* JADX WARN: Code duplicated, block: B:57:0x014b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x00bc, please report this as an issue */
    @Override // p000.i04
    /* JADX INFO: renamed from: d */
    public final Object mo4760d(Continuation continuation) throws Throwable {
        pn3 pn3Var;
        dr2 dr2Var;
        dr2 dr2Var2;
        dr2 dr2Var3;
        String str;
        Object objM11678K;
        if (continuation instanceof pn3) {
            pn3Var = (pn3) continuation;
            int i = pn3Var.f13552d;
            if ((i & Integer.MIN_VALUE) != 0) {
                pn3Var.f13552d = i - Integer.MIN_VALUE;
            } else {
                pn3Var = new pn3(this, (z80) continuation);
            }
        } else {
            pn3Var = new pn3(this, (z80) continuation);
        }
        Object obj = pn3Var.f13550b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = pn3Var.f13552d;
        h04 h04Var = this.f14269e;
        int i3 = 1;
        int i4 = 2;
        Continuation continuation2 = null;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                fr2 fr2Var = this.f14270f;
                if (!fr2Var.m3854c() && !h04Var.m4354b()) {
                    return Unit.INSTANCE;
                }
                pn3Var.f13549a = fr2Var;
                pn3Var.f13552d = 1;
                Object objM3855d = fr2Var.m3855d(pn3Var);
                dr2Var = fr2Var;
                if (objM3855d != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    dr2Var2 = pn3Var.f13549a;
                    try {
                        AbstractC2425a.m6890b(obj);
                        dr2Var2 = dr2Var2;
                        Unit unit = Unit.INSTANCE;
                        ((fr2) dr2Var2).m3857f(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th) {
                        th = th;
                        ((fr2) dr2Var2).m3857f(null);
                        throw th;
                    }
                }
                dr2 dr2Var4 = pn3Var.f13549a;
                try {
                    AbstractC2425a.m6890b(obj);
                    dr2Var3 = dr2Var4;
                    str = ((ox1) obj).f12991a;
                    if (str.equals("")) {
                        Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                        Unit unit2 = Unit.INSTANCE;
                        ((fr2) dr2Var3).m3857f(null);
                        return unit2;
                    }
                    c93 c93Var = new c93("X-Crashlytics-Installation-ID", str);
                    String str2 = Build.MANUFACTURER + Build.MODEL;
                    rm3 rm3Var = f14264h;
                    c93 c93Var2 = new c93("X-Crashlytics-Device-Model", rm3Var.m9610c(str2));
                    String str3 = Build.VERSION.INCREMENTAL;
                    str3.getClass();
                    c93 c93Var3 = new c93("X-Crashlytics-OS-Build-Version", rm3Var.m9610c(str3));
                    String str4 = Build.VERSION.RELEASE;
                    str4.getClass();
                    c93 c93Var4 = new c93("X-Crashlytics-OS-Display-Version", rm3Var.m9610c(str4));
                    this.f14267c.getClass();
                    Map mapM6506L = jh2.m6506L(c93Var, c93Var2, c93Var3, c93Var4, new c93("X-Crashlytics-API-Client-Version", "3.0.8"));
                    Log.d("FirebaseSessions", "Fetching settings from server.");
                    tn3 tn3Var = this.f14268d;
                    C2131iv c2131iv = new C2131iv(this, continuation2, 10);
                    dg0 dg0Var = new dg0(i4, continuation2, i3);
                    pn3Var.f13549a = dr2Var3;
                    pn3Var.f13552d = 3;
                    objM11678K = ym4.m11678K(tn3Var.f16300b, new sn3(tn3Var, mapM6506L, c2131iv, dg0Var, null), pn3Var);
                    if (objM11678K == vz1.getCOROUTINE_SUSPENDED()) {
                        objM11678K = Unit.INSTANCE;
                    }
                    if (objM11678K != coroutine_suspended) {
                        dr2Var2 = dr2Var3;
                        Unit unit3 = Unit.INSTANCE;
                        ((fr2) dr2Var2).m3857f(null);
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    dr2Var2 = dr2Var4;
                    ((fr2) dr2Var2).m3857f(null);
                    throw th;
                }
            }
            dr2 dr2Var5 = pn3Var.f13549a;
            AbstractC2425a.m6890b(obj);
            dr2Var = dr2Var5;
            if (!h04Var.m4354b()) {
                Log.d("FirebaseSessions", "Remote settings cache not expired. Using cached values.");
                Unit unit4 = Unit.INSTANCE;
                ((fr2) dr2Var).m3857f(null);
                return unit4;
            }
            nx1 nx1Var = ox1.Companion;
            m11 m11Var = this.f14266b;
            pn3Var.f13549a = dr2Var;
            pn3Var.f13552d = 2;
            Object objM7886a = nx1Var.m7886a(m11Var, pn3Var);
            if (objM7886a != coroutine_suspended) {
                dr2Var3 = dr2Var;
                obj = objM7886a;
                str = ((ox1) obj).f12991a;
                if (str.equals("")) {
                    Log.w("FirebaseSessions", "Error getting Firebase Installation ID. Skipping this Session Event.");
                    Unit unit5 = Unit.INSTANCE;
                    ((fr2) dr2Var3).m3857f(null);
                    return unit5;
                }
                c93 c93Var5 = new c93("X-Crashlytics-Installation-ID", str);
                String str5 = Build.MANUFACTURER + Build.MODEL;
                rm3 rm3Var2 = f14264h;
                c93 c93Var6 = new c93("X-Crashlytics-Device-Model", rm3Var2.m9610c(str5));
                String str6 = Build.VERSION.INCREMENTAL;
                str6.getClass();
                c93 c93Var7 = new c93("X-Crashlytics-OS-Build-Version", rm3Var2.m9610c(str6));
                String str7 = Build.VERSION.RELEASE;
                str7.getClass();
                c93 c93Var8 = new c93("X-Crashlytics-OS-Display-Version", rm3Var2.m9610c(str7));
                this.f14267c.getClass();
                Map mapM6506L2 = jh2.m6506L(c93Var5, c93Var6, c93Var7, c93Var8, new c93("X-Crashlytics-API-Client-Version", "3.0.8"));
                Log.d("FirebaseSessions", "Fetching settings from server.");
                tn3 tn3Var2 = this.f14268d;
                C2131iv c2131iv2 = new C2131iv(this, continuation2, 10);
                dg0 dg0Var2 = new dg0(i4, continuation2, i3);
                pn3Var.f13549a = dr2Var3;
                pn3Var.f13552d = 3;
                objM11678K = ym4.m11678K(tn3Var2.f16300b, new sn3(tn3Var2, mapM6506L2, c2131iv2, dg0Var2, null), pn3Var);
                if (objM11678K == vz1.getCOROUTINE_SUSPENDED()) {
                    objM11678K = Unit.INSTANCE;
                }
                if (objM11678K != coroutine_suspended) {
                    dr2Var2 = dr2Var3;
                    Unit unit6 = Unit.INSTANCE;
                    ((fr2) dr2Var2).m3857f(null);
                    return Unit.INSTANCE;
                }
            }
            return coroutine_suspended;
        } catch (Throwable th3) {
            th = th3;
            dr2Var2 = dr2Var;
            ((fr2) dr2Var2).m3857f(null);
            throw th;
        }
    }
}
