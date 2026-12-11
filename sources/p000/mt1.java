package p000;

import androidx.media3.exoplayer.upstream.CmcdData;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class mt1 implements ik1 {

    /* JADX INFO: renamed from: a */
    public final ml1 f10787a;

    /* JADX INFO: renamed from: b */
    public final ck1 f10788b;

    /* JADX INFO: renamed from: c */
    public final bn1 f10789c;

    /* JADX INFO: renamed from: d */
    public final um1 f10790d;

    /* JADX INFO: renamed from: e */
    public final fn1 f10791e;

    /* JADX INFO: renamed from: f */
    public final yv1 f10792f;

    /* JADX INFO: renamed from: v */
    public final mp1 f10793v;

    public mt1(ml1 ml1Var, ck1 ck1Var, bn1 bn1Var, um1 um1Var, fn1 fn1Var, yv1 yv1Var, mp1 mp1Var) {
        ml1Var.getClass();
        ck1Var.getClass();
        bn1Var.getClass();
        um1Var.getClass();
        fn1Var.getClass();
        yv1Var.getClass();
        mp1Var.getClass();
        this.f10787a = ml1Var;
        this.f10788b = ck1Var;
        this.f10789c = bn1Var;
        this.f10790d = um1Var;
        this.f10791e = fn1Var;
        this.f10792f = yv1Var;
        this.f10793v = mp1Var;
    }

    /* JADX INFO: renamed from: c */
    public static String m7556c(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        try {
            mw2.f10847a.getClass();
            jSONObject.getClass();
            JSONObject jSONObject2 = new JSONObject(jSONObject.optString("custom"));
            if (jSONObject2.has(CmcdData.OBJECT_TYPE_AUDIO_ONLY) && (jSONObjectOptJSONObject = jSONObject2.optJSONObject(CmcdData.OBJECT_TYPE_AUDIO_ONLY)) != null && jSONObjectOptJSONObject.has("os_in_app_message_preview_id")) {
                return jSONObjectOptJSONObject.optString("os_in_app_message_preview_id");
            }
            return null;
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007a, code lost:
    
        if (r9 == r1) goto L25;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7557a(android.app.Activity r7, org.json.JSONObject r8, p000.z80 r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof p000.kt1
            if (r0 == 0) goto L13
            r0 = r9
            kt1 r0 = (p000.kt1) r0
            int r1 = r0.f9446e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f9446e = r1
            goto L18
        L13:
            kt1 r0 = new kt1
            r0.<init>(r6, r9)
        L18:
            java.lang.Object r9 = r0.f9444c
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f9446e
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3f
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2f
            mt1 r6 = r0.f9442a
            kotlin.AbstractC2425a.m6890b(r9)
            goto L7d
        L2f:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            return r3
        L35:
            java.lang.String r6 = r0.f9443b
            mt1 r7 = r0.f9442a
            kotlin.AbstractC2425a.m6890b(r9)
            r9 = r6
            r6 = r7
            goto L68
        L3f:
            kotlin.AbstractC2425a.m6890b(r9)
            java.lang.String r9 = m7556c(r8)
            if (r9 != 0) goto L4b
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L4b:
            org.json.JSONArray r2 = new org.json.JSONArray
            r2.<init>()
            org.json.JSONArray r8 = r2.put(r8)
            r8.getClass()
            r0.f9442a = r6
            r0.f9443b = r9
            r0.f9446e = r5
            um1 r2 = r6.f10790d
            bx2 r2 = (p000.bx2) r2
            java.lang.Object r7 = r2.m1675e(r7, r8, r0)
            if (r7 != r1) goto L68
            goto L7c
        L68:
            yv1 r7 = r6.f10792f
            r7.f20033b = r9
            ml1 r7 = r6.f10787a
            r0.f9442a = r6
            r0.f9443b = r3
            r0.f9446e = r4
            rs1 r7 = (p000.rs1) r7
            java.lang.Object r9 = r7.m9645c(r9, r0)
            if (r9 != r1) goto L7d
        L7c:
            return r1
        L7d:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r7 = r9.booleanValue()
            if (r7 != 0) goto L89
            yv1 r6 = r6.f10792f
            r6.f20033b = r3
        L89:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.mt1.m7557a(android.app.Activity, org.json.JSONObject, z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005f, code lost:
    
        if (r8 == r1) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008d, code lost:
    
        if (r6.m11102g(r8, r0) == r1) goto L32;
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m7558b(org.json.JSONObject r7, p000.z80 r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof p000.lt1
            if (r0 == 0) goto L13
            r0 = r8
            lt1 r0 = (p000.lt1) r0
            int r1 = r0.f10167d
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f10167d = r1
            goto L18
        L13:
            lt1 r0 = new lt1
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f10165b
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f10167d
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L39
            if (r2 == r5) goto L33
            if (r2 != r4) goto L2d
            kotlin.AbstractC2425a.m6890b(r8)
            goto L90
        L2d:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r6)
            return r3
        L33:
            mt1 r6 = r0.f10164a
            kotlin.AbstractC2425a.m6890b(r8)
            goto L62
        L39:
            kotlin.AbstractC2425a.m6890b(r8)
            java.lang.String r8 = m7556c(r7)
            if (r8 != 0) goto L45
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
            return r6
        L45:
            ck1 r2 = r6.f10788b
            com.onesignal.core.internal.application.impl.a r2 = (com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a) r2
            boolean r2 = r2.m2608e()
            if (r2 == 0) goto L6f
            yv1 r7 = r6.f10792f
            r7.f20033b = r8
            r0.f10164a = r6
            r0.f10167d = r5
            ml1 r7 = r6.f10787a
            rs1 r7 = (p000.rs1) r7
            java.lang.Object r8 = r7.m9645c(r8, r0)
            if (r8 != r1) goto L62
            goto L8f
        L62:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r7 = r8.booleanValue()
            if (r7 != 0) goto L90
            yv1 r6 = r6.f10792f
            r6.f20033b = r3
            goto L90
        L6f:
            yv2 r8 = new yv2
            mp1 r2 = r6.f10793v
            r8.<init>(r7, r2)
            r0.f10167d = r4
            bn1 r6 = r6.f10789c
            wv2 r6 = (p000.wv2) r6
            com.onesignal.common.AndroidUtils r7 = com.onesignal.common.AndroidUtils.f3031a
            r7.getClass()
            boolean r7 = com.onesignal.common.AndroidUtils.m2597g()
            if (r7 != 0) goto L93
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            java.lang.Object r6 = r6.m11102g(r8, r0)
            if (r6 != r1) goto L90
        L8f:
            return r1
        L90:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            return r6
        L93:
            nf2 r6 = new nf2
            java.lang.String r7 = "Process for showing a notification should never been done on Main Thread!"
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.mt1.m7558b(org.json.JSONObject, z80):java.lang.Object");
    }

    @Override // p000.ik1
    /* JADX INFO: renamed from: i */
    public final void mo4952i() {
        ((bx2) this.f10791e).f1831j.f6176a = this;
    }
}
