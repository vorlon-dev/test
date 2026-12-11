package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fy2 implements in1 {

    /* JADX INFO: renamed from: a */
    public final vn1 f5454a;

    /* JADX INFO: renamed from: b */
    public final pn1 f5455b;

    /* JADX INFO: renamed from: c */
    public final g60 f5456c;

    /* JADX INFO: renamed from: d */
    public final fn1 f5457d;

    public fy2(vn1 vn1Var, pn1 pn1Var, g60 g60Var, fn1 fn1Var) {
        vn1Var.getClass();
        pn1Var.getClass();
        g60Var.getClass();
        fn1Var.getClass();
        this.f5454a = vn1Var;
        this.f5455b = pn1Var;
        this.f5456c = g60Var;
        this.f5457d = fn1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m3976a(JSONArray jSONArray, String str, z80 z80Var) {
        by2 by2Var;
        if (z80Var instanceof by2) {
            by2Var = (by2) z80Var;
            int i = by2Var.f1861d;
            if ((i & Integer.MIN_VALUE) != 0) {
                by2Var.f1861d = i - Integer.MIN_VALUE;
            } else {
                by2Var = new by2(this, z80Var);
            }
        } else {
            by2Var = new by2(this, z80Var);
        }
        Object objM11812f = by2Var.f1859b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = by2Var.f1861d;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM11812f);
            by2Var.f1858a = jSONArray;
            by2Var.f1861d = 1;
            objM11812f = ((yy2) this.f5455b).m11812f(str, by2Var);
            if (objM11812f == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            jSONArray = by2Var.f1858a;
            AbstractC2425a.m6890b(objM11812f);
        }
        Iterator it = ((List) objM11812f).iterator();
        while (it.hasNext()) {
            jSONArray.put(new JSONObject(((on1) it.next()).f12791c));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f6, code lost:
    
        if (r0 == r4) goto L42;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m3977b(android.content.Context r17, android.content.Intent r18, boolean r19, p000.z80 r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.fy2.m3977b(android.content.Context, android.content.Intent, boolean, z80):java.lang.Object");
    }

    /* JADX INFO: renamed from: c */
    public final Object m3978c(Context context, Intent intent, z80 z80Var) {
        if (!intent.hasExtra("onesignalData") && !intent.hasExtra("summary") && !intent.hasExtra("androidNotificationId")) {
            return Unit.INSTANCE;
        }
        if (intent.getBooleanExtra("action_button", false)) {
            context.getClass();
            new xx2(context).f19267b.cancel(null, intent.getIntExtra("androidNotificationId", 0));
            if (Build.VERSION.SDK_INT < 31) {
                context.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            }
        }
        Object objM3979d = m3979d(context, intent, z80Var);
        return objM3979d == vz1.getCOROUTINE_SUSPENDED() ? objM3979d : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:45:0x00f2 A[PHI: r2 r5 r6 r10 r11
  0x00f2: PHI (r2v8 android.content.Intent) = (r2v6 android.content.Intent), (r2v6 android.content.Intent), (r2v11 android.content.Intent) binds: [B:34:0x00bf, B:36:0x00c7, B:44:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x00f2: PHI (r5v8 android.content.Context) = (r5v7 android.content.Context), (r5v7 android.content.Context), (r5v10 android.content.Context) binds: [B:34:0x00bf, B:36:0x00c7, B:44:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x00f2: PHI (r6v5 fy2) = (r6v4 fy2), (r6v4 fy2), (r6v6 fy2) binds: [B:34:0x00bf, B:36:0x00c7, B:44:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x00f2: PHI (r10v6 boolean) = (r10v5 boolean), (r10v5 boolean), (r10v14 boolean) binds: [B:34:0x00bf, B:36:0x00c7, B:44:0x00ef] A[DONT_GENERATE, DONT_INLINE]
  0x00f2: PHI (r11v5 ax2) = (r11v4 ax2), (r11v4 ax2), (r11v9 ax2) binds: [B:34:0x00bf, B:36:0x00c7, B:44:0x00ef] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:47:0x0115  */
    /* JADX WARN: Code duplicated, block: B:49:0x012c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0130  */
    /* JADX WARN: Code duplicated, block: B:52:0x0144  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0096, code lost:
    
        if (r5 == r1) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x015f, code lost:
    
        if (((p000.bx2) r10).m1674d((android.app.Activity) r5, r11, r0) == r1) goto L54;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:45:0x00f2, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:47:0x0115, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:51:0x0130, please report this as an issue */
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m3979d(android.content.Context r11, android.content.Intent r12, p000.z80 r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 360
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.fy2.m3979d(android.content.Context, android.content.Intent, z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00df  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f0, code lost:
    
        if (r12.m3976a(r11, r13, r2) == r3) goto L48;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m3980e(android.content.Context r11, android.content.Intent r12, java.lang.String r13, p000.z80 r14) {
        /*
            Method dump skipped, instruction units count: 255
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.fy2.m3980e(android.content.Context, android.content.Intent, java.lang.String, z80):java.lang.Object");
    }
}
