package p000;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class aa5 extends o85 {
    public static final /* synthetic */ int zzd = 0;
    private static final Map zze = new ConcurrentHashMap();
    private int zzb;
    protected hc5 zzc;

    public aa5() {
        this.zza = 0;
        this.zzb = -1;
        this.zzc = hc5.f6502f;
    }

    /* JADX INFO: renamed from: e */
    public static aa5 m270e(aa5 aa5Var, byte[] bArr, o95 o95Var) throws pa5 {
        int length = bArr.length;
        if (length != 0) {
            aa5 aa5VarM280i = aa5Var.m280i();
            try {
                yb5 yb5VarM10008a = tb5.f16027c.m10008a(aa5VarM280i.getClass());
                yb5VarM10008a.mo7165g(aa5VarM280i, bArr, 0, length, new r85(o95Var));
                yb5VarM10008a.mo7166h(aa5VarM280i);
                aa5Var = aa5VarM280i;
            } catch (dc5 e) {
                throw e.m3039a();
            } catch (pa5 e2) {
                if (e2.f13290a) {
                    throw new pa5(e2.getMessage(), e2);
                }
                throw e2;
            } catch (IOException e3) {
                if (e3.getCause() instanceof pa5) {
                    throw ((pa5) e3.getCause());
                }
                throw new pa5(e3.getMessage(), e3);
            } catch (IndexOutOfBoundsException unused) {
                nl5.m7799g("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
                return null;
            }
        }
        m275r(aa5Var);
        return aa5Var;
    }

    /* JADX INFO: renamed from: n */
    public static aa5 m271n(Class cls) {
        Map map = zze;
        aa5 aa5Var = (aa5) map.get(cls);
        if (aa5Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                aa5Var = (aa5) map.get(cls);
            } catch (ClassNotFoundException e) {
                qg1.m9203k("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (aa5Var != null) {
            return aa5Var;
        }
        aa5 aa5Var2 = (aa5) ((aa5) mc5.m7454d(cls)).mo285s(6);
        if (aa5Var2 != null) {
            map.put(cls, aa5Var2);
            return aa5Var2;
        }
        a73.m192c();
        return null;
    }

    /* JADX INFO: renamed from: o */
    public static void m272o(Class cls, aa5 aa5Var) {
        aa5Var.m279h();
        zze.put(cls, aa5Var);
    }

    /* JADX INFO: renamed from: p */
    public static Object m273p(Method method, aa5 aa5Var, Object... objArr) {
        try {
            return method.invoke(aa5Var, objArr);
        } catch (IllegalAccessException e) {
            xh2.m11308n("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            xh2.m11308n("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m274q(aa5 aa5Var, boolean z) {
        byte bByteValue = ((Byte) aa5Var.mo285s(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        boolean zZzl = tb5.f16027c.m10008a(aa5Var.getClass()).zzl(aa5Var);
        if (z) {
            aa5Var.mo285s(2);
        }
        return zZzl;
    }

    /* JADX INFO: renamed from: r */
    public static void m275r(aa5 aa5Var) throws pa5 {
        if (aa5Var != null && !m274q(aa5Var, true)) {
            throw new dc5().m3039a();
        }
    }

    @Override // p000.o85
    /* JADX INFO: renamed from: c */
    public final int mo276c(yb5 yb5Var) {
        if (m278g()) {
            int iMo7160b = yb5Var.mo7160b(this);
            if (iMo7160b >= 0) {
                return iMo7160b;
            }
            a34.m144r(String.valueOf(iMo7160b).length() + 42, iMo7160b);
            return 0;
        }
        int i = this.zzb & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iMo7160b2 = yb5Var.mo7160b(this);
        if (iMo7160b2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iMo7160b2;
            return iMo7160b2;
        }
        a34.m144r(String.valueOf(iMo7160b2).length() + 42, iMo7160b2);
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return tb5.f16027c.m10008a(getClass()).mo7161c(this, (aa5) obj);
    }

    /* JADX INFO: renamed from: f */
    public final void m277f(j95 j95Var) {
        yb5 yb5VarM10008a = tb5.f16027c.m10008a(getClass());
        l95 l95Var = j95Var.f8293a;
        if (l95Var == null) {
            l95Var = new l95(j95Var);
        }
        yb5VarM10008a.mo7163e(this, l95Var);
    }

    /* JADX INFO: renamed from: g */
    public final boolean m278g() {
        return (this.zzb & Integer.MIN_VALUE) != 0;
    }

    /* JADX INFO: renamed from: h */
    public final void m279h() {
        this.zzb &= Integer.MAX_VALUE;
    }

    public final int hashCode() {
        if (m278g()) {
            return tb5.f16027c.m10008a(getClass()).mo7159a(this);
        }
        int i = this.zza;
        if (i != 0) {
            return i;
        }
        int iMo7159a = tb5.f16027c.m10008a(getClass()).mo7159a(this);
        this.zza = iMo7159a;
        return iMo7159a;
    }

    /* JADX INFO: renamed from: i */
    public final aa5 m280i() {
        return (aa5) mo285s(4);
    }

    /* JADX INFO: renamed from: j */
    public final x95 m281j() {
        return (x95) mo285s(5);
    }

    /* JADX INFO: renamed from: k */
    public final x95 m282k() {
        x95 x95Var = (x95) mo285s(5);
        x95Var.m11223f(this);
        return x95Var;
    }

    /* JADX INFO: renamed from: l */
    public final void m283l() {
        this.zzb = (this.zzb & Integer.MIN_VALUE) | Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: m */
    public final int m284m() {
        if (m278g()) {
            int iMo7160b = tb5.f16027c.m10008a(getClass()).mo7160b(this);
            if (iMo7160b >= 0) {
                return iMo7160b;
            }
            a34.m144r(String.valueOf(iMo7160b).length() + 42, iMo7160b);
            return 0;
        }
        int i = this.zzb & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iMo7160b2 = tb5.f16027c.m10008a(getClass()).mo7160b(this);
        if (iMo7160b2 >= 0) {
            this.zzb = (this.zzb & Integer.MIN_VALUE) | iMo7160b2;
            return iMo7160b2;
        }
        a34.m144r(String.valueOf(iMo7160b2).length() + 42, iMo7160b2);
        return 0;
    }

    /* JADX INFO: renamed from: s */
    public abstract Object mo285s(int i);

    public final String toString() {
        String string = super.toString();
        char[] cArr = kb5.f9084a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        kb5.m6718b(this, sb, 0);
        return sb.toString();
    }
}
