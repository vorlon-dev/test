package com.onesignal.notifications.internal.receivereceipt.impl;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import p000.ck1;
import p000.g60;
import p000.kp1;
import p000.si0;
import p000.uo1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class ReceiveReceiptWorkManager implements uo1 {
    public static final C1103a Companion = new C1103a(null);

    /* JADX INFO: renamed from: a */
    public final ck1 f3083a;

    /* JADX INFO: renamed from: b */
    public final g60 f3084b;

    /* JADX INFO: renamed from: c */
    public final kp1 f3085c;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class ReceiveReceiptWorker extends CoroutineWorker {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ReceiveReceiptWorker(Context context, WorkerParameters workerParameters) {
            super(context, workerParameters);
            context.getClass();
            workerParameters.getClass();
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:36:0x00ac, code lost:
        
            if (((p000.rl3) r3).m9564a(r2, r7, r8, r0) == r1) goto L37;
         */
        @Override // androidx.work.CoroutineWorker
        /* JADX INFO: renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object mo1170g(p000.z80 r8) {
            /*
                r7 = this;
                boolean r0 = r8 instanceof com.onesignal.notifications.internal.receivereceipt.impl.C1104a
                if (r0 == 0) goto L13
                r0 = r8
                com.onesignal.notifications.internal.receivereceipt.impl.a r0 = (com.onesignal.notifications.internal.receivereceipt.impl.C1104a) r0
                int r1 = r0.f3089d
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.f3089d = r1
                goto L18
            L13:
                com.onesignal.notifications.internal.receivereceipt.impl.a r0 = new com.onesignal.notifications.internal.receivereceipt.impl.a
                r0.<init>(r7, r8)
            L18:
                java.lang.Object r8 = r0.f3087b
                java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
                int r2 = r0.f3089d
                r3 = 1
                r4 = 0
                r5 = 2
                if (r2 == 0) goto L3a
                if (r2 == r3) goto L34
                if (r2 != r5) goto L2e
                kotlin.AbstractC2425a.m6890b(r8)
                goto Laf
            L2e:
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                p000.C0522cg.m1953m(r7)
                return r4
            L34:
                com.onesignal.notifications.internal.receivereceipt.impl.ReceiveReceiptWorkManager$ReceiveReceiptWorker r7 = r0.f3086a
                kotlin.AbstractC2425a.m6890b(r8)
                goto L4d
            L3a:
                kotlin.AbstractC2425a.m6890b(r8)
                android.content.Context r8 = r7.f17529a
                r8.getClass()
                r0.f3086a = r7
                r0.f3089d = r3
                java.lang.Object r8 = p000.m33.m7376h(r8, r0)
                if (r8 != r1) goto L4d
                goto Lae
            L4d:
                java.lang.Boolean r8 = (java.lang.Boolean) r8
                boolean r8 = r8.booleanValue()
                if (r8 != 0) goto L5f
                java.lang.String r7 = "ReceiveReceiptWorker skipped due to failed OneSignal initialization"
                p000.qd2.m9189d(r7)
                t82 r7 = p000.u82.m10334a()
                return r7
            L5f:
                androidx.work.WorkerParameters r7 = r7.f17530b
                hf0 r8 = r7.f992b
                java.lang.String r2 = "os_notification_id"
                java.lang.String r8 = r8.m4508b(r2)
                if (r8 != 0) goto L71
                r82 r7 = new r82
                r7.<init>()
                return r7
            L71:
                hf0 r2 = r7.f992b
                java.lang.String r3 = "os_app_id"
                java.lang.String r2 = r2.m4508b(r3)
                if (r2 != 0) goto L81
                r82 r7 = new r82
                r7.<init>()
                return r7
            L81:
                hf0 r7 = r7.f992b
                java.lang.String r3 = "os_subscription_id"
                java.lang.String r7 = r7.m4508b(r3)
                if (r7 != 0) goto L91
                r82 r7 = new r82
                r7.<init>()
                return r7
            L91:
                m33 r3 = p000.m33.f10330a
                r3.getClass()
                zo1 r3 = p000.m33.m7373e()
                java.lang.Class<to1> r6 = p000.to1.class
                java.lang.Object r3 = r3.mo3527a(r6)
                to1 r3 = (p000.to1) r3
                r0.f3086a = r4
                r0.f3089d = r5
                rl3 r3 = (p000.rl3) r3
                java.lang.Object r7 = r3.m9564a(r2, r7, r8, r0)
                if (r7 != r1) goto Laf
            Lae:
                return r1
            Laf:
                t82 r7 = p000.u82.m10334a()
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: com.onesignal.notifications.internal.receivereceipt.impl.ReceiveReceiptWorkManager.ReceiveReceiptWorker.mo1170g(z80):java.lang.Object");
        }
    }

    public ReceiveReceiptWorkManager(ck1 ck1Var, g60 g60Var, kp1 kp1Var) {
        ck1Var.getClass();
        g60Var.getClass();
        kp1Var.getClass();
        this.f3083a = ck1Var;
        this.f3084b = g60Var;
        this.f3085c = kp1Var;
    }

    /* JADX INFO: renamed from: com.onesignal.notifications.internal.receivereceipt.impl.ReceiveReceiptWorkManager$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1103a {
        public /* synthetic */ C1103a(si0 si0Var) {
            this();
        }

        private C1103a() {
        }
    }
}
