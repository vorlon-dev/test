package p000;

import io.ktor.http.auth.HttpAuthHeader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Locale;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class g23 {

    /* JADX INFO: renamed from: L */
    public static final dl2 f5524L = xy1.m11428a(":status", new jg1(18));

    /* JADX INFO: renamed from: A */
    public boolean f5525A;

    /* JADX INFO: renamed from: B */
    public int f5526B;

    /* JADX INFO: renamed from: C */
    public int f5527C;

    /* JADX INFO: renamed from: D */
    public final tt0 f5528D;

    /* JADX INFO: renamed from: E */
    public final u96 f5529E;

    /* JADX INFO: renamed from: F */
    public final k23 f5530F;

    /* JADX INFO: renamed from: G */
    public boolean f5531G;

    /* JADX INFO: renamed from: H */
    public final jc4 f5532H;

    /* JADX INFO: renamed from: I */
    public e73 f5533I;

    /* JADX INFO: renamed from: J */
    public int f5534J;

    /* JADX INFO: renamed from: K */
    public final /* synthetic */ h23 f5535K;

    /* JADX INFO: renamed from: a */
    public lk2 f5536a;

    /* JADX INFO: renamed from: b */
    public final Object f5537b;

    /* JADX INFO: renamed from: c */
    public final wx4 f5538c;

    /* JADX INFO: renamed from: d */
    public final lk2 f5539d;

    /* JADX INFO: renamed from: e */
    public int f5540e;

    /* JADX INFO: renamed from: f */
    public boolean f5541f;

    /* JADX INFO: renamed from: g */
    public boolean f5542g;

    /* JADX INFO: renamed from: h */
    public final h64 f5543h;

    /* JADX INFO: renamed from: i */
    public boolean f5544i;

    /* JADX INFO: renamed from: j */
    public l00 f5545j;

    /* JADX INFO: renamed from: k */
    public ph0 f5546k;

    /* JADX INFO: renamed from: l */
    public boolean f5547l;

    /* JADX INFO: renamed from: m */
    public RunnableC2679q f5548m;

    /* JADX INFO: renamed from: n */
    public volatile boolean f5549n;

    /* JADX INFO: renamed from: o */
    public boolean f5550o;

    /* JADX INFO: renamed from: p */
    public boolean f5551p;

    /* JADX INFO: renamed from: q */
    public j64 f5552q;

    /* JADX INFO: renamed from: r */
    public fl2 f5553r;

    /* JADX INFO: renamed from: s */
    public Charset f5554s;

    /* JADX INFO: renamed from: t */
    public boolean f5555t;

    /* JADX INFO: renamed from: u */
    public final int f5556u;

    /* JADX INFO: renamed from: v */
    public final Object f5557v;

    /* JADX INFO: renamed from: w */
    public ArrayList f5558w;

    /* JADX INFO: renamed from: x */
    public final C2714qs f5559x;

    /* JADX INFO: renamed from: y */
    public boolean f5560y;

    /* JADX INFO: renamed from: z */
    public boolean f5561z;

    public g23(h23 h23Var, int i, h64 h64Var, Object obj, tt0 tt0Var, u96 u96Var, k23 k23Var, int i2) {
        this.f5535K = h23Var;
        wx4 wx4Var = h23Var.f14482a;
        this.f5537b = new Object();
        jd1.m6448t(wx4Var, "transportTracer");
        this.f5538c = wx4Var;
        lk2 lk2Var = new lk2(this, i, h64Var, wx4Var);
        this.f5539d = lk2Var;
        this.f5536a = lk2Var;
        this.f5546k = ph0.f13438d;
        this.f5547l = false;
        this.f5543h = h64Var;
        this.f5554s = AbstractC2582ny.f11452b;
        this.f5559x = new C2714qs();
        this.f5560y = false;
        this.f5561z = false;
        this.f5525A = false;
        this.f5531G = true;
        this.f5534J = -1;
        jd1.m6448t(obj, "lock");
        this.f5557v = obj;
        this.f5528D = tt0Var;
        this.f5529E = u96Var;
        this.f5530F = k23Var;
        this.f5526B = i2;
        this.f5527C = i2;
        this.f5556u = i2;
        ha3.f6472a.getClass();
        this.f5532H = ds1.f3883a;
    }

    /* JADX INFO: renamed from: a */
    public static void m3993a(g23 g23Var, fl2 fl2Var, String str) {
        h23 h23Var = g23Var.f5535K;
        String str2 = h23Var.f6305k;
        String str3 = h23Var.f6303i;
        boolean z = h23Var.f6309o;
        k23 k23Var = g23Var.f5530F;
        boolean z2 = k23Var.f8876B == null;
        dg1 dg1Var = fg1.f4993a;
        jd1.m6448t(fl2Var, "headers");
        jd1.m6448t(str2, "authority");
        fl2Var.m3663a(kf1.f9166i);
        fl2Var.m3663a(kf1.f9167j);
        al2 al2Var = kf1.f9168k;
        fl2Var.m3663a(al2Var);
        ArrayList arrayList = new ArrayList(fl2Var.f5123b + 7);
        if (z2) {
            arrayList.add(fg1.f4994b);
        } else {
            arrayList.add(fg1.f4993a);
        }
        if (z) {
            arrayList.add(fg1.f4996d);
        } else {
            arrayList.add(fg1.f4995c);
        }
        arrayList.add(new dg1(dg1.f3657h, str2));
        arrayList.add(new dg1(dg1.f3655f, str));
        arrayList.add(new dg1(al2Var.f2351a, str3));
        arrayList.add(fg1.f4997e);
        arrayList.add(fg1.f4998f);
        Logger logger = al4.f420a;
        Charset charset = xy1.f19277a;
        int i = fl2Var.f5123b * 2;
        byte[][] bArr = new byte[i][];
        Object[] objArr = fl2Var.f5122a;
        if (objArr instanceof byte[][]) {
            System.arraycopy(objArr, 0, bArr, 0, i);
        } else {
            for (int i2 = 0; i2 < fl2Var.f5123b; i2++) {
                int i3 = i2 * 2;
                bArr[i3] = fl2Var.m3667e(i2);
                int i4 = i3 + 1;
                Object obj = fl2Var.f5122a[i4];
                if (!(obj instanceof byte[])) {
                    ba0.m1387z(obj);
                    throw null;
                }
                bArr[i4] = (byte[]) obj;
            }
        }
        int i5 = 0;
        for (int i6 = 0; i6 < i; i6 += 2) {
            byte[] bArr2 = bArr[i6];
            byte[] bArr3 = bArr[i6 + 1];
            if (al4.m400a(bArr2, al4.f421b)) {
                bArr[i5] = bArr2;
                bArr[i5 + 1] = xy1.f19278b.m10072c(bArr3).getBytes(AbstractC2582ny.f11451a);
            } else {
                int length = bArr3.length;
                int i7 = 0;
                while (true) {
                    if (i7 >= length) {
                        bArr[i5] = bArr2;
                        bArr[i5 + 1] = bArr3;
                    } else {
                        byte b = bArr3[i7];
                        if (b < 32 || b > 126) {
                            String str4 = new String(bArr2, AbstractC2582ny.f11451a);
                            Logger logger2 = al4.f420a;
                            StringBuilder sbM7642r = n32.m7642r("Metadata key=", str4, ", value=");
                            sbM7642r.append(Arrays.toString(bArr3));
                            sbM7642r.append(" contains invalid ASCII characters");
                            logger2.warning(sbM7642r.toString());
                        } else {
                            i7++;
                        }
                    }
                }
            }
            i5 += 2;
        }
        if (i5 != i) {
            bArr = (byte[][]) Arrays.copyOfRange(bArr, 0, i5);
        }
        for (int i8 = 0; i8 < bArr.length; i8 += 2) {
            byte[] bArr4 = bArr[i8];
            C1545hu.Companion.getClass();
            C1545hu c1545huM3193d = C1331du.m3193d(bArr4);
            byte[] bArr5 = c1545huM3193d.f6800a;
            if (bArr5.length != 0 && bArr5[0] != 58) {
                arrayList.add(new dg1(c1545huM3193d, C1331du.m3193d(bArr[i8 + 1])));
            }
        }
        g23Var.f5558w = arrayList;
        j64 j64Var = k23Var.f8911v;
        if (j64Var != null) {
            h23Var.f6306l.m4005l(j64Var, k00.f8820d, true, new fl2());
            return;
        }
        if (k23Var.f8903n.size() < k23Var.f8877C) {
            k23Var.m6673t(h23Var);
            return;
        }
        k23Var.f8878D.add(h23Var);
        if (!k23Var.f8915z) {
            k23Var.f8915z = true;
            b52 b52Var = k23Var.f8880F;
            if (b52Var != null) {
                b52Var.m1331b();
            }
        }
        if (h23Var.f14484c) {
            k23Var.f8887M.m11322j(h23Var, true);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3994b(g23 g23Var, C2714qs c2714qs, boolean z, boolean z2) {
        if (g23Var.f5525A) {
            return;
        }
        if (!g23Var.f5531G) {
            jd1.m6401A(g23Var.f5534J != -1, "streamId should be set");
            g23Var.f5529E.m10343a(z, g23Var.f5533I, c2714qs, z2);
        } else {
            g23Var.f5559x.mo3071v((int) c2714qs.f14365b, c2714qs);
            g23Var.f5560y |= z;
            g23Var.f5561z |= z2;
        }
    }

    /* JADX INFO: renamed from: g */
    public static Charset m3995g(fl2 fl2Var) {
        String str = (String) fl2Var.m3665c(kf1.f9166i);
        if (str != null) {
            String[] strArrSplit = str.split("charset=", 2);
            try {
                return Charset.forName(strArrSplit[strArrSplit.length - 1].trim());
            } catch (Exception unused) {
            }
        }
        return AbstractC2582ny.f11452b;
    }

    /* JADX INFO: renamed from: n */
    public static j64 m3996n(fl2 fl2Var) {
        char cCharAt;
        Integer num = (Integer) fl2Var.m3665c(f5524L);
        if (num == null) {
            return j64.f8226n.m6334h("Missing HTTP status code");
        }
        String str = (String) fl2Var.m3665c(kf1.f9166i);
        if (str != null && 16 <= str.length()) {
            String lowerCase = str.toLowerCase(Locale.US);
            if (lowerCase.startsWith("application/grpc") && (lowerCase.length() == 16 || (cCharAt = lowerCase.charAt(16)) == '+' || cCharAt == ';')) {
                return null;
            }
        }
        return kf1.m6759g(num.intValue()).m6331b("invalid content-type: " + str);
    }

    /* JADX INFO: renamed from: c */
    public final void m3997c(int i) {
        int i2 = this.f5527C - i;
        this.f5527C = i2;
        float f = i2;
        int i3 = this.f5556u;
        if (f <= i3 * 0.5f) {
            int i4 = i3 - i2;
            this.f5526B += i4;
            this.f5527C = i2 + i4;
            this.f5528D.m10129z(this.f5534J, i4);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m3998d(j64 j64Var, boolean z, fl2 fl2Var) {
        if (this.f5525A) {
            return;
        }
        this.f5525A = true;
        boolean z2 = this.f5531G;
        k23 k23Var = this.f5530F;
        if (!z2) {
            k23Var.m6663i(this.f5534J, j64Var, k00.f8817a, z, ms0.CANCEL, fl2Var);
            return;
        }
        LinkedList linkedList = k23Var.f8878D;
        h23 h23Var = this.f5535K;
        linkedList.remove(h23Var);
        k23Var.m6668n(h23Var);
        this.f5558w = null;
        this.f5559x.m9343i();
        this.f5531G = false;
        if (fl2Var == null) {
            fl2Var = new fl2();
        }
        m4006m(j64Var, true, fl2Var);
    }

    /* JADX INFO: renamed from: e */
    public final void m3999e(j64 j64Var, k00 k00Var, fl2 fl2Var) {
        if (this.f5544i) {
            return;
        }
        this.f5544i = true;
        h64 h64Var = this.f5543h;
        if (h64Var.f6393b.compareAndSet(false, true)) {
            for (nz1 nz1Var : h64Var.f6392a) {
                nz1Var.mo7419G(j64Var);
            }
        }
        if (this.f5538c != null) {
            j64Var.m6332f();
        }
        this.f5545j.mo1553h(j64Var, k00Var, fl2Var);
    }

    /* JADX INFO: renamed from: f */
    public final void m4000f(Throwable th) {
        m3998d(j64.m6329e(th), true, new fl2());
    }

    /* JADX INFO: renamed from: h */
    public final void m4001h(fl2 fl2Var) {
        jd1.m6401A(!this.f5550o, "Received headers on closed stream");
        for (nz1 nz1Var : this.f5543h.f6392a) {
            nz1Var.mo7422s();
        }
        String str = (String) fl2Var.m3665c(kf1.f9161d);
        if (str != null) {
            oh0 oh0Var = (oh0) this.f5546k.f13439a.get(str);
            v00 v00Var = oh0Var != null ? oh0Var.f11829a : null;
            if (v00Var == null) {
                m4000f(j64.f8226n.m6334h("Can't find decompressor for ".concat(str)).m6330a());
                return;
            } else if (v00Var != v00.f17387b) {
                lk2 lk2Var = this.f5536a;
                lk2Var.getClass();
                jd1.m6401A(true, "Already set full stream decompressor");
                lk2Var.f10016e = v00Var;
            }
        }
        this.f5545j.mo1547a(fl2Var);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m4002i() {
        boolean z;
        synchronized (this.f5537b) {
            try {
                z = this.f5541f && this.f5540e < 32768 && !this.f5542g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: j */
    public final void m4003j(int i, C2714qs c2714qs, boolean z) throws Throwable {
        Throwable th;
        long j = c2714qs.f14365b;
        int i2 = this.f5526B - (((int) j) + i);
        this.f5526B = i2;
        this.f5527C -= i;
        if (i2 < 0) {
            this.f5528D.m10128p(this.f5534J, ms0.FLOW_CONTROL_ERROR);
            this.f5530F.m6663i(this.f5534J, j64.f8226n.m6334h("Received data size exceeded our receiving window size"), k00.f8817a, false, null, null);
            return;
        }
        p23 p23Var = new p23(c2714qs);
        j64 j64Var = this.f5552q;
        boolean z2 = false;
        if (j64Var != null) {
            Charset charset = this.f5554s;
            gl3 gl3Var = hl3.f6697a;
            jd1.m6448t(charset, HttpAuthHeader.Parameters.Charset);
            int i3 = (int) c2714qs.f14365b;
            byte[] bArr = new byte[i3];
            p23Var.mo111Q(bArr, 0, i3);
            this.f5552q = j64Var.m6331b("DATA-----------------------------\n".concat(new String(bArr, charset)));
            p23Var.close();
            if (this.f5552q.f8231b.length() > 1000 || z) {
                m3998d(this.f5552q, false, this.f5553r);
                return;
            }
            return;
        }
        if (!this.f5555t) {
            m3998d(j64.f8226n.m6334h("headers not received before payload"), false, new fl2());
            return;
        }
        int i4 = (int) j;
        boolean z3 = true;
        try {
            if (this.f5550o) {
                AbstractC2724r.f14481g.log(Level.INFO, "Received data on closed stream");
                p23Var.close();
            } else {
                try {
                    lk2 lk2Var = this.f5536a;
                    lk2Var.getClass();
                    try {
                        if (lk2Var.isClosed() || lk2Var.f10010F) {
                            p23Var.close();
                        } else {
                            lk2Var.f10005A.m10316W(p23Var);
                            try {
                                lk2Var.m7260b();
                            } catch (Throwable th2) {
                                th = th2;
                                z3 = false;
                                if (z3) {
                                    p23Var.close();
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Throwable th4) {
                    try {
                        m4000f(th4);
                    } catch (Throwable th5) {
                        th = th5;
                        if (!z2) {
                            throw th;
                        }
                        p23Var.close();
                        throw th;
                    }
                }
            }
            if (z) {
                if (i4 > 0) {
                    this.f5552q = j64.f8226n.m6334h("Received unexpected EOS on non-empty DATA frame from server");
                } else {
                    this.f5552q = j64.f8226n.m6334h("Received unexpected EOS on empty DATA frame from server");
                }
                fl2 fl2Var = new fl2();
                this.f5553r = fl2Var;
                m4006m(this.f5552q, false, fl2Var);
            }
        } catch (Throwable th6) {
            th = th6;
            z2 = true;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m4004k(ArrayList arrayList, boolean z) {
        j64 j64VarM6331b;
        dl2 dl2Var = f5524L;
        if (z) {
            byte[][] bArrM4269a = gq4.m4269a(arrayList);
            int length = bArrM4269a.length / 2;
            fl2 fl2Var = new fl2();
            fl2Var.f5123b = length;
            fl2Var.f5122a = bArrM4269a;
            if (this.f5552q == null && !this.f5555t) {
                j64 j64VarM3996n = m3996n(fl2Var);
                this.f5552q = j64VarM3996n;
                if (j64VarM3996n != null) {
                    this.f5553r = fl2Var;
                }
            }
            j64 j64Var = this.f5552q;
            if (j64Var != null) {
                j64 j64VarM6331b2 = j64Var.m6331b("trailers: " + fl2Var);
                this.f5552q = j64VarM6331b2;
                m3998d(j64VarM6331b2, false, this.f5553r);
                return;
            }
            dl2 dl2Var2 = yy1.f20147b;
            j64 j64Var2 = (j64) fl2Var.m3665c(dl2Var2);
            if (j64Var2 != null) {
                j64VarM6331b = j64Var2.m6334h((String) fl2Var.m3665c(yy1.f20146a));
            } else if (this.f5555t) {
                j64VarM6331b = j64.f8219g.m6334h("missing GRPC status in response");
            } else {
                Integer num = (Integer) fl2Var.m3665c(dl2Var);
                j64VarM6331b = (num != null ? kf1.m6759g(num.intValue()) : j64.f8226n.m6334h("missing HTTP status code")).m6331b("missing GRPC status, inferred error from HTTP status code");
            }
            fl2Var.m3663a(dl2Var);
            fl2Var.m3663a(dl2Var2);
            fl2Var.m3663a(yy1.f20146a);
            if (this.f5550o) {
                AbstractC2724r.f14481g.log(Level.INFO, "Received trailers on closed stream:\n {1}\n {2}", new Object[]{j64VarM6331b, fl2Var});
                return;
            }
            for (nz1 nz1Var : this.f5543h.f6392a) {
                nz1Var.mo7425v(fl2Var);
            }
            m4006m(j64VarM6331b, false, fl2Var);
            return;
        }
        byte[][] bArrM4269a2 = gq4.m4269a(arrayList);
        int length2 = bArrM4269a2.length / 2;
        fl2 fl2Var2 = new fl2();
        fl2Var2.f5123b = length2;
        fl2Var2.f5122a = bArrM4269a2;
        j64 j64Var3 = this.f5552q;
        if (j64Var3 != null) {
            this.f5552q = j64Var3.m6331b("headers: " + fl2Var2);
            return;
        }
        try {
            if (this.f5555t) {
                j64 j64VarM6334h = j64.f8226n.m6334h("Received headers twice");
                this.f5552q = j64VarM6334h;
                this.f5552q = j64VarM6334h.m6331b("headers: " + fl2Var2);
                this.f5553r = fl2Var2;
                this.f5554s = m3995g(fl2Var2);
                return;
            }
            Integer num2 = (Integer) fl2Var2.m3665c(dl2Var);
            if (num2 != null && num2.intValue() >= 100 && num2.intValue() < 200) {
                j64 j64Var4 = this.f5552q;
                if (j64Var4 != null) {
                    this.f5552q = j64Var4.m6331b("headers: " + fl2Var2);
                    this.f5553r = fl2Var2;
                    this.f5554s = m3995g(fl2Var2);
                    return;
                }
                return;
            }
            this.f5555t = true;
            j64 j64VarM3996n2 = m3996n(fl2Var2);
            this.f5552q = j64VarM3996n2;
            if (j64VarM3996n2 != null) {
                this.f5552q = j64VarM3996n2.m6331b("headers: " + fl2Var2);
                this.f5553r = fl2Var2;
                this.f5554s = m3995g(fl2Var2);
                return;
            }
            fl2Var2.m3663a(dl2Var);
            fl2Var2.m3663a(yy1.f20147b);
            fl2Var2.m3663a(yy1.f20146a);
            m4001h(fl2Var2);
            j64 j64Var5 = this.f5552q;
            if (j64Var5 != null) {
                this.f5552q = j64Var5.m6331b("headers: " + fl2Var2);
                this.f5553r = fl2Var2;
                this.f5554s = m3995g(fl2Var2);
            }
        } catch (Throwable th) {
            j64 j64Var6 = this.f5552q;
            if (j64Var6 != null) {
                this.f5552q = j64Var6.m6331b("headers: " + fl2Var2);
                this.f5553r = fl2Var2;
                this.f5554s = m3995g(fl2Var2);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: l */
    public final void m4005l(j64 j64Var, k00 k00Var, boolean z, fl2 fl2Var) {
        jd1.m6448t(j64Var, "status");
        if (!this.f5550o || z) {
            this.f5550o = true;
            this.f5551p = j64Var.m6332f();
            synchronized (this.f5537b) {
                this.f5542g = true;
            }
            if (this.f5547l) {
                this.f5548m = null;
                m3999e(j64Var, k00Var, fl2Var);
                return;
            }
            this.f5548m = new RunnableC2679q(this, j64Var, k00Var, fl2Var, 0);
            lk2 lk2Var = this.f5536a;
            if (z) {
                lk2Var.close();
            } else {
                if (lk2Var.isClosed()) {
                    return;
                }
                if (lk2Var.f10005A.f16778c == 0) {
                    lk2Var.close();
                } else {
                    lk2Var.f10010F = true;
                }
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m4006m(j64 j64Var, boolean z, fl2 fl2Var) {
        m4005l(j64Var, k00.f8817a, z, fl2Var);
    }
}
