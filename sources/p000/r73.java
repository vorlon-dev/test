package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class r73 implements eo1, fp1, ap1 {

    /* JADX INFO: renamed from: a */
    public final wl1 f14635a;

    /* JADX INFO: renamed from: b */
    public final go1 f14636b;

    /* JADX INFO: renamed from: c */
    public final fo1 f14637c;

    /* JADX INFO: renamed from: d */
    public final do1 f14638d;

    /* JADX INFO: renamed from: e */
    public final g60 f14639e;

    /* JADX INFO: renamed from: f */
    public final mq1 f14640f;

    /* JADX INFO: renamed from: v */
    public final kp1 f14641v;

    /* JADX INFO: renamed from: w */
    public final xk1 f14642w;

    /* JADX INFO: renamed from: x */
    public Set f14643x;

    public r73(cp1 cp1Var, wl1 wl1Var, go1 go1Var, fo1 fo1Var, do1 do1Var, g60 g60Var, mq1 mq1Var, kp1 kp1Var, xk1 xk1Var, mp1 mp1Var) {
        cp1Var.getClass();
        wl1Var.getClass();
        go1Var.getClass();
        fo1Var.getClass();
        do1Var.getClass();
        g60Var.getClass();
        mq1Var.getClass();
        kp1Var.getClass();
        xk1Var.getClass();
        mp1Var.getClass();
        this.f14635a = wl1Var;
        this.f14636b = go1Var;
        this.f14637c = fo1Var;
        this.f14638d = do1Var;
        this.f14639e = g60Var;
        this.f14640f = mq1Var;
        this.f14641v = kp1Var;
        this.f14642w = xk1Var;
        this.f14643x = new LinkedHashSet();
        Set setM6471b = ((jf3) ((s73) fo1Var).f15236a).m6471b("PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT");
        this.f14643x = setM6471b != null ? new LinkedHashSet(setM6471b) : new LinkedHashSet();
        ((kz3) cp1Var).mo237d(this);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:28:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:30:? A[LOOP:0: B:20:0x005a->B:30:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
    
        if (r6 == r1) goto L24;
     */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m9471a(p000.r73 r5, p000.z80 r6) {
        /*
            r5.getClass()
            boolean r0 = r6 instanceof p000.o73
            if (r0 == 0) goto L16
            r0 = r6
            o73 r0 = (p000.o73) r0
            int r1 = r0.f11650e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f11650e = r1
            goto L1b
        L16:
            o73 r0 = new o73
            r0.<init>(r5, r6)
        L1b:
            java.lang.Object r6 = r0.f11648c
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f11650e
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L3a
            if (r2 != r3) goto L33
            java.util.Iterator r5 = r0.f11647b
            r73 r2 = r0.f11646a
            kotlin.AbstractC2425a.m6890b(r6)
            goto L5a
        L33:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r5)
            r5 = 0
            return r5
        L3a:
            r73 r5 = r0.f11646a
            kotlin.AbstractC2425a.m6890b(r6)
            goto L52
        L40:
            kotlin.AbstractC2425a.m6890b(r6)
            go1 r6 = r5.f14636b
            r0.f11646a = r5
            r0.f11650e = r4
            e83 r6 = (p000.e83) r6
            java.lang.Object r6 = r6.m3334d(r0)
            if (r6 != r1) goto L52
            goto L72
        L52:
            java.util.List r6 = (java.util.List) r6
            java.util.Iterator r6 = r6.iterator()
            r2 = r5
            r5 = r6
        L5a:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L73
            java.lang.Object r6 = r5.next()
            g73 r6 = (p000.g73) r6
            r0.f11646a = r2
            r0.f11647b = r5
            r0.f11650e = r3
            java.lang.Object r6 = r2.m9475g(r6, r0)
            if (r6 != r1) goto L5a
        L72:
            return r1
        L73:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.r73.m9471a(r73, z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m9472b(String str, ArrayList arrayList, z80 z80Var) {
        k73 k73Var;
        if (z80Var instanceof k73) {
            k73Var = (k73) z80Var;
            int i = k73Var.f8993c;
            if ((i & Integer.MIN_VALUE) != 0) {
                k73Var.f8993c = i - Integer.MIN_VALUE;
            } else {
                k73Var = new k73(this, z80Var);
            }
        } else {
            k73Var = new k73(this, z80Var);
        }
        Object objM3335e = k73Var.f8991a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = k73Var.f8993c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM3335e);
            k73Var.f8993c = 1;
            objM3335e = ((e83) this.f14636b).m3335e(str, arrayList, k73Var);
            if (objM3335e == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objM3335e);
        }
        List list = (List) objM3335e;
        if (list.isEmpty()) {
            return null;
        }
        return list;
    }

    /* JADX INFO: renamed from: c */
    public final Object m9473c(g73 g73Var, z80 z80Var) throws JSONException, C2924vm {
        Boolean bool;
        String appId = ((e60) this.f14639e.m10556a()).getAppId();
        String strM6356a = ((j84) ((a94) this.f14641v).f169e.m10336a()).m6356a();
        g94.C1472a c1472a = g94.Companion;
        vk1 vk1VarM6544a = ((jm0) this.f14642w).m6544a();
        c1472a.getClass();
        String strM4080a = g94.C1472a.m4081a(vk1VarM6544a).m4080a();
        if (strM6356a.length() == 0 || strM4080a.length() == 0) {
            throw new C2924vm(0, null, null, 6, null);
        }
        f73.Companion.getClass();
        f73 f73VarM3567a = f73.C1429a.m3567a(g73Var);
        int i = j73.f8245a[f73VarM3567a.f4866a.ordinal()];
        if (i != 1) {
            bool = i != 2 ? null : Boolean.FALSE;
        } else {
            bool = Boolean.TRUE;
        }
        Object objM4835a = ((i73) this.f14638d).m4835a(appId, ((lq1) this.f14640f.m10556a()).getOnesignalId(), strM6356a, strM4080a, bool, f73VarM3567a, z80Var);
        return objM4835a == vz1.getCOROUTINE_SUSPENDED() ? objM4835a : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x012c A[Catch: vm -> 0x014d, TryCatch #1 {vm -> 0x014d, blocks: (B:62:0x0113, B:64:0x011a, B:66:0x011e, B:69:0x0123, B:71:0x013d, B:70:0x012c), top: B:94:0x0113 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x0183  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b2  */
    /* JADX WARN: Code duplicated, block: B:88:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:90:0x01d2 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:91:0x01d3 A[RETURN] */
    /* JADX INFO: renamed from: d */
    public final Object m9474d(String str, float f, long j, List list, z80 z80Var) throws Throwable {
        m73 m73Var;
        long jCurrentTimeMillis;
        g73 g73Var;
        String str2;
        r73 r73Var;
        g73 g73Var2;
        ss2.EnumC2806a enumC2806aM9906a;
        String str3;
        go1 go1Var;
        Object objM11678K;
        f83 f83Var;
        r73 r73Var2 = this;
        if (z80Var instanceof m73) {
            m73Var = (m73) z80Var;
            int i = m73Var.f10396v;
            if ((i & Integer.MIN_VALUE) != 0) {
                m73Var.f10396v = i - Integer.MIN_VALUE;
            } else {
                m73Var = new m73(r73Var2, z80Var);
            }
        } else {
            m73Var = new m73(r73Var2, z80Var);
        }
        Object obj = m73Var.f10394e;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = m73Var.f10396v;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator it = list.iterator();
            boolean z = false;
            g83 g83Var = null;
            g83 g83Var2 = null;
            while (it.hasNext()) {
                jw1 jw1Var = (jw1) it.next();
                qw1 qw1Var = jw1Var.f8750a;
                kw1 kw1Var = jw1Var.f8751b;
                int i3 = j73.f8245a[qw1Var.ordinal()];
                if (i3 == 1) {
                    if (g83Var == null) {
                        g83Var = new g83(null, null, 3, null);
                    }
                    int i4 = j73.f8246b[kw1Var.ordinal()];
                    if (i4 == 1) {
                        g83Var.f5693b = jw1Var.f8752c;
                    } else if (i4 == 2) {
                        g83Var.f5692a = jw1Var.f8752c;
                    }
                } else if (i3 == 2) {
                    if (g83Var2 == null) {
                        g83Var2 = new g83(null, null, 3, null);
                    }
                    int i5 = j73.f8246b[kw1Var.ordinal()];
                    if (i5 == 1) {
                        g83Var2.f5693b = jw1Var.f8752c;
                    } else if (i5 == 2) {
                        g83Var2.f5692a = jw1Var.f8752c;
                    }
                } else if (i3 == 3) {
                    z = true;
                } else if (i3 == 4) {
                    qd2 qd2Var = qd2.f14085a;
                    qd2.m9188c(gc2.VERBOSE, "OutcomeEventsController.sendAndCreateOutcomeEvent: Outcomes disabled for channel: " + kw1Var, null);
                }
            }
            if (g83Var == null && g83Var2 == null && !z) {
                qd2 qd2Var2 = qd2.f14085a;
                qd2.m9188c(gc2.VERBOSE, "OutcomeEventsController.sendAndCreateOutcomeEvent: Outcomes disabled for all channels", null);
                return null;
            }
            g73Var = new g73(str, new f83(g83Var, g83Var2), f, j, 0L);
            try {
                m73Var.f10390a = r73Var2;
                str2 = str;
                try {
                    m73Var.f10391b = str2;
                    m73Var.f10392c = g73Var;
                    m73Var.f10393d = jCurrentTimeMillis;
                    m73Var.f10396v = 1;
                    if (r73Var2.m9473c(g73Var, m73Var) != coroutine_suspended) {
                        r73Var = r73Var2;
                        g73Var2 = g73Var;
                        r73Var.getClass();
                        f83Var = g73Var2.f5674b;
                        if (f83Var != null) {
                            ((jf3) ((s73) r73Var.f14637c).f15236a).m6472c("OneSignal", "PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT", r73Var.f14643x);
                        } else {
                            ((jf3) ((s73) r73Var.f14637c).f15236a).m6472c("OneSignal", "PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT", r73Var.f14643x);
                        }
                        f73.Companion.getClass();
                        return f73.C1429a.m3567a(g73Var2);
                    }
                } catch (C2924vm e) {
                    e = e;
                    ss2.f15676a.getClass();
                    int i6 = e.f17760a;
                    enumC2806aM9906a = ss2.m9906a(i6);
                    str3 = "OutcomeEventsController.sendAndCreateOutcomeEvent: Sending outcome with name: " + str2 + " failed with status code: " + i6 + " and response: " + e.f17761b;
                    if (enumC2806aM9906a != ss2.EnumC2806a.RETRYABLE) {
                        qd2.m9189d(str3.concat(" Outcome event will be omitted!"));
                        go1Var = r73Var2.f14636b;
                        m73Var.f10390a = null;
                        m73Var.f10391b = null;
                        m73Var.f10392c = null;
                        m73Var.f10396v = 3;
                        if (((e83) go1Var).m3333c(g73Var, m73Var) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        return null;
                    }
                    String strConcat = str3.concat(" Outcome event was cached and will be reattempted on app cold start");
                    qd2 qd2Var3 = qd2.f14085a;
                    qd2.m9188c(gc2.INFO, strConcat, null);
                    g73Var.f5677e = jCurrentTimeMillis;
                    go1 go1Var2 = r73Var2.f14636b;
                    m73Var.f10390a = null;
                    m73Var.f10391b = null;
                    m73Var.f10392c = null;
                    m73Var.f10396v = 2;
                    kj0 kj0Var = in0.f7320a;
                    objM11678K = ym4.m11678K(cj0.f2297b, new c83(g73Var, (e83) go1Var2, null), m73Var);
                    if (objM11678K != vz1.getCOROUTINE_SUSPENDED()) {
                        objM11678K = Unit.INSTANCE;
                    }
                    if (objM11678K == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return null;
                }
            } catch (C2924vm e2) {
                e = e2;
                str2 = str;
            }
            return coroutine_suspended;
        }
        if (i2 != 1) {
            if (i2 == 2 || i2 == 3) {
                AbstractC2425a.m6890b(obj);
                return null;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jCurrentTimeMillis = m73Var.f10393d;
        g73Var2 = m73Var.f10392c;
        String str4 = m73Var.f10391b;
        r73Var = m73Var.f10390a;
        try {
            AbstractC2425a.m6890b(obj);
            str2 = str4;
            try {
                r73Var.getClass();
                f83Var = g73Var2.f5674b;
                if (f83Var != null || (f83Var.f4882a == null && f83Var.f4883b == null)) {
                    ((jf3) ((s73) r73Var.f14637c).f15236a).m6472c("OneSignal", "PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT", r73Var.f14643x);
                } else {
                    xd4.m11264f(true, new l73(r73Var, g73Var2, null));
                }
                f73.Companion.getClass();
                return f73.C1429a.m3567a(g73Var2);
            } catch (C2924vm e3) {
                e = e3;
                r73 r73Var3 = r73Var;
                g73Var = g73Var2;
                r73Var2 = r73Var3;
                ss2.f15676a.getClass();
                int i7 = e.f17760a;
                enumC2806aM9906a = ss2.m9906a(i7);
                str3 = "OutcomeEventsController.sendAndCreateOutcomeEvent: Sending outcome with name: " + str2 + " failed with status code: " + i7 + " and response: " + e.f17761b;
                if (enumC2806aM9906a != ss2.EnumC2806a.RETRYABLE) {
                    qd2.m9189d(str3.concat(" Outcome event will be omitted!"));
                    go1Var = r73Var2.f14636b;
                    m73Var.f10390a = null;
                    m73Var.f10391b = null;
                    m73Var.f10392c = null;
                    m73Var.f10396v = 3;
                    if (((e83) go1Var).m3333c(g73Var, m73Var) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    return null;
                }
                String strConcat2 = str3.concat(" Outcome event was cached and will be reattempted on app cold start");
                qd2 qd2Var4 = qd2.f14085a;
                qd2.m9188c(gc2.INFO, strConcat2, null);
                g73Var.f5677e = jCurrentTimeMillis;
                go1 go1Var3 = r73Var2.f14636b;
                m73Var.f10390a = null;
                m73Var.f10391b = null;
                m73Var.f10392c = null;
                m73Var.f10396v = 2;
                kj0 kj0Var2 = in0.f7320a;
                objM11678K = ym4.m11678K(cj0.f2297b, new c83(g73Var, (e83) go1Var3, null), m73Var);
                if (objM11678K != vz1.getCOROUTINE_SUSPENDED()) {
                    objM11678K = Unit.INSTANCE;
                }
                if (objM11678K == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return null;
            }
        } catch (C2924vm e4) {
            e = e4;
            g73Var = g73Var2;
            r73Var2 = r73Var;
            str2 = str4;
            ss2.f15676a.getClass();
            int i8 = e.f17760a;
            enumC2806aM9906a = ss2.m9906a(i8);
            str3 = "OutcomeEventsController.sendAndCreateOutcomeEvent: Sending outcome with name: " + str2 + " failed with status code: " + i8 + " and response: " + e.f17761b;
            if (enumC2806aM9906a != ss2.EnumC2806a.RETRYABLE) {
                qd2.m9189d(str3.concat(" Outcome event will be omitted!"));
                go1Var = r73Var2.f14636b;
                m73Var.f10390a = null;
                m73Var.f10391b = null;
                m73Var.f10392c = null;
                m73Var.f10396v = 3;
                if (((e83) go1Var).m3333c(g73Var, m73Var) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return null;
            }
            String strConcat3 = str3.concat(" Outcome event was cached and will be reattempted on app cold start");
            qd2 qd2Var5 = qd2.f14085a;
            qd2.m9188c(gc2.INFO, strConcat3, null);
            g73Var.f5677e = jCurrentTimeMillis;
            go1 go1Var4 = r73Var2.f14636b;
            m73Var.f10390a = null;
            m73Var.f10391b = null;
            m73Var.f10392c = null;
            m73Var.f10396v = 2;
            kj0 kj0Var3 = in0.f7320a;
            objM11678K = ym4.m11678K(cj0.f2297b, new c83(g73Var, (e83) go1Var4, null), m73Var);
            if (objM11678K != vz1.getCOROUTINE_SUSPENDED()) {
                objM11678K = Unit.INSTANCE;
            }
            if (objM11678K == coroutine_suspended) {
                return coroutine_suspended;
            }
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0068, code lost:
    
        if (((p000.e83) r10).m3333c(r9, r0) == r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00c1, code lost:
    
        if (((p000.e83) r8).m3333c(r9, r0) == r1) goto L36;
     */
    /* JADX INFO: renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m9475g(p000.g73 r9, p000.z80 r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof p000.n73
            if (r0 == 0) goto L13
            r0 = r10
            n73 r0 = (p000.n73) r0
            int r1 = r0.f11012e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f11012e = r1
            goto L18
        L13:
            n73 r0 = new n73
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f11010c
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f11012e
            r3 = 3
            r4 = 1
            r5 = 2
            r6 = 0
            if (r2 == 0) goto L4a
            if (r2 == r4) goto L42
            if (r2 == r5) goto L37
            if (r2 != r3) goto L31
            kotlin.AbstractC2425a.m6890b(r10)
            goto Lc4
        L31:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r8)
            return r6
        L37:
            g73 r9 = r0.f11009b
            r73 r8 = r0.f11008a
            kotlin.AbstractC2425a.m6890b(r10)     // Catch: p000.C2924vm -> L40
            goto Lc4
        L40:
            r10 = move-exception
            goto L6b
        L42:
            g73 r9 = r0.f11009b
            r73 r8 = r0.f11008a
            kotlin.AbstractC2425a.m6890b(r10)     // Catch: p000.C2924vm -> L40
            goto L5a
        L4a:
            kotlin.AbstractC2425a.m6890b(r10)
            r0.f11008a = r8     // Catch: p000.C2924vm -> L40
            r0.f11009b = r9     // Catch: p000.C2924vm -> L40
            r0.f11012e = r4     // Catch: p000.C2924vm -> L40
            java.lang.Object r10 = r8.m9473c(r9, r0)     // Catch: p000.C2924vm -> L40
            if (r10 != r1) goto L5a
            goto Lc3
        L5a:
            go1 r10 = r8.f14636b     // Catch: p000.C2924vm -> L40
            r0.f11008a = r8     // Catch: p000.C2924vm -> L40
            r0.f11009b = r9     // Catch: p000.C2924vm -> L40
            r0.f11012e = r5     // Catch: p000.C2924vm -> L40
            e83 r10 = (p000.e83) r10     // Catch: p000.C2924vm -> L40
            java.lang.Object r8 = r10.m3333c(r9, r0)     // Catch: p000.C2924vm -> L40
            if (r8 != r1) goto Lc4
            goto Lc3
        L6b:
            ss2 r2 = p000.ss2.f15676a
            r2.getClass()
            int r2 = r10.f17760a
            ss2$a r4 = p000.ss2.m9906a(r2)
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "OutcomeEventsController.sendSavedOutcomeEvent: Sending outcome with name: "
            r5.<init>(r7)
            java.lang.String r7 = r9.f5673a
            r5.append(r7)
            java.lang.String r7 = " failed with status code: "
            r5.append(r7)
            r5.append(r2)
            java.lang.String r2 = " and response: "
            r5.append(r2)
            java.lang.String r10 = r10.f17761b
            r5.append(r10)
            java.lang.String r10 = r5.toString()
            ss2$a r2 = p000.ss2.EnumC2806a.RETRYABLE
            if (r4 != r2) goto Laa
            java.lang.String r8 = " Outcome event was cached and will be reattempted on app cold start"
            java.lang.String r8 = r10.concat(r8)
            qd2 r9 = p000.qd2.f14085a
            gc2 r9 = p000.gc2.INFO
            p000.qd2.m9188c(r9, r8, r6)
            goto Lc4
        Laa:
            java.lang.String r2 = " Outcome event will be omitted!"
            java.lang.String r10 = r10.concat(r2)
            p000.qd2.m9189d(r10)
            go1 r8 = r8.f14636b
            r0.f11008a = r6
            r0.f11009b = r6
            r0.f11012e = r3
            e83 r8 = (p000.e83) r8
            java.lang.Object r8 = r8.m3333c(r9, r0)
            if (r8 != r1) goto Lc4
        Lc3:
            return r1
        Lc4:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.r73.m9475g(g73, z80):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: h */
    public final Object m9476h(String str, ArrayList arrayList, z80 z80Var) throws Throwable {
        p73 p73Var;
        qw1 qw1Var;
        Object objM9472b;
        r73 r73Var;
        ArrayList arrayList2;
        if (z80Var instanceof p73) {
            p73Var = (p73) z80Var;
            int i = p73Var.f13205f;
            if ((i & Integer.MIN_VALUE) != 0) {
                p73Var.f13205f = i - Integer.MIN_VALUE;
            } else {
                p73Var = new p73(this, z80Var);
            }
        } else {
            p73Var = new p73(this, z80Var);
        }
        p73 p73Var2 = p73Var;
        Object obj = p73Var2.f13203d;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = p73Var2.f13205f;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            ArrayList arrayListM4388d1 = h10.m4388d1(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jw1 jw1Var = (jw1) it.next();
                qw1 qw1Var2 = jw1Var.f8750a;
                qw1Var2.getClass();
                if (qw1Var2 == qw1.DISABLED) {
                    String str2 = "OutcomeEventsController.removeDisabledInfluences: Outcomes disabled for channel: " + jw1Var.f8751b;
                    qd2 qd2Var = qd2.f14085a;
                    qd2.m9188c(gc2.DEBUG, str2, null);
                    arrayListM4388d1.remove(jw1Var);
                }
            }
            if (arrayListM4388d1.isEmpty()) {
                qd2 qd2Var2 = qd2.f14085a;
                qd2.m9188c(gc2.DEBUG, "OutcomeEventsController.sendUniqueOutcomeEvent: Unique Outcome disabled for current session", null);
                return null;
            }
            Iterator it2 = arrayListM4388d1.iterator();
            do {
                if (it2.hasNext()) {
                    qw1Var = ((jw1) it2.next()).f8750a;
                    qw1Var.getClass();
                    if (qw1Var == qw1.DIRECT) {
                    }
                    p73Var2.f13200a = this;
                    p73Var2.f13201b = str;
                    p73Var2.f13202c = arrayListM4388d1;
                    p73Var2.f13205f = 1;
                    objM9472b = m9472b(str, arrayListM4388d1, p73Var2);
                    if (objM9472b != coroutine_suspended) {
                        r73Var = this;
                        arrayList2 = arrayListM4388d1;
                    }
                } else {
                    if (this.f14643x.contains(str)) {
                        String strM8760D0 = p74.m8760D0("\n                    Measure endpoint will not send because unique outcome already sent for:\n                    Session: " + qw1.UNATTRIBUTED + "\n                    Outcome name: " + str + "\n                    ");
                        qd2 qd2Var3 = qd2.f14085a;
                        qd2.m9188c(gc2.DEBUG, strM8760D0, null);
                        return null;
                    }
                    this.f14643x.add(str);
                    p73Var2.f13205f = 3;
                    Object objM9474d = m9474d(str, 0.0f, 0L, arrayListM4388d1, p73Var2);
                    if (objM9474d != coroutine_suspended) {
                        return objM9474d;
                    }
                }
            } while (qw1Var != qw1.INDIRECT);
            p73Var2.f13200a = this;
            p73Var2.f13201b = str;
            p73Var2.f13202c = arrayListM4388d1;
            p73Var2.f13205f = 1;
            objM9472b = m9472b(str, arrayListM4388d1, p73Var2);
            if (objM9472b != coroutine_suspended) {
                r73Var = this;
                arrayList2 = arrayListM4388d1;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            if (i2 == 3) {
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        arrayList2 = p73Var2.f13202c;
        str = p73Var2.f13201b;
        r73 r73Var2 = p73Var2.f13200a;
        AbstractC2425a.m6890b(obj);
        r73Var = r73Var2;
        objM9472b = obj;
        List list = (List) objM9472b;
        if (list != null) {
            p73Var2.f13200a = null;
            p73Var2.f13201b = null;
            p73Var2.f13202c = null;
            p73Var2.f13205f = 2;
            Object objM9474d2 = r73Var.m9474d(str, 0.0f, 0L, list, p73Var2);
            return objM9474d2 == coroutine_suspended ? coroutine_suspended : objM9474d2;
        }
        String strM8760D1 = p74.m8760D0("\n                    Measure endpoint will not send because unique outcome already sent for:\n                    SessionInfluences: " + arrayList2 + "\n                    Outcome name: " + str + "\n                    ");
        qd2 qd2Var4 = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, strM8760D1, null);
        return null;
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: m */
    public final void mo243m() {
        qd2 qd2Var = qd2.f14085a;
        qd2.m9188c(gc2.DEBUG, "OutcomeEventsController.sessionStarted: Cleaning outcomes for new session", null);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        this.f14643x = linkedHashSet;
        ((jf3) ((s73) this.f14637c).f15236a).m6472c("OneSignal", "PREFS_OS_UNATTRIBUTED_UNIQUE_OUTCOME_EVENTS_SENT", linkedHashSet);
    }

    @Override // p000.fp1
    public final void start() {
        xd4.m11264f(true, new q73(this, null));
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: f */
    public final void mo239f() {
    }

    @Override // p000.ap1
    /* JADX INFO: renamed from: e */
    public final void mo238e(long j) {
    }
}
