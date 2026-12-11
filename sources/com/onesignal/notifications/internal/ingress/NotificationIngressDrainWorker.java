package com.onesignal.notifications.internal.ingress;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import org.json.JSONException;
import p000.C0522cg;
import p000.C2434kt;
import p000.fy2;
import p000.gc2;
import p000.in1;
import p000.m33;
import p000.qd2;
import p000.rw1;
import p000.si0;
import p000.sw1;
import p000.tu2;
import p000.vz1;
import p000.xm1;
import p000.xw2;
import p000.z80;
import p000.zw2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class NotificationIngressDrainWorker extends CoroutineWorker {
    public static final C1100a Companion = new C1100a(null);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationIngressDrainWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
    }

    /* JADX WARN: Code duplicated, block: B:53:0x011f  */
    /* JADX WARN: Code duplicated, block: B:60:0x0142 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:61:0x0144  */
    /* JADX WARN: Code duplicated, block: B:62:0x014a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0133, code lost:
    
        if (r0 == r3) goto L55;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x0133 -> B:56:0x0136). Please report as a decompilation issue!!! */
    @Override // androidx.work.CoroutineWorker
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object mo1170g(p000.z80 r21) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.ingress.NotificationIngressDrainWorker.mo1170g(z80):java.lang.Object");
    }

    /* JADX INFO: renamed from: h */
    public final Object m2620h(sw1 sw1Var, zw2 zw2Var) {
        Intent intent = new Intent(sw1Var.f15722c);
        C2434kt c2434kt = C2434kt.f9439a;
        String str = sw1Var.f15723d;
        c2434kt.getClass();
        Intent intentPutExtras = intent.putExtras(C2434kt.m6917a(str));
        intentPutExtras.getClass();
        m33.f10330a.getClass();
        in1 in1Var = (in1) m33.m7373e().mo3527a(in1.class);
        Context context = this.f17529a;
        context.getClass();
        Object objM3978c = ((fy2) in1Var).m3978c(context, intentPutExtras, zw2Var);
        return objM3978c == vz1.getCOROUTINE_SUSPENDED() ? objM3978c : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: i */
    public final void m2621i(sw1 sw1Var) throws JSONException {
        C2434kt c2434kt = C2434kt.f9439a;
        String str = sw1Var.f15723d;
        c2434kt.getClass();
        Bundle bundleM6917a = C2434kt.m6917a(str);
        m33.f10330a.getClass();
        xm1 xm1Var = (xm1) m33.m7373e().mo3527a(xm1.class);
        Context context = this.f17529a;
        context.getClass();
        ((tu2) xm1Var).m10154a(context, bundleM6917a);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: j */
    public final Object m2622j(C1101a c1101a, sw1 sw1Var, z80 z80Var) {
        zw2 zw2Var;
        if (z80Var instanceof zw2) {
            zw2Var = (zw2) z80Var;
            int i = zw2Var.f20797f;
            if ((i & Integer.MIN_VALUE) != 0) {
                zw2Var.f20797f = i - Integer.MIN_VALUE;
            } else {
                zw2Var = new zw2(this, z80Var);
            }
        } else {
            zw2Var = new zw2(this, z80Var);
        }
        Object obj = zw2Var.f20795d;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = zw2Var.f20797f;
        boolean z = false;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                rw1 rw1Var = sw1Var.f15721b;
                String str = sw1Var.f15720a;
                if (rw1Var == null) {
                    qd2.m9189d("Dropping notification ingress " + str + " with unknown kind");
                    c1101a.m2623b(str);
                } else if (System.currentTimeMillis() - sw1Var.f15724e >= 86400000) {
                    qd2.m9189d("Dropping expired notification ingress " + str);
                    c1101a.m2623b(str);
                } else {
                    rw1 rw1Var2 = sw1Var.f15721b;
                    int i3 = rw1Var2 == null ? -1 : xw2.f19244a[rw1Var2.ordinal()];
                    if (i3 == 1) {
                        m2621i(sw1Var);
                    } else if (i3 == 2) {
                        zw2Var.f20792a = this;
                        zw2Var.f20793b = c1101a;
                        zw2Var.f20794c = sw1Var;
                        zw2Var.f20797f = 1;
                        if (m2620h(sw1Var, zw2Var) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                }
                return Boolean.valueOf(z);
            }
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            sw1Var = zw2Var.f20794c;
            c1101a = zw2Var.f20793b;
            this = zw2Var.f20792a;
            AbstractC2425a.m6890b(obj);
            c1101a.m2623b(sw1Var.f15720a);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception e2) {
            this.getClass();
            int i4 = sw1Var.f15725f + 1;
            String str2 = sw1Var.f15720a;
            if (i4 >= 3) {
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.ERROR, "Dropping notification ingress " + str2 + " after " + i4 + " attempts", e2);
                c1101a.m2623b(str2);
            } else {
                qd2 qd2Var2 = qd2.f14085a;
                qd2.m9188c(gc2.WARN, "Notification ingress " + str2 + " failed attempt " + i4, e2);
                c1101a.getClass();
                str2.getClass();
                ContentValues contentValues = new ContentValues();
                contentValues.put("attempt_count", Integer.valueOf(i4));
                c1101a.getWritableDatabase().update("notification_ingress", contentValues, "id = ?", new String[]{str2});
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.ingress.NotificationIngressDrainWorker$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1100a {
        public /* synthetic */ C1100a(si0 si0Var) {
            this();
        }

        private C1100a() {
        }
    }
}
