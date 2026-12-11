package p000;

import java.util.Arrays;
import java.util.Objects;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class yd6 implements td6, ef6 {

    /* JADX INFO: renamed from: i */
    public static final String f19617i = new String();

    /* JADX INFO: renamed from: a */
    public final Level f19618a;

    /* JADX INFO: renamed from: b */
    public final long f19619b;

    /* JADX INFO: renamed from: c */
    public le6 f19620c;

    /* JADX INFO: renamed from: d */
    public we6 f19621d;

    /* JADX INFO: renamed from: e */
    public rf6 f19622e;

    /* JADX INFO: renamed from: f */
    public p65 f19623f;

    /* JADX INFO: renamed from: g */
    public Object[] f19624g;

    /* JADX INFO: renamed from: h */
    public final /* synthetic */ r55 f19625h;

    public yd6(r55 r55Var, Level level) {
        Objects.requireNonNull(r55Var);
        this.f19625h = r55Var;
        m65.f10380a.getClass();
        long nanos = TimeUnit.MILLISECONDS.toNanos(System.currentTimeMillis());
        this.f19620c = null;
        this.f19621d = null;
        this.f19622e = null;
        this.f19623f = null;
        this.f19624g = null;
        w95.m10912G(level, "level");
        this.f19618a = level;
        this.f19619b = nanos;
    }

    @Override // p000.ef6
    /* JADX INFO: renamed from: a */
    public final ef6 mo342a(Throwable th) {
        if6 if6Var = ke6.f9140a;
        w95.m10912G(if6Var, "metadata key");
        if (th != null) {
            m11594d(if6Var, th);
        }
        return this;
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00f9  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v19 */
    /* JADX WARN: Type inference failed for: r10v20, types: [rf6] */
    /* JADX WARN: Type inference failed for: r10v22, types: [vf6] */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r18v0, types: [yd6] */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v22, types: [rf6] */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v24, types: [rf6] */
    /* JADX WARN: Type inference failed for: r4v26 */
    /* JADX WARN: Type inference failed for: r4v27 */
    /* JADX WARN: Type inference failed for: r4v31 */
    @Override // p000.ef6
    /* JADX INFO: renamed from: b */
    public final void mo343b(String str, Object[] objArr) {
        boolean z;
        le6 le6Var;
        StackTraceElement[] stackTraceElementArr;
        int iM7188H;
        int i;
        nd6 nd6Var;
        ?? mf6Var;
        ?? r10;
        jf6 jf6Var;
        we6 we6Var = this.f19621d;
        se6 se6Var = we6.f18280a;
        if (we6Var == null) {
            ((r65) m65.f10380a).getClass();
            r65.f14618b.getClass();
            this.f19621d = se6Var;
        }
        ye6 xf6Var = this.f19621d;
        if (xf6Var != se6Var) {
            le6 le6Var2 = this.f19620c;
            if (le6Var2 != null && le6Var2.f9866u > 0) {
                w95.m10912G(xf6Var, "logSiteKey");
                int i2 = le6Var2.f9866u;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (ke6.f9145f.equals(le6Var2.mo4040C(i3))) {
                        xf6Var = new xf6(xf6Var, le6Var2.mo4041D(i3));
                    }
                }
            }
        } else {
            xf6Var = null;
        }
        g36 g36VarM11593c = m11593c();
        int iMo4043v = g36VarM11593c.mo4043v();
        for (int i4 = 0; i4 < iMo4043v; i4++) {
            if (g36VarM11593c.mo4040C(i4).f7178a == "eye3tag") {
                if (g36VarM11593c.mo4042F(ke6.f9140a) != null) {
                    break;
                }
                if6 if6Var = ke6.f9148i;
                if (g36VarM11593c.mo4042F(if6Var) != null) {
                    break;
                }
                m11594d(if6Var, yf6.SMALL);
                break;
            }
        }
        le6 le6Var3 = this.f19620c;
        int i5 = -1;
        jf6 jf6Var2 = rf6.f14734a;
        if (le6Var3 != null) {
            if (xf6Var != null) {
                int i6 = rd6.f14707d;
                if (le6Var3.mo4042F(ke6.f9143d) != null) {
                    xh2.m11303i();
                    return;
                }
                le6 le6Var4 = this.f19620c;
                kd6 kd6Var = nd6.f11110d;
                Integer num = (Integer) le6Var4.mo4042F(ke6.f9141b);
                if (num == null) {
                    mf6Var = 0;
                } else {
                    nd6Var = (nd6) nd6.f11110d.m11323v(xf6Var, le6Var4);
                    if (nd6Var.f11111c.incrementAndGet() < num.intValue()) {
                        mf6Var = nd6Var;
                        mf6Var = jf6Var2;
                    }
                }
                mf6Var = nd6Var;
                le6 le6Var5 = this.f19620c;
                kd6 kd6Var2 = vf6.f17652d;
                Integer num2 = (Integer) le6Var5.mo4042F(ke6.f9142c);
                if (num2 == null || num2.intValue() <= 0) {
                    r10 = 0;
                } else {
                    r10 = (vf6) vf6.f17652d.m11323v(xf6Var, le6Var5);
                    int iNextInt = ((Random) vf6.f17653e.get()).nextInt(num2.intValue());
                    AtomicInteger atomicInteger = r10.f17654c;
                    if ((iNextInt == 0 ? atomicInteger.incrementAndGet() : atomicInteger.get()) <= 0) {
                        r10 = jf6Var2;
                    }
                }
                if (mf6Var == 0) {
                    mf6Var = r10;
                } else if (r10 != 0 && mf6Var != jf6Var2 && r10 != (jf6Var = rf6.f14735b)) {
                    if (r10 == jf6Var2 || mf6Var == jf6Var) {
                        mf6Var = r10;
                    } else {
                        mf6Var = new mf6(mf6Var, r10);
                    }
                }
                this.f19622e = mf6Var;
                z = mf6Var != jf6Var2;
            }
            le6 le6Var6 = this.f19620c;
            if6 if6Var2 = ke6.f9148i;
            yf6 yf6Var = (yf6) le6Var6.mo4042F(if6Var2);
            if (yf6Var != null) {
                le6 le6Var7 = this.f19620c;
                if (le6Var7 != null && (iM7188H = le6Var7.m7188H(if6Var2)) >= 0) {
                    int i7 = iM7188H + iM7188H;
                    int i8 = i7 + 2;
                    while (true) {
                        i = le6Var7.f9866u;
                        if (i8 >= i + i) {
                            break;
                        }
                        Object obj = le6Var7.f9865t[i8];
                        if (!obj.equals(if6Var2)) {
                            Object[] objArr2 = le6Var7.f9865t;
                            objArr2[i7] = obj;
                            objArr2[i7 + 1] = objArr2[i8 + 1];
                            i7 += 2;
                        }
                        i8 += 2;
                    }
                    le6Var7.f9866u = i - ((i8 - i7) >> 1);
                    while (i7 < i8) {
                        le6Var7.f9865t[i7] = null;
                        i7++;
                    }
                }
                g36 g36VarM11593c2 = m11593c();
                if6 if6Var3 = ke6.f9140a;
                Throwable th = (Throwable) g36VarM11593c2.mo4042F(if6Var3);
                int i9 = yf6Var.f19656a;
                String[] strArr = d85.f3513a;
                if (i9 <= 0 && i9 != -1) {
                    C0522cg.m1952l("invalid maximum depth: 0");
                    return;
                }
                d85.f3514b.getClass();
                if (!(i9 == -1 || i9 > 0)) {
                    C0522cg.m1952l("maxDepth must be > 0 or -1");
                    return;
                }
                StackTraceElement[] stackTrace = new Throwable().getStackTrace();
                String name = yd6.class.getName();
                int i10 = 3;
                boolean z2 = false;
                while (true) {
                    if (i10 >= stackTrace.length) {
                        i10 = -1;
                        break;
                    }
                    if (!stackTrace[i10].getClassName().equals(name)) {
                        if (z2) {
                            break;
                        }
                    } else {
                        z2 = true;
                    }
                    i10++;
                }
                if (i10 == -1) {
                    stackTraceElementArr = new StackTraceElement[0];
                } else {
                    int length = stackTrace.length - i10;
                    if (i9 <= 0 || i9 >= length) {
                        i9 = length;
                    }
                    stackTraceElementArr = new StackTraceElement[i9];
                    System.arraycopy(stackTrace, i10, stackTraceElementArr, 0, i9);
                }
                cf6 cf6Var = new cf6(yf6Var.toString(), th);
                cf6Var.setStackTrace(stackTraceElementArr);
                m11594d(if6Var3, cf6Var);
            }
        }
        rf6 rf6Var = this.f19622e;
        if (rf6Var != null) {
            of6 of6Var = (of6) of6.f11794c.m11323v(xf6Var, this.f19620c);
            AtomicInteger atomicInteger2 = of6Var.f11796b;
            AtomicBoolean atomicBoolean = of6Var.f11795a;
            int iIncrementAndGet = atomicInteger2.incrementAndGet();
            if (rf6Var != jf6Var2 && atomicBoolean.compareAndSet(false, true)) {
                try {
                    rf6Var.mo6493a();
                    atomicBoolean.set(false);
                    atomicInteger2.addAndGet(-iIncrementAndGet);
                    i5 = (-1) + iIncrementAndGet;
                } catch (Throwable th2) {
                    atomicBoolean.set(false);
                    throw th2;
                }
            }
            if (z && i5 > 0 && (le6Var = this.f19620c) != null) {
                le6Var.m7187G(ke6.f9144e, Integer.valueOf(i5));
            }
            z &= i5 >= 0;
        }
        if (z) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            this.f19624g = objArrCopyOf;
            for (Object obj2 : objArrCopyOf) {
            }
            if (str != f19617i) {
                z75 z75Var = z75.f20379b;
                this.f19623f = new p65(str);
            }
            ((r65) m65.f10380a).getClass();
            s75 s75VarMo2923b = y65.f19452b.mo2923b();
            if (!s75VarMo2923b.f15239a.isEmpty()) {
                g36 g36VarM11593c3 = m11593c();
                ge6 ge6Var = ke6.f9147h;
                s75 s75Var = (s75) g36VarM11593c3.mo4042F(ge6Var);
                if (s75Var != null) {
                    p75 p75Var = s75Var.f15239a;
                    if (!p75Var.isEmpty()) {
                        p75 p75Var2 = s75VarMo2923b.f15239a;
                        if (!p75Var2.isEmpty()) {
                            s75Var = new s75(new p75(p75Var2, p75Var));
                        }
                        s75VarMo2923b = s75Var;
                    }
                }
                m11594d(ge6Var, s75VarMo2923b);
            }
            AbstractC1344e5 abstractC1344e5 = (AbstractC1344e5) this.f19625h.f14600b;
            try {
                e85 e85Var = (e85) e85.f4150b.get();
                int i11 = e85Var.f4151a + 1;
                e85Var.f4151a = i11;
                if (i11 == 0) {
                    throw new AssertionError("Overflow of RecursionDepth (possible error in core library)");
                }
                try {
                    if (i11 <= 100) {
                        abstractC1344e5.mo211c(this);
                    } else {
                        r55.m9456t("unbounded recursion in log statement", this);
                    }
                    e85Var.close();
                } catch (Throwable th3) {
                    try {
                        e85Var.close();
                        throw th3;
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                        throw th3;
                    }
                }
            } catch (RuntimeException e) {
                try {
                    abstractC1344e5.mo3307d(e, this);
                } catch (RuntimeException e2) {
                    String name2 = e2.getClass().getName();
                    String message = e2.getMessage();
                    StringBuilder sb = new StringBuilder(name2.length() + 2 + String.valueOf(message).length());
                    sb.append(name2);
                    sb.append(": ");
                    sb.append(message);
                    r55.m9456t(sb.toString(), this);
                    try {
                        e2.printStackTrace(System.err);
                    } catch (RuntimeException unused) {
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final g36 m11593c() {
        le6 le6Var = this.f19620c;
        return le6Var != null ? le6Var : pg6.f13433t;
    }

    /* JADX INFO: renamed from: d */
    public final void m11594d(if6 if6Var, Object obj) {
        if (this.f19620c == null) {
            le6 le6Var = new le6();
            le6Var.f9865t = new Object[8];
            le6Var.f9866u = 0;
            this.f19620c = le6Var;
        }
        this.f19620c.m7187G(if6Var, obj);
    }

    @Override // p000.ef6
    public final ef6 zzn() {
        te6 te6Var = new te6();
        te6Var.f16066b = 0;
        if (this.f19621d == null) {
            this.f19621d = te6Var;
        }
        return this;
    }
}
