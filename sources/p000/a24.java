package p000;

import android.util.Log;
import java.util.Map;
import java.util.Objects;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class a24 implements u14 {

    /* JADX INFO: renamed from: a */
    public final qz3 f37a;

    /* JADX INFO: renamed from: b */
    public final ry3 f38b;

    /* JADX INFO: renamed from: c */
    public final my3 f39c;

    /* JADX INFO: renamed from: d */
    public final ue4 f40d;

    /* JADX INFO: renamed from: e */
    public final vf0 f41e;

    /* JADX INFO: renamed from: f */
    public final bg3 f42f;

    /* JADX INFO: renamed from: g */
    public final fa0 f43g;

    /* JADX INFO: renamed from: h */
    public fy3 f44h;

    /* JADX INFO: renamed from: i */
    public boolean f45i;

    /* JADX INFO: renamed from: j */
    public boolean f46j;

    /* JADX INFO: renamed from: k */
    public String f47k;

    public a24(qz3 qz3Var, ry3 ry3Var, my3 my3Var, ue4 ue4Var, vf0 vf0Var, bg3 bg3Var, fa0 fa0Var) {
        qz3Var.getClass();
        ry3Var.getClass();
        my3Var.getClass();
        ue4Var.getClass();
        vf0Var.getClass();
        bg3Var.getClass();
        fa0Var.getClass();
        this.f37a = qz3Var;
        this.f38b = ry3Var;
        this.f39c = my3Var;
        this.f40d = ue4Var;
        this.f41e = vf0Var;
        this.f42f = bg3Var;
        this.f43g = fa0Var;
        this.f47k = "";
        ym4.m11704s(u30.m10266a(fa0Var), null, new w14(this, null, 0), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public static final Object m122a(a24 a24Var, String str, x14 x14Var, Continuation continuation) {
        z14 z14Var;
        String str2;
        if (continuation instanceof z14) {
            z14Var = (z14) continuation;
            int i = z14Var.f20213e;
            if ((i & Integer.MIN_VALUE) != 0) {
                z14Var.f20213e = i - Integer.MIN_VALUE;
            } else {
                z14Var = new z14(a24Var, continuation);
            }
        } else {
            z14Var = new z14(a24Var, continuation);
        }
        Object objM6229b = z14Var.f20211c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = z14Var.f20213e;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM6229b);
            if (nz1.m7903b(a24Var.f47k, str)) {
                return Unit.INSTANCE;
            }
            a24Var.f47k = str;
            j21 j21Var = j21.f8122a;
            z14Var.f20209a = str;
            z14Var.f20210b = x14Var;
            z14Var.f20213e = 1;
            objM6229b = j21Var.m6229b(z14Var);
            if (objM6229b == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            x14Var = z14Var.f20210b;
            str = z14Var.f20209a;
            AbstractC2425a.m6890b(objM6229b);
        }
        for (gb0 gb0Var : ((Map) objM6229b).values()) {
            mz3 mz3Var = new mz3(str);
            gb0Var.getClass();
            String str3 = "App Quality Sessions session changed: " + mz3Var;
            if (Log.isLoggable("FirebaseCrashlytics", 3)) {
                Log.d("FirebaseCrashlytics", str3, null);
            }
            lx4 lx4Var = gb0Var.f5734b;
            synchronized (lx4Var) {
                if (!Objects.equals((String) lx4Var.f10257d, str)) {
                    lx4.m7320K((kz0) lx4Var.f10255b, (String) lx4Var.f10256c, str);
                    lx4Var.f10257d = str;
                }
            }
            int iOrdinal = x14Var.ordinal();
            if (iOrdinal == 0) {
                str2 = "Notified " + lz3.f10277a + " of new session " + str;
            } else {
                if (iOrdinal != 1) {
                    C0522cg.m1945e();
                    return null;
                }
                str2 = "Notified " + lz3.f10277a + " of new fallback session " + str;
            }
            Log.d("FirebaseSessions", str2);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: b */
    public final void m123b() {
        this.f45i = false;
        if (this.f44h == null) {
            Log.d("FirebaseSessions", "App backgrounded, but local SessionData not initialized");
            return;
        }
        Log.d("FirebaseSessions", "App backgrounded on " + this.f42f.m1457a());
        ym4.m11704s(u30.m10266a(this.f43g), null, new w14(this, null, 1), 3);
    }

    /* JADX INFO: renamed from: c */
    public final void m124c() {
        this.f45i = true;
        fy3 fy3Var = this.f44h;
        if (fy3Var == null) {
            this.f46j = true;
            Log.d("FirebaseSessions", "App foregrounded, but local SessionData not initialized");
            return;
        }
        Continuation continuation = null;
        if (fy3Var == null) {
            nz1.m7896L("localSessionData");
            throw null;
        }
        Log.d("FirebaseSessions", "App foregrounded on " + this.f42f.m1457a());
        if (m126e(fy3Var) || m125d(fy3Var)) {
            ym4.m11704s(u30.m10266a(this.f43g), null, new C2131iv(this, fy3Var, continuation, 11), 3);
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m125d(fy3 fy3Var) {
        Map map = fy3Var.f5461c;
        boolean z = true;
        bg3 bg3Var = this.f42f;
        if (map == null) {
            Log.d("FirebaseSessions", "No process data for " + bg3Var.m1457a());
            return true;
        }
        bg3Var.getClass();
        zf3 zf3Var = (zf3) map.get(bg3Var.m1457a());
        if (zf3Var != null && zf3Var.f20483a == bg3Var.f1522c && nz1.m7903b(zf3Var.f20484b, (String) bg3Var.f1523d.getValue())) {
            z = false;
        }
        if (z) {
            Log.d("FirebaseSessions", "Process " + bg3Var.m1457a() + " is stale");
        }
        return z;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x003a  */
    /* JADX WARN: Code duplicated, block: B:13:0x0042  */
    /* JADX WARN: Code duplicated, block: B:18:0x004f  */
    /* JADX INFO: renamed from: e */
    public final boolean m126e(fy3 fy3Var) {
        ap0 ap0VarMo4758b;
        long jM9061A;
        te4 te4Var = fy3Var.f5460b;
        iy3 iy3Var = fy3Var.f5459a;
        if (te4Var == null) {
            Log.d("FirebaseSessions", "Session " + iy3Var.f7633a + " has not backgrounded yet");
            return false;
        }
        this.f40d.getClass();
        te4 te4VarM10375a = ue4.m10375a();
        zo0 zo0Var = ap0.Companion;
        long jM9062B = q65.m9062B(te4VarM10375a.f16062a - te4Var.f16062a, dp0.MILLISECONDS);
        qz3 qz3Var = this.f37a;
        ap0 ap0VarMo4758b2 = qz3Var.f14476a.mo4758b();
        if (ap0VarMo4758b2 != null) {
            jM9061A = ap0VarMo4758b2.f1043a;
            if (jM9061A <= 0 || ap0.m1203f(jM9061A)) {
                ap0VarMo4758b = qz3Var.f14477b.mo4758b();
                if (ap0VarMo4758b != null) {
                    jM9061A = ap0VarMo4758b.f1043a;
                    if (jM9061A > 0 || ap0.m1203f(jM9061A)) {
                        jM9061A = q65.m9061A(30, dp0.MINUTES);
                    }
                } else {
                    jM9061A = q65.m9061A(30, dp0.MINUTES);
                }
            }
        } else {
            ap0VarMo4758b = qz3Var.f14477b.mo4758b();
            if (ap0VarMo4758b != null) {
                jM9061A = ap0VarMo4758b.f1043a;
                if (jM9061A > 0) {
                    jM9061A = q65.m9061A(30, dp0.MINUTES);
                } else {
                    jM9061A = q65.m9061A(30, dp0.MINUTES);
                }
            } else {
                jM9061A = q65.m9061A(30, dp0.MINUTES);
            }
        }
        boolean z = ap0.m1200c(jM9062B, jM9061A) > 0;
        if (z) {
            Log.d("FirebaseSessions", "Session " + iy3Var.f7633a + " is expired");
        }
        return z;
    }
}
