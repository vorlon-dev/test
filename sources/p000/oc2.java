package p000;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class oc2 implements km1 {
    public static final C2601a Companion = new C2601a(null);

    /* JADX INFO: renamed from: a */
    public final nm1 f11717a;

    /* JADX INFO: renamed from: b */
    public final hm1 f11718b;

    /* JADX INFO: renamed from: c */
    public final dc2 f11719c;

    /* JADX INFO: renamed from: d */
    public final bc2 f11720d;

    /* JADX INFO: renamed from: e */
    public final qa0 f11721e;

    /* JADX INFO: renamed from: f */
    public final wu0 f11722f;

    /* JADX INFO: renamed from: g */
    public final bb4 f11723g;

    /* JADX INFO: renamed from: h */
    public final bb4 f11724h;

    /* JADX INFO: renamed from: i */
    public final fr2 f11725i;

    /* JADX INFO: renamed from: j */
    public Map f11726j;

    /* JADX INFO: renamed from: k */
    public final e40 f11727k;

    /* JADX INFO: renamed from: l */
    public final ib2 f11728l;

    /* JADX INFO: renamed from: oc2$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class C2602b extends oa1 implements ba1 {
        public C2602b(Object obj) {
            super(2, obj, oc2.class, "exportBatch", "exportBatch(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // p000.ba1
        public final Object invoke(Object obj, Object obj2) {
            return oc2.m8029c((oc2) this.receiver, (List) obj, (Continuation) obj2);
        }
    }

    /* JADX INFO: renamed from: oc2$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2603c extends o52 implements l91 {
        public C2603c() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            tb2 tb2Var = tb2.f16016a;
            ld2 ld2Var = (ld2) oc2.this.f11717a;
            String str = ld2Var.f9830y;
            String str2 = (String) ld2Var.f9823r.getValue();
            CharSequence charSequenceSubSequence = "";
            if (str2 == null) {
                str2 = "";
            }
            tb2Var.getClass();
            str.getClass();
            char[] cArr = {'/'};
            int length = str.length() - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    char cCharAt = str.charAt(length);
                    int i2 = 0;
                    while (true) {
                        if (i2 >= 1) {
                            i2 = -1;
                            break;
                        }
                        if (cCharAt == cArr[i2]) {
                            break;
                        }
                        i2++;
                    }
                    if (!(i2 >= 0)) {
                        charSequenceSubSequence = str.subSequence(0, length + 1);
                        break;
                    }
                    if (i < 0) {
                        break;
                    }
                    length = i;
                }
            }
            return ba0.m1375n(charSequenceSubSequence.toString(), "/sdk/log?app_id=", str2);
        }
    }

    /* JADX INFO: renamed from: oc2$d */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2604d extends o52 implements l91 {
        public C2604d() {
            super(0);
        }

        @Override // p000.l91
        public final Object invoke() {
            StringBuilder sb = new StringBuilder("onesignal/");
            oc2 oc2Var = oc2.this;
            sb.append(((ld2) oc2Var.f11717a).f9812g);
            sb.append('/');
            sb.append(((ld2) oc2Var.f11717a).f9813h);
            Map mapSingletonMap = Collections.singletonMap("SDK-Version", sb.toString());
            mapSingletonMap.getClass();
            return mapSingletonMap;
        }
    }

    public oc2(nm1 nm1Var, hm1 hm1Var, dc2 dc2Var, bc2 bc2Var, qa0 qa0Var, wu0 wu0Var) {
        nm1Var.getClass();
        hm1Var.getClass();
        dc2Var.getClass();
        bc2Var.getClass();
        qa0Var.getClass();
        wu0Var.getClass();
        this.f11717a = nm1Var;
        this.f11718b = hm1Var;
        this.f11719c = dc2Var;
        this.f11720d = bc2Var;
        this.f11721e = qa0Var;
        this.f11722f = wu0Var;
        this.f11723g = new bb4(new C2603c());
        this.f11724h = new bb4(new C2604d());
        this.f11725i = new fr2();
        this.f11727k = tx3.m10176a();
        this.f11728l = new ib2(qa0Var, 100, 100, 1000L, new C2602b(this));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX INFO: renamed from: b */
    public static final Object m8028b(oc2 oc2Var, byte[] bArr, z80 z80Var) throws Throwable {
        pc2 pc2Var;
        oc2Var.getClass();
        if (z80Var instanceof pc2) {
            pc2Var = (pc2) z80Var;
            int i = pc2Var.f13329c;
            if ((i & Integer.MIN_VALUE) != 0) {
                pc2Var.f13329c = i - Integer.MIN_VALUE;
            } else {
                pc2Var = new pc2(oc2Var, z80Var);
            }
        } else {
            pc2Var = new pc2(oc2Var, z80Var);
        }
        Object objM11678K = pc2Var.f13327a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = pc2Var.f13329c;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(objM11678K);
                hm1 hm1Var = oc2Var.f11718b;
                ec2 ec2Var = new ec2((String) oc2Var.f11723g.getValue(), (Map) oc2Var.f11724h.getValue(), "application/x-protobuf", bArr);
                pc2Var.f13329c = 1;
                a53 a53Var = (a53) hm1Var;
                a53Var.getClass();
                kj0 kj0Var = in0.f7320a;
                objM11678K = ym4.m11678K(cj0.f2297b, new b53(ec2Var, a53Var, null), pc2Var);
                if (objM11678K == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(objM11678K);
            }
            fc2 fc2Var = (fc2) objM11678K;
            return zb2.m11911a(fc2Var.f4944b, fc2Var.f4943a);
        } catch (CancellationException e) {
            throw e;
        } catch (Exception unused) {
            return vu0.RETRYABLE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0076, code lost:
    
        if (r8.m11093a(r9, r4, r0) == r1) goto L22;
     */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m8029c(p000.oc2 r7, java.util.List r8, kotlin.coroutines.Continuation r9) throws java.lang.Throwable {
        /*
            r7.getClass()
            boolean r0 = r9 instanceof p000.qc2
            if (r0 == 0) goto L16
            r0 = r9
            qc2 r0 = (p000.qc2) r0
            int r1 = r0.f14073f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.f14073f = r1
            goto L1b
        L16:
            qc2 r0 = new qc2
            r0.<init>(r7, r9)
        L1b:
            java.lang.Object r9 = r0.f14071d
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.f14073f
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L40
            if (r2 == r4) goto L36
            if (r2 != r3) goto L30
            kotlin.AbstractC2425a.m6890b(r9)
            goto L79
        L30:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r7)
            return r5
        L36:
            d73 r7 = r0.f14070c
            java.util.List r8 = r0.f14069b
            oc2 r2 = r0.f14068a
            kotlin.AbstractC2425a.m6890b(r9)
            goto L58
        L40:
            kotlin.AbstractC2425a.m6890b(r9)
            d73 r9 = p000.d73.f3497a
            r0.f14068a = r7
            r0.f14069b = r8
            r0.f14070c = r9
            r0.f14073f = r4
            java.lang.Object r2 = r7.m8030d(r0)
            if (r2 != r1) goto L54
            goto L78
        L54:
            r6 = r2
            r2 = r7
            r7 = r9
            r9 = r6
        L58:
            java.util.Map r9 = (java.util.Map) r9
            r7.getClass()
            byte[] r7 = p000.d73.m2919a(r9, r8)
            wu0 r8 = r2.f11722f
            e40 r9 = r2.f11727k
            rc2 r4 = new rc2
            r4.<init>(r2, r7, r5)
            r0.f14068a = r5
            r0.f14069b = r5
            r0.f14070c = r5
            r0.f14073f = r3
            java.lang.Object r7 = r8.m11093a(r9, r4, r0)
            if (r7 != r1) goto L79
        L78:
            return r1
        L79:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.oc2.m8029c(oc2, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // p000.im1
    /* JADX INFO: renamed from: a */
    public final Object mo4970a(ic2 ic2Var, Continuation continuation) {
        LinkedHashMap linkedHashMapM6508N = jh2.m6508N(this.f11720d.m1400a(), ic2Var.f7125c);
        kc2 kc2Var = ic2Var.f7123a;
        String str = ic2Var.f7124b;
        Long l = ic2Var.f7127e;
        Object objM4896b = this.f11728l.m4896b(new rr0(kc2Var, str, linkedHashMapM6508N, l != null ? l.longValue() : System.currentTimeMillis() * 1000000, ic2Var.f7126d), (z80) continuation);
        return objM4896b == vz1.getCOROUTINE_SUSPENDED() ? objM4896b : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m8030d(z80 z80Var) throws Throwable {
        sc2 sc2Var;
        fr2 fr2Var;
        dr2 dr2Var;
        Throwable th;
        dr2 dr2Var2;
        Map map;
        oc2 oc2Var;
        dr2 dr2Var3;
        if (z80Var instanceof sc2) {
            sc2Var = (sc2) z80Var;
            int i = sc2Var.f15353e;
            if ((i & Integer.MIN_VALUE) != 0) {
                sc2Var.f15353e = i - Integer.MIN_VALUE;
            } else {
                sc2Var = new sc2(this, z80Var);
            }
        } else {
            sc2Var = new sc2(this, z80Var);
        }
        Object obj = sc2Var.f15351c;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = sc2Var.f15353e;
        try {
            if (i2 == 0) {
                AbstractC2425a.m6890b(obj);
                sc2Var.f15349a = this;
                fr2Var = this.f11725i;
                sc2Var.f15350b = fr2Var;
                sc2Var.f15353e = 1;
                if (fr2Var.m3855d(sc2Var) != coroutine_suspended) {
                }
                dr2Var = fr2Var;
                return coroutine_suspended;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                dr2Var2 = sc2Var.f15350b;
                oc2Var = sc2Var.f15349a;
                try {
                    AbstractC2425a.m6890b(obj);
                    dr2Var2 = dr2Var2;
                    oc2Var.f11726j = (Map) obj;
                    map = (Map) obj;
                    dr2Var3 = dr2Var2;
                    ((fr2) dr2Var3).m3857f(null);
                    return map;
                } catch (Throwable th2) {
                    th = th2;
                    ((fr2) dr2Var2).m3857f(null);
                    throw th;
                }
            }
            dr2 dr2Var4 = sc2Var.f15350b;
            oc2 oc2Var2 = sc2Var.f15349a;
            AbstractC2425a.m6890b(obj);
            dr2Var = dr2Var4;
            this = oc2Var2;
            dr2Var = fr2Var;
            map = this.f11726j;
            dr2Var3 = dr2Var;
            if (map == null) {
                dc2 dc2Var = this.f11719c;
                sc2Var.f15349a = this;
                sc2Var.f15350b = dr2Var;
                sc2Var.f15353e = 2;
                Object objM3038a = dc2Var.m3038a(sc2Var);
                if (objM3038a != coroutine_suspended) {
                    oc2Var = this;
                    dr2Var2 = dr2Var;
                    obj = objM3038a;
                    oc2Var.f11726j = (Map) obj;
                    map = (Map) obj;
                    dr2Var3 = dr2Var2;
                }
                dr2Var = fr2Var;
                return coroutine_suspended;
            }
            ((fr2) dr2Var3).m3857f(null);
            return map;
        } catch (Throwable th3) {
            dr2 dr2Var5 = dr2Var;
            th = th3;
            dr2Var2 = dr2Var5;
            ((fr2) dr2Var2).m3857f(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m8031e(byte[] bArr, z80 z80Var) throws Throwable {
        tc2 tc2Var;
        if (z80Var instanceof tc2) {
            tc2Var = (tc2) z80Var;
            int i = tc2Var.f16034c;
            if ((i & Integer.MIN_VALUE) != 0) {
                tc2Var.f16034c = i - Integer.MIN_VALUE;
            } else {
                tc2Var = new tc2(this, z80Var);
            }
        } else {
            tc2Var = new tc2(this, z80Var);
        }
        Object objM11678K = tc2Var.f16032a;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = tc2Var.f16034c;
        if (i2 == 0) {
            AbstractC2425a.m6890b(objM11678K);
            ec2 ec2Var = new ec2((String) this.f11723g.getValue(), (Map) this.f11724h.getValue(), "application/x-protobuf", bArr);
            tc2Var.f16034c = 1;
            a53 a53Var = (a53) this.f11718b;
            a53Var.getClass();
            kj0 kj0Var = in0.f7320a;
            objM11678K = ym4.m11678K(cj0.f2297b, new b53(ec2Var, a53Var, null), tc2Var);
            if (objM11678K == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(objM11678K);
        }
        return Boolean.valueOf(((fc2) objM11678K).f4943a);
    }

    /* JADX INFO: renamed from: f */
    public final void m8032f() {
        this.f11727k.m1801z(Unit.INSTANCE);
        try {
            ym4.m11670C(new vc2(this, null));
        } catch (Exception unused) {
        }
        u30.m10284j(this.f11721e, null);
    }

    /* JADX INFO: renamed from: oc2$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class C2601a {
        public /* synthetic */ C2601a(si0 si0Var) {
            this();
        }

        private C2601a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public oc2(nm1 nm1Var, hm1 hm1Var, dc2 dc2Var, bc2 bc2Var, qa0 qa0Var, wu0 wu0Var, int i, si0 si0Var) {
        this(nm1Var, hm1Var, dc2Var, bc2Var, (i & 16) != 0 ? u30.m10266a(rl5.m9600t(lh0.m7221a(), in0.f7320a)) : qa0Var, (i & 32) != 0 ? new wu0(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0) : wu0Var);
    }
}
