package p000;

import android.content.ContentValues;
import android.content.Context;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import io.ktor.http.LinkHeader;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.AbstractC2425a;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class yy2 implements pn1 {
    public static final C3066a Companion = new C3066a(null);

    /* JADX INFO: renamed from: f */
    public static final String[] f20148f = {LinkHeader.Parameters.Title, "message", "notification_id", "android_notification_id", "full_data", "created_time"};

    /* JADX INFO: renamed from: a */
    public final ck1 f20149a;

    /* JADX INFO: renamed from: b */
    public final mn1 f20150b;

    /* JADX INFO: renamed from: c */
    public final uk1 f20151c;

    /* JADX INFO: renamed from: d */
    public final mp1 f20152d;

    /* JADX INFO: renamed from: e */
    public final hk1 f20153e;

    public yy2(ck1 ck1Var, mn1 mn1Var, uk1 uk1Var, mp1 mp1Var, hk1 hk1Var) {
        ck1Var.getClass();
        mn1Var.getClass();
        uk1Var.getClass();
        mp1Var.getClass();
        hk1Var.getClass();
        this.f20149a = ck1Var;
        this.f20150b = mn1Var;
        this.f20151c = uk1Var;
        this.f20152d = mp1Var;
        this.f20153e = hk1Var;
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m11807a(yy2 yy2Var, int i, boolean z) throws IOException {
        yy2Var.getClass();
        String str = "android_notification_id = " + i + " AND opened = 0 AND dismissed = 0";
        ContentValues contentValues = new ContentValues();
        contentValues.put("dismissed", (Integer) 1);
        boolean z2 = ((ch0) yy2Var.f20151c).m1955a().m2846S("notification", contentValues, str, null) > 0;
        ((C1536hn) yy2Var.f20153e).m4530b();
        if (z) {
            mw2 mw2Var = mw2.f10847a;
            Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) yy2Var.f20149a).f3046e;
            context.getClass();
            mw2Var.getClass();
            mw2.m7592e(context).cancel(i);
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m11808b(String str, z80 z80Var) {
        ez2 ez2Var;
        yl3 yl3Var;
        if (z80Var instanceof ez2) {
            ez2Var = (ez2) z80Var;
            int i = ez2Var.f4698d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ez2Var.f4698d = i - Integer.MIN_VALUE;
            } else {
                ez2Var = new ez2(this, z80Var);
            }
        } else {
            ez2Var = new ez2(this, z80Var);
        }
        Object obj = ez2Var.f4696b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = ez2Var.f4698d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            if (str == null || "".equals(str)) {
                return Boolean.FALSE;
            }
            yl3 yl3Var2 = new yl3();
            kj0 kj0Var = in0.f7320a;
            cj0 cj0Var = cj0.f2297b;
            gz2 gz2Var = new gz2(str, this, yl3Var2, null);
            ez2Var.f4695a = yl3Var2;
            ez2Var.f4698d = 1;
            if (ym4.m11678K(cj0Var, gz2Var, ez2Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
            yl3Var = yl3Var2;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yl3Var = ez2Var.f4695a;
            AbstractC2425a.m6890b(obj);
        }
        return Boolean.valueOf(yl3Var.f19827a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public final Object m11809c(String str, boolean z, z80 z80Var) {
        hz2 hz2Var;
        bm3 bm3Var;
        if (z80Var instanceof hz2) {
            hz2Var = (hz2) z80Var;
            int i = hz2Var.f6874d;
            if ((i & Integer.MIN_VALUE) != 0) {
                hz2Var.f6874d = i - Integer.MIN_VALUE;
            } else {
                hz2Var = new hz2(this, z80Var);
            }
        } else {
            hz2Var = new hz2(this, z80Var);
        }
        Object obj = hz2Var.f6872b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = hz2Var.f6874d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            bm3 bm3Var2 = new bm3();
            boolean zM7903b = nz1.m7903b(str, "os_group_undefined");
            bm3 bm3Var3 = new bm3();
            bm3Var3.f1638a = zM7903b ? "group_id IS NULL" : "group_id = ?";
            bm3Var3.f1638a = vc4.m10665r(new StringBuilder(), (String) bm3Var3.f1638a, " AND dismissed = 0 AND opened = 0 AND ");
            StringBuilder sb = new StringBuilder();
            sb.append((String) bm3Var3.f1638a);
            sb.append(z ? "is_summary = 1" : "is_summary = 0");
            bm3Var3.f1638a = sb.toString();
            String[] strArr = zM7903b ? null : new String[]{str};
            kj0 kj0Var = in0.f7320a;
            cj0 cj0Var = cj0.f2297b;
            jz2 jz2Var = new jz2(this, bm3Var3, strArr, bm3Var2, null);
            hz2Var.f6871a = bm3Var2;
            hz2Var.f6874d = 1;
            if (ym4.m11678K(cj0Var, jz2Var, hz2Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
            bm3Var = bm3Var2;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bm3Var = hz2Var.f6871a;
            AbstractC2425a.m6890b(obj);
        }
        return bm3Var.f1638a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m11810d(String str, z80 z80Var) {
        kz2 kz2Var;
        bm3 bm3Var;
        if (z80Var instanceof kz2) {
            kz2Var = (kz2) z80Var;
            int i = kz2Var.f9554d;
            if ((i & Integer.MIN_VALUE) != 0) {
                kz2Var.f9554d = i - Integer.MIN_VALUE;
            } else {
                kz2Var = new kz2(this, z80Var);
            }
        } else {
            kz2Var = new kz2(this, z80Var);
        }
        Object obj = kz2Var.f9552b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = kz2Var.f9554d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            bm3 bm3Var2 = new bm3();
            kj0 kj0Var = in0.f7320a;
            cj0 cj0Var = cj0.f2297b;
            mz2 mz2Var = new mz2(this, str, bm3Var2, null);
            kz2Var.f9551a = bm3Var2;
            kz2Var.f9554d = 1;
            if (ym4.m11678K(cj0Var, mz2Var, kz2Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
            bm3Var = bm3Var2;
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bm3Var = kz2Var.f9551a;
            AbstractC2425a.m6890b(obj);
        }
        return bm3Var.f1638a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m11811e(int i, z80 z80Var) {
        nz2 nz2Var;
        bm3 bm3Var;
        if (z80Var instanceof nz2) {
            nz2Var = (nz2) z80Var;
            int i2 = nz2Var.f11492d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                nz2Var.f11492d = i2 - Integer.MIN_VALUE;
            } else {
                nz2Var = new nz2(this, z80Var);
            }
        } else {
            nz2Var = new nz2(this, z80Var);
        }
        Object obj = nz2Var.f11490b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = nz2Var.f11492d;
        if (i3 == 0) {
            AbstractC2425a.m6890b(obj);
            bm3 bm3Var2 = new bm3();
            kj0 kj0Var = in0.f7320a;
            cj0 cj0Var = cj0.f2297b;
            pz2 pz2Var = new pz2(this, i, bm3Var2, null);
            nz2Var.f11489a = bm3Var2;
            nz2Var.f11492d = 1;
            if (ym4.m11678K(cj0Var, pz2Var, nz2Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
            bm3Var = bm3Var2;
        } else {
            if (i3 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            bm3Var = nz2Var.f11489a;
            AbstractC2425a.m6890b(obj);
        }
        return bm3Var.f1638a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: f */
    public final Object m11812f(String str, z80 z80Var) {
        qz2 qz2Var;
        if (z80Var instanceof qz2) {
            qz2Var = (qz2) z80Var;
            int i = qz2Var.f14475d;
            if ((i & Integer.MIN_VALUE) != 0) {
                qz2Var.f14475d = i - Integer.MIN_VALUE;
            } else {
                qz2Var = new qz2(this, z80Var);
            }
        } else {
            qz2Var = new qz2(this, z80Var);
        }
        Object obj = qz2Var.f14473b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = qz2Var.f14475d;
        if (i2 != 0) {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ArrayList arrayList = qz2Var.f14472a;
            AbstractC2425a.m6890b(obj);
            return arrayList;
        }
        AbstractC2425a.m6890b(obj);
        ArrayList arrayList2 = new ArrayList();
        kj0 kj0Var = in0.f7320a;
        cj0 cj0Var = cj0.f2297b;
        sz2 sz2Var = new sz2(str, this, arrayList2, null);
        qz2Var.f14472a = arrayList2;
        qz2Var.f14475d = 1;
        return ym4.m11678K(cj0Var, sz2Var, qz2Var) == coroutine_suspended ? coroutine_suspended : arrayList2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m11813g(ArrayList arrayList, z80 z80Var) {
        tz2 tz2Var;
        if (z80Var instanceof tz2) {
            tz2Var = (tz2) z80Var;
            int i = tz2Var.f16635d;
            if ((i & Integer.MIN_VALUE) != 0) {
                tz2Var.f16635d = i - Integer.MIN_VALUE;
            } else {
                tz2Var = new tz2(this, z80Var);
            }
        } else {
            tz2Var = new tz2(this, z80Var);
        }
        Object obj = tz2Var.f16633b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = tz2Var.f16635d;
        if (i2 != 0) {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ArrayList arrayList2 = tz2Var.f16632a;
            AbstractC2425a.m6890b(obj);
            return arrayList2;
        }
        AbstractC2425a.m6890b(obj);
        ArrayList arrayList3 = new ArrayList();
        kj0 kj0Var = in0.f7320a;
        cj0 cj0Var = cj0.f2297b;
        vz2 vz2Var = new vz2(this, arrayList, arrayList3, null);
        tz2Var.f16632a = arrayList3;
        tz2Var.f16635d = 1;
        return ym4.m11678K(cj0Var, vz2Var, tz2Var) == coroutine_suspended ? coroutine_suspended : arrayList3;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: h */
    public final Object m11814h(int i, boolean z, z80 z80Var) {
        xz2 xz2Var;
        yl3 yl3Var;
        if (z80Var instanceof xz2) {
            xz2Var = (xz2) z80Var;
            int i2 = xz2Var.f19292d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                xz2Var.f19292d = i2 - Integer.MIN_VALUE;
            } else {
                xz2Var = new xz2(this, z80Var);
            }
        } else {
            xz2Var = new xz2(this, z80Var);
        }
        Object obj = xz2Var.f19290b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i3 = xz2Var.f19292d;
        if (i3 == 0) {
            AbstractC2425a.m6890b(obj);
            yl3 yl3Var2 = new yl3();
            kj0 kj0Var = in0.f7320a;
            cj0 cj0Var = cj0.f2297b;
            yz2 yz2Var = new yz2(yl3Var2, this, i, z, null);
            xz2Var.f19289a = yl3Var2;
            xz2Var.f19292d = 1;
            if (ym4.m11678K(cj0Var, yz2Var, xz2Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
            yl3Var = yl3Var2;
        } else {
            if (i3 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yl3Var = xz2Var.f19289a;
            AbstractC2425a.m6890b(obj);
        }
        return Boolean.valueOf(yl3Var.f19827a);
    }

    /* JADX INFO: renamed from: yy2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C3066a {
        public /* synthetic */ C3066a(si0 si0Var) {
            this();
        }

        private C3066a() {
        }
    }
}
