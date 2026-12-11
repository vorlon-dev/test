package p000;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class hy2 implements jn1 {

    /* JADX INFO: renamed from: a */
    public final fn1 f6861a;

    public hy2(fn1 fn1Var) {
        fn1Var.getClass();
        this.f6861a = fn1Var;
    }

    /* JADX INFO: renamed from: a */
    public final Object m4746a(Activity activity, Intent intent, ay2 ay2Var) {
        JSONObject jSONObjectM11851a;
        if (intent == null) {
            return Unit.INSTANCE;
        }
        xv2.f19215a.getClass();
        if (xv2.m11417c(intent.getExtras())) {
            Bundle extras = intent.getExtras();
            z02 z02Var = z02.f20195a;
            extras.getClass();
            z02Var.getClass();
            jSONObjectM11851a = z02.m11851a(extras);
            try {
                mw2.f10847a.getClass();
                String str = (String) new JSONObject(jSONObjectM11851a.optString("custom")).remove("actionId");
                if (str != null) {
                    jSONObjectM11851a.put("actionId", str);
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        } else {
            jSONObjectM11851a = null;
        }
        if (jSONObjectM11851a == null) {
            return Unit.INSTANCE;
        }
        Object objM4747b = m4747b(activity, jSONObjectM11851a, ay2Var);
        return objM4747b == vz1.getCOROUTINE_SUSPENDED() ? objM4747b : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007f, code lost:
    
        if (((p000.bx2) r6).m1674d(r7, r8, r0) == r1) goto L25;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m4747b(android.app.Activity r7, org.json.JSONObject r8, p000.z80 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof p000.gy2
            if (r0 == 0) goto L13
            r0 = r9
            gy2 r0 = (p000.gy2) r0
            int r1 = r0.f6240f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6240f = r1
            goto L18
        L13:
            gy2 r0 = new gy2
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f6238d
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f6240f
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3d
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2d
            kotlin.AbstractC2425a.m6890b(r9)
            goto L82
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            return r5
        L33:
            org.json.JSONObject r8 = r0.f6237c
            android.app.Activity r7 = r0.f6236b
            hy2 r6 = r0.f6235a
            kotlin.AbstractC2425a.m6890b(r9)
            goto L53
        L3d:
            kotlin.AbstractC2425a.m6890b(r9)
            r0.f6235a = r6
            r0.f6236b = r7
            r0.f6237c = r8
            r0.f6240f = r4
            fn1 r9 = r6.f6861a
            bx2 r9 = (p000.bx2) r9
            java.lang.Object r9 = r9.m1672b(r7, r8, r0)
            if (r9 != r1) goto L53
            goto L81
        L53:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L5e
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        L5e:
            fn1 r6 = r6.f6861a
            z02 r9 = p000.z02.f20195a
            r9.getClass()
            org.json.JSONArray r9 = new org.json.JSONArray
            r9.<init>()
            org.json.JSONArray r8 = r9.put(r8)
            r8.getClass()
            r0.f6235a = r5
            r0.f6236b = r5
            r0.f6237c = r5
            r0.f6240f = r3
            bx2 r6 = (p000.bx2) r6
            java.lang.Object r6 = r6.m1674d(r7, r8, r0)
            if (r6 != r1) goto L82
        L81:
            return r1
        L82:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.hy2.m4747b(android.app.Activity, org.json.JSONObject, z80):java.lang.Object");
    }
}
