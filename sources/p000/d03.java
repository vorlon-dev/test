package p000;

import android.content.Context;
import android.service.notification.StatusBarNotification;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC1093a;
import com.onesignal.notifications.internal.generation.impl.NotificationGenerationWorkManager;
import java.util.ArrayList;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class d03 implements qn1 {
    public static final C1294a Companion = new C1294a(null);

    /* JADX INFO: renamed from: a */
    public final ck1 f3347a;

    /* JADX INFO: renamed from: b */
    public final dn1 f3348b;

    /* JADX INFO: renamed from: c */
    public final pn1 f3349c;

    /* JADX INFO: renamed from: d */
    public final hk1 f3350d;

    public d03(ck1 ck1Var, dn1 dn1Var, pn1 pn1Var, hk1 hk1Var) {
        ck1Var.getClass();
        dn1Var.getClass();
        pn1Var.getClass();
        hk1Var.getClass();
        this.f3347a = ck1Var;
        this.f3348b = dn1Var;
        this.f3349c = pn1Var;
        this.f3350d = hk1Var;
    }

    /* JADX INFO: renamed from: a */
    public final ArrayList m2840a() {
        mw2 mw2Var = mw2.f10847a;
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f3347a).f3046e;
        context.getClass();
        mw2Var.getClass();
        StatusBarNotification[] statusBarNotificationArrM7590c = mw2.m7590c(context);
        if (statusBarNotificationArrM7590c.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (StatusBarNotification statusBarNotification : statusBarNotificationArrM7590c) {
            arrayList.add(Integer.valueOf(statusBarNotification.getId()));
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0071 A[Catch: all -> 0x0034, CancellationException -> 0x00ae, TryCatch #2 {CancellationException -> 0x00ae, all -> 0x0034, blocks: (B:13:0x0030, B:33:0x008a, B:28:0x006b, B:30:0x0071, B:38:0x0097, B:20:0x003f, B:26:0x0062, B:23:0x004f), top: B:45:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0097 A[Catch: all -> 0x0034, CancellationException -> 0x00ae, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00ae, all -> 0x0034, blocks: (B:13:0x0030, B:33:0x008a, B:28:0x006b, B:30:0x0071, B:38:0x0097, B:20:0x003f, B:26:0x0062, B:23:0x004f), top: B:45:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0087, code lost:
    
        if (r10 == r1) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0087 -> B:33:0x008a). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m2841b(p000.z80 r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof p000.e03
            if (r0 == 0) goto L13
            r0 = r10
            e03 r0 = (p000.e03) r0
            int r1 = r0.f4015f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4015f = r1
            goto L18
        L13:
            e03 r0 = new e03
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.f4013d
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f4015f
            r3 = 0
            r4 = 0
            r5 = 2
            r6 = 1
            if (r2 == 0) goto L43
            if (r2 == r6) goto L3d
            if (r2 != r5) goto L37
            int r9 = r0.f4012c
            java.util.Iterator r2 = r0.f4011b
            d03 r3 = r0.f4010a
            kotlin.AbstractC2425a.m6890b(r10)     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            goto L8a
        L34:
            r9 = move-exception
            goto La0
        L37:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r9)
            return r3
        L3d:
            d03 r9 = r0.f4010a
            kotlin.AbstractC2425a.m6890b(r10)     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            goto L62
        L43:
            kotlin.AbstractC2425a.m6890b(r10)
            qd2 r10 = p000.qd2.f14085a
            gc2 r10 = p000.gc2.INFO
            java.lang.String r2 = "Restoring notifications"
            p000.qd2.m9188c(r10, r2, r3)
            java.util.ArrayList r10 = r9.m2840a()     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            pn1 r2 = r9.f3349c     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            r0.f4010a = r9     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            r0.f4015f = r6     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            yy2 r2 = (p000.yy2) r2     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            java.lang.Object r10 = r2.m11813g(r10, r0)     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            if (r10 != r1) goto L62
            goto L89
        L62:
            java.util.List r10 = (java.util.List) r10     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            java.util.Iterator r10 = r10.iterator()     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            r3 = r9
            r2 = r10
        L6a:
            r9 = r6
        L6b:
            boolean r10 = r2.hasNext()     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            if (r10 == 0) goto L97
            java.lang.Object r10 = r2.next()     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            on1 r10 = (p000.on1) r10     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            g03 r7 = p000.g03.SHADE_RESTORE     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            r0.f4010a = r3     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            r0.f4011b = r2     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            r0.f4012c = r9     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            r0.f4015f = r5     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            r8 = 200(0xc8, float:2.8E-43)
            java.lang.Object r10 = r3.m2842c(r10, r7, r8, r0)     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            if (r10 != r1) goto L8a
        L89:
            return r1
        L8a:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            boolean r10 = r10.booleanValue()     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            if (r10 == 0) goto L95
            if (r9 == 0) goto L95
            goto L6a
        L95:
            r9 = r4
            goto L6b
        L97:
            hk1 r10 = r3.f3350d     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            hn r10 = (p000.C1536hn) r10     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            r10.m4530b()     // Catch: java.lang.Throwable -> L34 java.util.concurrent.CancellationException -> Lae
            r4 = r9
            goto La9
        La0:
            qd2 r10 = p000.qd2.f14085a
            gc2 r10 = p000.gc2.WARN
            java.lang.String r0 = "Error restoring notification records! "
            p000.qd2.m9188c(r10, r0, r9)
        La9:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r4)
            return r9
        Lae:
            r9 = move-exception
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.d03.m2841b(z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX INFO: renamed from: c */
    public final Object m2842c(on1 on1Var, g03 g03Var, int i, z80 z80Var) {
        f03 f03Var;
        int i2;
        if (z80Var instanceof f03) {
            f03Var = (f03) z80Var;
            int i3 = f03Var.f4717d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                f03Var.f4717d = i3 - Integer.MIN_VALUE;
            } else {
                f03Var = new f03(this, z80Var);
            }
        } else {
            f03Var = new f03(this, z80Var);
        }
        Object obj = f03Var.f4715b;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i4 = f03Var.f4717d;
        if (i4 == 0) {
            AbstractC2425a.m6890b(obj);
            try {
                dn1 dn1Var = this.f3348b;
                Context context = ((ViewTreeObserverOnGlobalLayoutListenerC1093a) this.f3347a).f3046e;
                context.getClass();
                ((NotificationGenerationWorkManager) dn1Var).m2617a(context, on1Var.f12790b, on1Var.f12789a, new JSONObject(on1Var.f12791c), on1Var.f12792d, g03Var);
                i2 = 1;
            } catch (CancellationException e) {
                throw e;
            } catch (Exception e2) {
                String strConcat = "Failed to enqueue restore for notification ".concat(on1Var.f12790b);
                qd2 qd2Var = qd2.f14085a;
                qd2.m9188c(gc2.WARN, strConcat, e2);
                i2 = 0;
            }
            if (i > 0) {
                f03Var.f4714a = i2;
                f03Var.f4717d = 1;
                if (t93.m9976k(i, f03Var) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else {
            if (i4 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i2 = f03Var.f4714a;
            AbstractC2425a.m6890b(obj);
        }
        return Boolean.valueOf(i2 != 0);
    }

    /* JADX INFO: renamed from: d03$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C1294a {
        public /* synthetic */ C1294a(si0 si0Var) {
            this();
        }

        private C1294a() {
        }
    }
}
