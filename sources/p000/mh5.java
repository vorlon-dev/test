package p000;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class mh5 extends sg5 {
    private static final Map<Class<?>, mh5> zzc = new ConcurrentHashMap();
    protected qi5 zzb;
    private int zzd;

    public mh5() {
        this.zza = 0;
        this.zzd = -1;
        this.zzb = qi5.f14179f;
    }

    /* JADX INFO: renamed from: e */
    public static Object m7482e(Method method, mh5 mh5Var, Object... objArr) {
        try {
            return method.invoke(mh5Var, objArr);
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

    /* JADX INFO: renamed from: f */
    public static mh5 m7483f(Class cls) {
        Map<Class<?>, mh5> map = zzc;
        mh5 mh5Var = map.get(cls);
        if (mh5Var == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                mh5Var = map.get(cls);
            } catch (ClassNotFoundException e) {
                qg1.m9203k("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (mh5Var != null) {
            return mh5Var;
        }
        mh5 mh5Var2 = (mh5) ((mh5) ti5.m10047a(cls)).mo1410d(6);
        if (mh5Var2 != null) {
            map.put(cls, mh5Var2);
            return mh5Var2;
        }
        a73.m192c();
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static mh5 m7484g(mh5 mh5Var, y85 y85Var, hh5 hh5Var) throws th5 {
        mh5 mh5VarM7494p = mh5Var.m7494p();
        try {
            fi5 fi5Var = fi5.f5076c;
            fi5Var.getClass();
            gi5 gi5VarM3636a = fi5Var.m3636a(mh5VarM7494p.getClass());
            a10 a10Var = (a10) y85Var.f19481c;
            if (a10Var == null) {
                a10Var = new a10(y85Var, (byte) 0);
            }
            gi5VarM3636a.mo1982i(mh5VarM7494p, a10Var, hh5Var);
            gi5VarM3636a.mo1976c(mh5VarM7494p);
            return mh5VarM7494p;
        } catch (IOException e) {
            if (e.getCause() instanceof th5) {
                throw ((th5) e.getCause());
            }
            throw new th5(e.getMessage(), e);
        } catch (li5 e2) {
            throw new th5(e2.getMessage());
        } catch (RuntimeException e3) {
            if (e3.getCause() instanceof th5) {
                throw ((th5) e3.getCause());
            }
            throw e3;
        } catch (th5 e4) {
            if (e4.f16119a) {
                throw new th5(e4.getMessage(), e4);
            }
            throw e4;
        }
    }

    /* JADX INFO: renamed from: h */
    public static mh5 m7485h(mh5 mh5Var, xg5 xg5Var, hh5 hh5Var) throws th5 {
        bh5 bh5VarMo378l = xg5Var.mo378l();
        mh5 mh5VarM7484g = m7484g(mh5Var, bh5VarMo378l, hh5Var);
        bh5VarMo378l.mo1492t(0);
        m7488m(mh5VarM7484g);
        return mh5VarM7484g;
    }

    /* JADX INFO: renamed from: i */
    public static mh5 m7486i(mh5 mh5Var, byte[] bArr, hh5 hh5Var) throws th5 {
        int length = bArr.length;
        if (length != 0) {
            mh5 mh5VarM7494p = mh5Var.m7494p();
            try {
                fi5 fi5Var = fi5.f5076c;
                fi5Var.getClass();
                gi5 gi5VarM3636a = fi5Var.m3636a(mh5VarM7494p.getClass());
                r85 r85Var = new r85();
                hh5Var.getClass();
                gi5VarM3636a.mo1979f(mh5VarM7494p, bArr, 0, length, r85Var);
                gi5VarM3636a.mo1976c(mh5VarM7494p);
                mh5Var = mh5VarM7494p;
            } catch (IOException e) {
                if (e.getCause() instanceof th5) {
                    throw ((th5) e.getCause());
                }
                throw new th5(e.getMessage(), e);
            } catch (IndexOutOfBoundsException unused) {
                throw th5.m10046g();
            } catch (li5 e2) {
                throw new th5(e2.getMessage());
            } catch (th5 e3) {
                if (e3.f16119a) {
                    throw new th5(e3.getMessage(), e3);
                }
                throw e3;
            }
        }
        m7488m(mh5Var);
        return mh5Var;
    }

    /* JADX INFO: renamed from: l */
    public static void m7487l(Class cls, mh5 mh5Var) {
        mh5Var.m7496r();
        zzc.put(cls, mh5Var);
    }

    /* JADX INFO: renamed from: m */
    public static void m7488m(mh5 mh5Var) throws th5 {
        if (mh5Var != null && !m7489n(mh5Var, true)) {
            throw new th5(new li5().getMessage());
        }
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m7489n(mh5 mh5Var, boolean z) {
        byte bByteValue = ((Byte) mh5Var.mo1410d(1)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        fi5 fi5Var = fi5.f5076c;
        fi5Var.getClass();
        boolean zMo1975b = fi5Var.m3636a(mh5Var.getClass()).mo1975b(mh5Var);
        if (z) {
            mh5Var.mo1410d(2);
        }
        return zMo1975b;
    }

    @Override // p000.sg5
    /* JADX INFO: renamed from: b */
    public final int mo7490b(gi5 gi5Var) {
        int iMo1980g;
        int iMo1980g2;
        if (m7497s()) {
            if (gi5Var == null) {
                fi5 fi5Var = fi5.f5076c;
                fi5Var.getClass();
                iMo1980g2 = fi5Var.m3636a(getClass()).mo1980g(this);
            } else {
                iMo1980g2 = gi5Var.mo1980g(this);
            }
            if (iMo1980g2 >= 0) {
                return iMo1980g2;
            }
            C0522cg.m1953m(n32.m7629e(iMo1980g2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.zzd;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (gi5Var == null) {
            fi5 fi5Var2 = fi5.f5076c;
            fi5Var2.getClass();
            iMo1980g = fi5Var2.m3636a(getClass()).mo1980g(this);
        } else {
            iMo1980g = gi5Var.mo1980g(this);
        }
        m7491j(iMo1980g);
        return iMo1980g;
    }

    /* JADX INFO: renamed from: d */
    public abstract Object mo1410d(int i);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        fi5 fi5Var = fi5.f5076c;
        fi5Var.getClass();
        return fi5Var.m3636a(getClass()).mo1977d(this, (mh5) obj);
    }

    public final int hashCode() {
        if (m7497s()) {
            fi5 fi5Var = fi5.f5076c;
            fi5Var.getClass();
            return fi5Var.m3636a(getClass()).mo1978e(this);
        }
        if (this.zza == 0) {
            fi5 fi5Var2 = fi5.f5076c;
            fi5Var2.getClass();
            this.zza = fi5Var2.m3636a(getClass()).mo1978e(this);
        }
        return this.zza;
    }

    /* JADX INFO: renamed from: j */
    public final void m7491j(int i) {
        if (i < 0) {
            C0522cg.m1953m(n32.m7629e(i, "serialized size must be non-negative, was "));
        } else {
            this.zzd = (i & Integer.MAX_VALUE) | (this.zzd & Integer.MIN_VALUE);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m7492k(xj0 xj0Var) {
        fi5 fi5Var = fi5.f5076c;
        fi5Var.getClass();
        gi5 gi5VarM3636a = fi5Var.m3636a(getClass());
        m75 m75Var = (m75) xj0Var.f19021a;
        if (m75Var == null) {
            m75Var = new m75(xj0Var);
        }
        gi5VarM3636a.mo1974a(this, m75Var);
    }

    /* JADX INFO: renamed from: o */
    public final kh5 m7493o() {
        return (kh5) mo1410d(5);
    }

    /* JADX INFO: renamed from: p */
    public final mh5 m7494p() {
        return (mh5) mo1410d(4);
    }

    /* JADX INFO: renamed from: q */
    public final void m7495q() {
        fi5 fi5Var = fi5.f5076c;
        fi5Var.getClass();
        fi5Var.m3636a(getClass()).mo1976c(this);
        m7496r();
    }

    /* JADX INFO: renamed from: r */
    public final void m7496r() {
        this.zzd &= Integer.MAX_VALUE;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m7497s() {
        return (this.zzd & Integer.MIN_VALUE) != 0;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = bi5.f1562a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        bi5.m1499c(this, sb, 0);
        return sb.toString();
    }
}
