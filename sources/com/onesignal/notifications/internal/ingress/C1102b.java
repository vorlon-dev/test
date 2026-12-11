package com.onesignal.notifications.internal.ingress;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import org.json.JSONException;
import org.json.JSONObject;
import p000.C0522cg;
import p000.C2434kt;
import p000.j13;
import p000.lx4;
import p000.n32;
import p000.nw2;
import p000.q65;
import p000.qd2;
import p000.qw2;
import p000.r53;
import p000.rw1;
import p000.rw2;
import p000.sw1;
import p000.sw2;
import p000.vw2;
import p000.vz1;
import p000.w53;
import p000.xh2;
import p000.xv2;
import p000.z80;

/* JADX INFO: renamed from: com.onesignal.notifications.internal.ingress.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1102b {

    /* JADX INFO: renamed from: a */
    public static final C1102b f3081a = new C1102b();

    /* JADX INFO: renamed from: b */
    public static volatile long f3082b = 5000;

    private C1102b() {
    }

    /* JADX INFO: renamed from: a */
    public static w53 m2626a(Context context) {
        context.getClass();
        r53 r53VarM7342r = new lx4(NotificationIngressDrainWorker.class).m7342r();
        j13 j13Var = j13.f8108a;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        return j13Var.m6225a(applicationContext).m5794a("OneSignalNotificationIngressDrain", 4, r53VarM7342r);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m2627b(Context context, z80 z80Var) throws Exception {
        nw2 nw2Var;
        if (z80Var instanceof nw2) {
            nw2Var = (nw2) z80Var;
            int i = nw2Var.f11427c;
            if ((i & Integer.MIN_VALUE) != 0) {
                nw2Var.f11427c = i - Integer.MIN_VALUE;
            } else {
                nw2Var = new nw2(this, z80Var);
            }
        } else {
            nw2Var = new nw2(this, z80Var);
        }
        Object objM9064D = nw2Var.f11425a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = nw2Var.f11427c;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(objM9064D);
                NotificationRestoreWorkManager.Companion.getClass();
                w53 w53VarM2630a = NotificationRestoreWorkManager.C1105a.m2630a(context, true);
                if (w53VarM2630a == null) {
                    return Unit.INSTANCE;
                }
                long j = f3082b;
                qw2 qw2Var = new qw2(w53VarM2630a, null);
                nw2Var.f11427c = 1;
                objM9064D = q65.m9064D(j, qw2Var, nw2Var);
                if (objM9064D == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(objM9064D);
            }
            boolean z = objM9064D != null;
            if (!z) {
                NotificationRestoreWorkManager.Companion.getClass();
                NotificationRestoreWorkManager.f3091b.set(false);
            }
            if (z) {
                return Unit.INSTANCE;
            }
            xh2.m11305k(n32.m7635k(new StringBuilder("Notification restore enqueue not confirmed within "), f3082b, "ms"));
            return null;
        } catch (Throwable th) {
            NotificationRestoreWorkManager.Companion.getClass();
            NotificationRestoreWorkManager.f3091b.set(false);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX INFO: renamed from: c */
    public final Object m2628c(Context context, Intent intent, Bundle bundle, z80 z80Var) throws JSONException {
        rw2 rw2Var;
        if (z80Var instanceof rw2) {
            rw2Var = (rw2) z80Var;
            int i = rw2Var.f15053c;
            if ((i & Integer.MIN_VALUE) != 0) {
                rw2Var.f15053c = i - Integer.MIN_VALUE;
            } else {
                rw2Var = new rw2(this, z80Var);
            }
        } else {
            rw2Var = new rw2(this, z80Var);
        }
        Object obj = rw2Var.f15051a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = rw2Var.f15053c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            xv2 xv2Var = xv2.f19215a;
            C2434kt.f9439a.getClass();
            bundle.getClass();
            JSONObject jSONObject = new JSONObject();
            for (String str : bundle.keySet()) {
                jSONObject.put(str, bundle.get(str));
            }
            xv2Var.getClass();
            String strM11415a = xv2.m11415a(jSONObject);
            if (strM11415a == null) {
                return Boolean.FALSE;
            }
            String strConcat = "fcm:".concat(strM11415a);
            rw1 rw1Var = rw1.FCM;
            String action = intent.getAction();
            C2434kt.f9439a.getClass();
            C1101a.Companion.m2625a(context).m2624i(new sw1(strConcat, rw1Var, action, C2434kt.m6918b(bundle), System.currentTimeMillis(), 0, 32, null));
            rw2Var.f15053c = 1;
            if (m2629d(context, rw2Var) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        return Boolean.TRUE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m2629d(Context context, z80 z80Var) {
        sw2 sw2Var;
        if (z80Var instanceof sw2) {
            sw2Var = (sw2) z80Var;
            int i = sw2Var.f15728c;
            if ((i & Integer.MIN_VALUE) != 0) {
                sw2Var.f15728c = i - Integer.MIN_VALUE;
            } else {
                sw2Var = new sw2(this, z80Var);
            }
        } else {
            sw2Var = new sw2(this, z80Var);
        }
        Object objM9064D = sw2Var.f15726a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = sw2Var.f15728c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM9064D);
            w53 w53VarM2626a = m2626a(context);
            if (w53VarM2626a == null) {
                return Unit.INSTANCE;
            }
            long j = f3082b;
            vw2 vw2Var = new vw2(w53VarM2626a, null);
            sw2Var.f15728c = 1;
            objM9064D = q65.m9064D(j, vw2Var, sw2Var);
            if (objM9064D == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objM9064D);
        }
        if (objM9064D == null) {
            qd2.m9189d("Notification ingress drain enqueue not confirmed within " + f3082b + "ms");
        }
        return Unit.INSTANCE;
    }
}
