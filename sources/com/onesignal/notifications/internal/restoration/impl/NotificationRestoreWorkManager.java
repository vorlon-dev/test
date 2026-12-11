package com.onesignal.notifications.internal.restoration.impl;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.AbstractC2425a;
import p000.C0522cg;
import p000.d03;
import p000.gc2;
import p000.j13;
import p000.lx4;
import p000.m33;
import p000.mw2;
import p000.qd2;
import p000.qn1;
import p000.r82;
import p000.rn1;
import p000.s82;
import p000.si0;
import p000.u82;
import p000.vz1;
import p000.w53;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class NotificationRestoreWorkManager implements rn1 {
    public static final C1105a Companion = new C1105a(null);

    /* JADX INFO: renamed from: a */
    public static final String f3090a;

    /* JADX INFO: renamed from: b */
    public static final AtomicBoolean f3091b;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class NotificationRestoreWorker extends CoroutineWorker {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NotificationRestoreWorker(Context context, WorkerParameters workerParameters) {
            super(context, workerParameters);
            context.getClass();
            workerParameters.getClass();
        }

        /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
        /* JADX WARN: Code duplicated, block: B:36:0x00b1  */
        /* JADX WARN: Code duplicated, block: B:38:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:40:0x00bf  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // androidx.work.CoroutineWorker
        /* JADX INFO: renamed from: g */
        public final Object mo1170g(z80 z80Var) {
            C1106a c1106a;
            NotificationRestoreWorker notificationRestoreWorker;
            Context context;
            NotificationRestoreWorker notificationRestoreWorker2;
            if (z80Var instanceof C1106a) {
                c1106a = (C1106a) z80Var;
                int i = c1106a.f3096e;
                if ((i & Integer.MIN_VALUE) != 0) {
                    c1106a.f3096e = i - Integer.MIN_VALUE;
                } else {
                    c1106a = new C1106a(this, z80Var);
                }
            } else {
                c1106a = new C1106a(this, z80Var);
            }
            Object objM2841b = c1106a.f3094c;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i2 = c1106a.f3096e;
            if (i2 != 0) {
                if (i2 == 1) {
                    context = c1106a.f3093b;
                    notificationRestoreWorker = c1106a.f3092a;
                    AbstractC2425a.m6890b(objM2841b);
                } else {
                    if (i2 != 2) {
                        C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    notificationRestoreWorker2 = c1106a.f3092a;
                    AbstractC2425a.m6890b(objM2841b);
                }
                if (((Boolean) objM2841b).booleanValue()) {
                    return u82.m10334a();
                }
                return notificationRestoreWorker2.f17530b.f993c + 1 >= 3 ? new r82() : new s82();
            }
            AbstractC2425a.m6890b(objM2841b);
            Context context2 = this.f17529a;
            context2.getClass();
            c1106a.f3092a = this;
            c1106a.f3093b = context2;
            c1106a.f3096e = 1;
            Object objM7376h = m33.m7376h(context2, c1106a);
            if (objM7376h != coroutine_suspended) {
                notificationRestoreWorker = this;
                context = context2;
                objM2841b = objM7376h;
            }
            return coroutine_suspended;
            if (!((Boolean) objM2841b).booleanValue()) {
                qd2.m9189d("NotificationRestoreWorker skipped due to failed OneSignal init");
                return u82.m10334a();
            }
            mw2.f10847a.getClass();
            if (!mw2.m7588a(context, null)) {
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.DEBUG, "NotificationRestoreWorker failed: Notifications disabled", null);
                return new r82();
            }
            m33.f10330a.getClass();
            qn1 qn1Var = (qn1) m33.m7373e().mo3527a(qn1.class);
            c1106a.f3092a = notificationRestoreWorker;
            c1106a.f3093b = null;
            c1106a.f3096e = 2;
            objM2841b = ((d03) qn1Var).m2841b(c1106a);
            if (objM2841b != coroutine_suspended) {
                notificationRestoreWorker2 = notificationRestoreWorker;
                if (((Boolean) objM2841b).booleanValue()) {
                    return u82.m10334a();
                }
                if (notificationRestoreWorker2.f17530b.f993c + 1 >= 3) {
                }
            }
            return coroutine_suspended;
        }
    }

    static {
        String canonicalName = NotificationRestoreWorker.class.getCanonicalName();
        if (canonicalName == null) {
            canonicalName = NotificationRestoreWorker.class.getName();
        }
        f3090a = canonicalName;
        f3091b = new AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.restoration.impl.NotificationRestoreWorkManager$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1105a {
        public /* synthetic */ C1105a(si0 si0Var) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public static w53 m2630a(Context context, boolean z) throws Exception {
            context.getClass();
            if (!NotificationRestoreWorkManager.f3091b.compareAndSet(false, true)) {
                return null;
            }
            long j = z ? 15L : 0L;
            try {
                lx4 lx4Var = new lx4(NotificationRestoreWorker.class);
                lx4Var.m7336O(j);
                return j13.f8108a.m6225a(context).m5794a(NotificationRestoreWorkManager.f3090a, 2, lx4Var.m7342r());
            } catch (Exception e) {
                NotificationRestoreWorkManager.f3091b.set(false);
                throw e;
            } catch (LinkageError e2) {
                NotificationRestoreWorkManager.f3091b.set(false);
                throw e2;
            }
        }

        private C1105a() {
        }
    }
}
