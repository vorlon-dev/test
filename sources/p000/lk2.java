package p000;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import java.util.zip.GZIPInputStream;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class lk2 implements Closeable {

    /* JADX INFO: renamed from: A */
    public u50 f10005A;

    /* JADX INFO: renamed from: B */
    public long f10006B;

    /* JADX INFO: renamed from: C */
    public boolean f10007C;

    /* JADX INFO: renamed from: D */
    public int f10008D;

    /* JADX INFO: renamed from: E */
    public int f10009E;

    /* JADX INFO: renamed from: F */
    public boolean f10010F;

    /* JADX INFO: renamed from: G */
    public volatile boolean f10011G;

    /* JADX INFO: renamed from: a */
    public g23 f10012a;

    /* JADX INFO: renamed from: b */
    public int f10013b;

    /* JADX INFO: renamed from: c */
    public final h64 f10014c;

    /* JADX INFO: renamed from: d */
    public final wx4 f10015d;

    /* JADX INFO: renamed from: e */
    public v00 f10016e;

    /* JADX INFO: renamed from: f */
    public byte[] f10017f;

    /* JADX INFO: renamed from: v */
    public int f10018v;

    /* JADX INFO: renamed from: w */
    public int f10019w;

    /* JADX INFO: renamed from: x */
    public int f10020x;

    /* JADX INFO: renamed from: y */
    public boolean f10021y;

    /* JADX INFO: renamed from: z */
    public u50 f10022z;

    public lk2(g23 g23Var, int i, h64 h64Var, wx4 wx4Var) {
        v00 v00Var = v00.f17387b;
        this.f10019w = 1;
        this.f10020x = 5;
        this.f10005A = new u50();
        this.f10007C = false;
        this.f10008D = -1;
        this.f10010F = false;
        this.f10011G = false;
        this.f10012a = g23Var;
        this.f10016e = v00Var;
        this.f10013b = i;
        this.f10014c = h64Var;
        jd1.m6448t(wx4Var, "transportTracer");
        this.f10015d = wx4Var;
    }

    /* JADX INFO: renamed from: b */
    public final void m7260b() {
        String str;
        if (this.f10007C) {
            return;
        }
        boolean z = true;
        this.f10007C = true;
        while (!this.f10011G && this.f10006B > 0 && m7263p()) {
            try {
                int iM1357C = ba0.m1357C(this.f10019w);
                if (iM1357C == 0) {
                    m7262o();
                } else {
                    if (iM1357C != 1) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("Invalid state: ");
                        int i = this.f10019w;
                        if (i != 1) {
                            str = i != 2 ? "null" : "BODY";
                        } else {
                            str = "HEADER";
                        }
                        sb.append(str);
                        throw new AssertionError(sb.toString());
                    }
                    m7261i();
                    this.f10006B--;
                }
            } catch (Throwable th) {
                this.f10007C = false;
                throw th;
            }
        }
        if (this.f10011G) {
            close();
            this.f10007C = false;
            return;
        }
        if (this.f10010F) {
            if (this.f10005A.f16778c != 0) {
                z = false;
            }
            if (z) {
                close();
            }
        }
        this.f10007C = false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (isClosed()) {
            return;
        }
        u50 u50Var = this.f10022z;
        boolean z = u50Var != null && u50Var.f16778c > 0;
        try {
            u50 u50Var2 = this.f10005A;
            if (u50Var2 != null) {
                u50Var2.close();
            }
            u50 u50Var3 = this.f10022z;
            if (u50Var3 != null) {
                u50Var3.close();
            }
            this.f10005A = null;
            this.f10022z = null;
            g23 g23Var = this.f10012a;
            k00 k00Var = k00.f8817a;
            boolean z2 = g23Var.f5549n;
            k23 k23Var = g23Var.f5530F;
            int i = g23Var.f5534J;
            if (z2) {
                k23Var.m6663i(i, null, k00Var, false, null, null);
            } else {
                k23Var.m6663i(i, null, k00Var, false, ms0.CANCEL, null);
            }
            jd1.m6401A(g23Var.f5550o, "status should have been reported on deframer closed");
            g23Var.f5547l = true;
            if (g23Var.f5551p && z) {
                g23Var.m4006m(j64.f8226n.m6334h("Encountered end-of-stream mid-frame"), true, new fl2());
            }
            RunnableC2679q runnableC2679q = g23Var.f5548m;
            if (runnableC2679q != null) {
                runnableC2679q.run();
                g23Var.f5548m = null;
            }
        } catch (Throwable th) {
            this.f10005A = null;
            this.f10022z = null;
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m7261i() {
        Object kk2Var;
        int i = this.f10008D;
        long j = this.f10009E;
        h64 h64Var = this.f10014c;
        for (nz1 nz1Var : h64Var.f6392a) {
            nz1Var.mo7424u(i, j);
        }
        this.f10009E = 0;
        if (this.f10021y) {
            v00 v00Var = this.f10016e;
            if (v00Var == v00.f17387b) {
                throw j64.f8226n.m6334h("Can't decode compressed gRPC message as compression not configured").m6330a();
            }
            try {
                u50 u50Var = this.f10022z;
                gl3 gl3Var = hl3.f6697a;
                fl3 fl3Var = new fl3();
                jd1.m6448t(u50Var, "buffer");
                fl3Var.f5124a = u50Var;
                InputStream gZIPInputStream = fl3Var;
                switch (v00Var.f17388a) {
                    case 0:
                        break;
                    default:
                        gZIPInputStream = new GZIPInputStream(fl3Var);
                        break;
                }
                kk2Var = new kk2(gZIPInputStream, this.f10013b, h64Var);
            } catch (IOException e) {
                qg1.m9205m(e);
                return;
            }
        } else {
            long j2 = this.f10022z.f16778c;
            for (nz1 nz1Var2 : h64Var.f6392a) {
                nz1Var2.mo7426w(j2);
            }
            u50 u50Var2 = this.f10022z;
            gl3 gl3Var2 = hl3.f6697a;
            fl3 fl3Var2 = new fl3();
            jd1.m6448t(u50Var2, "buffer");
            fl3Var2.f5124a = u50Var2;
            kk2Var = fl3Var2;
        }
        this.f10022z.getClass();
        this.f10022z = null;
        g23 g23Var = this.f10012a;
        kl5 kl5Var = new kl5(19);
        kl5Var.f9339b = kk2Var;
        g23Var.f5545j.mo1549c(kl5Var);
        this.f10019w = 1;
        this.f10020x = 5;
    }

    public final boolean isClosed() {
        return this.f10005A == null;
    }

    /* JADX INFO: renamed from: o */
    public final void m7262o() {
        int iMo112S = this.f10022z.mo112S();
        if ((iMo112S & 254) != 0) {
            throw j64.f8226n.m6334h("gRPC frame header malformed: reserved bits not zero").m6330a();
        }
        this.f10021y = (iMo112S & 1) != 0;
        u50 u50Var = this.f10022z;
        u50Var.m116b(4);
        int iMo112S2 = u50Var.mo112S() | (u50Var.mo112S() << 24) | (u50Var.mo112S() << 16) | (u50Var.mo112S() << 8);
        this.f10020x = iMo112S2;
        if (iMo112S2 < 0 || iMo112S2 > this.f10013b) {
            j64 j64Var = j64.f8223k;
            Locale locale = Locale.US;
            throw j64Var.m6334h("gRPC message exceeds maximum size " + this.f10013b + ": " + iMo112S2).m6330a();
        }
        int i = this.f10008D + 1;
        this.f10008D = i;
        for (nz1 nz1Var : this.f10014c.f6392a) {
            nz1Var.mo7423t(i);
        }
        wx4 wx4Var = this.f10015d;
        ((me2) wx4Var.f18596c).mo4527b();
        ((xp0) wx4Var.f18595b).m11360h();
        this.f10019w = 2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0057, code lost:
    
        if (r8.f10019w == 2) goto L17;
     */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX INFO: renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m7263p() throws java.lang.Throwable {
        /*
            r8 = this;
            h64 r0 = r8.f10014c
            r1 = 2
            r2 = 0
            u50 r3 = r8.f10022z     // Catch: java.lang.Throwable -> L10
            if (r3 != 0) goto L12
            u50 r3 = new u50     // Catch: java.lang.Throwable -> L10
            r3.<init>()     // Catch: java.lang.Throwable -> L10
            r8.f10022z = r3     // Catch: java.lang.Throwable -> L10
            goto L12
        L10:
            r3 = move-exception
            goto L5b
        L12:
            r3 = r2
        L13:
            int r4 = r8.f10020x     // Catch: java.lang.Throwable -> L48
            u50 r5 = r8.f10022z     // Catch: java.lang.Throwable -> L48
            int r5 = r5.f16778c     // Catch: java.lang.Throwable -> L48
            int r4 = r4 - r5
            if (r4 <= 0) goto L4d
            u50 r5 = r8.f10005A     // Catch: java.lang.Throwable -> L48
            int r5 = r5.f16778c     // Catch: java.lang.Throwable -> L48
            if (r5 != 0) goto L37
            if (r3 <= 0) goto L36
            g23 r4 = r8.f10012a
            r4.m3997c(r3)
            int r4 = r8.f10019w
            if (r4 != r1) goto L36
        L2d:
            long r4 = (long) r3
            r0.m4433a(r4)
            int r0 = r8.f10009E
            int r0 = r0 + r3
            r8.f10009E = r0
        L36:
            return r2
        L37:
            int r4 = java.lang.Math.min(r4, r5)     // Catch: java.lang.Throwable -> L48
            int r3 = r3 + r4
            u50 r5 = r8.f10022z     // Catch: java.lang.Throwable -> L48
            u50 r6 = r8.f10005A     // Catch: java.lang.Throwable -> L48
            a2 r4 = r6.mo119p(r4)     // Catch: java.lang.Throwable -> L48
            r5.m10316W(r4)     // Catch: java.lang.Throwable -> L48
            goto L13
        L48:
            r2 = move-exception
            r7 = r3
            r3 = r2
            r2 = r7
            goto L5b
        L4d:
            r2 = 1
            if (r3 <= 0) goto L5a
            g23 r4 = r8.f10012a
            r4.m3997c(r3)
            int r4 = r8.f10019w
            if (r4 != r1) goto L5a
            goto L2d
        L5a:
            return r2
        L5b:
            if (r2 <= 0) goto L6f
            g23 r4 = r8.f10012a
            r4.m3997c(r2)
            int r4 = r8.f10019w
            if (r4 != r1) goto L6f
            long r4 = (long) r2
            r0.m4433a(r4)
            int r0 = r8.f10009E
            int r0 = r0 + r2
            r8.f10009E = r0
        L6f:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.lk2.m7263p():boolean");
    }
}
