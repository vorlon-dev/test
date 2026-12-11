package p000;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.webkit.Profile;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class fg2 extends pf2 {

    /* JADX INFO: renamed from: E */
    public static final Method f5003E;

    /* JADX INFO: renamed from: a */
    public final kd1 f5006a;

    /* JADX INFO: renamed from: b */
    public final kd1 f5007b;

    /* JADX INFO: renamed from: c */
    public final ArrayList f5008c;

    /* JADX INFO: renamed from: d */
    public final mr2 f5009d;

    /* JADX INFO: renamed from: e */
    public final ArrayList f5010e;

    /* JADX INFO: renamed from: f */
    public final String f5011f;

    /* JADX INFO: renamed from: g */
    public final String f5012g;

    /* JADX INFO: renamed from: h */
    public final ph0 f5013h;

    /* JADX INFO: renamed from: i */
    public final x50 f5014i;

    /* JADX INFO: renamed from: j */
    public final long f5015j;

    /* JADX INFO: renamed from: k */
    public final int f5016k;

    /* JADX INFO: renamed from: l */
    public final int f5017l;

    /* JADX INFO: renamed from: m */
    public final long f5018m;

    /* JADX INFO: renamed from: n */
    public final long f5019n;

    /* JADX INFO: renamed from: o */
    public final boolean f5020o;

    /* JADX INFO: renamed from: p */
    public final py1 f5021p;

    /* JADX INFO: renamed from: q */
    public final boolean f5022q;

    /* JADX INFO: renamed from: r */
    public final boolean f5023r;

    /* JADX INFO: renamed from: s */
    public final boolean f5024s;

    /* JADX INFO: renamed from: t */
    public final boolean f5025t;

    /* JADX INFO: renamed from: u */
    public final boolean f5026u;

    /* JADX INFO: renamed from: v */
    public final boolean f5027v;

    /* JADX INFO: renamed from: w */
    public final kl5 f5028w;

    /* JADX INFO: renamed from: x */
    public final r55 f5029x;

    /* JADX INFO: renamed from: y */
    public static final Logger f5004y = Logger.getLogger(fg2.class.getName());

    /* JADX INFO: renamed from: z */
    public static final long f5005z = 1800000;

    /* JADX INFO: renamed from: A */
    public static final long f4999A = 1000;

    /* JADX INFO: renamed from: B */
    public static final kd1 f5000B = new kd1(kf1.f9173p, 20);

    /* JADX INFO: renamed from: C */
    public static final ph0 f5001C = ph0.f13438d;

    /* JADX INFO: renamed from: D */
    public static final x50 f5002D = x50.f18722b;

    static {
        Method declaredMethod;
        try {
            Class<?> cls = Class.forName("io.grpc.census.InternalCensusStatsAccessor");
            Class cls2 = Boolean.TYPE;
            declaredMethod = cls.getDeclaredMethod("getClientInterceptor", cls2, cls2, cls2, cls2);
        } catch (ClassNotFoundException e) {
            f5004y.log(Level.FINE, "Unable to apply census stats", (Throwable) e);
            declaredMethod = null;
        } catch (NoSuchMethodException e2) {
            f5004y.log(Level.FINE, "Unable to apply census stats", (Throwable) e2);
            declaredMethod = null;
        }
        f5003E = declaredMethod;
    }

    public fg2(String str, kl5 kl5Var, r55 r55Var) {
        mr2 mr2Var;
        kd1 kd1Var = f5000B;
        this.f5006a = kd1Var;
        this.f5007b = kd1Var;
        this.f5008c = new ArrayList();
        Logger logger = mr2.f10750d;
        synchronized (mr2.class) {
            try {
                if (mr2.f10751e == null) {
                    ArrayList arrayList = new ArrayList();
                    try {
                        boolean z = sn0.f15594a;
                        arrayList.add(sn0.class);
                    } catch (ClassNotFoundException e) {
                        mr2.f10750d.log(Level.FINE, "Unable to find DNS NameResolver", (Throwable) e);
                    }
                    List<lr2> listM11705t = ym4.m11705t(lr2.class, Collections.unmodifiableList(arrayList), lr2.class.getClassLoader(), new xp0(22));
                    if (listM11705t.isEmpty()) {
                        mr2.f10750d.warning("No NameResolverProviders found via ServiceLoader, including for DNS. This is probably due to a broken build. If using ProGuard, check your configuration");
                    }
                    mr2.f10751e = new mr2();
                    for (lr2 lr2Var : listM11705t) {
                        mr2.f10750d.fine("Service loader found " + lr2Var);
                        mr2 mr2Var2 = mr2.f10751e;
                        synchronized (mr2Var2) {
                            lr2Var.getClass();
                            mr2Var2.f10753b.add(lr2Var);
                        }
                    }
                    mr2.f10751e.m7548a();
                }
                mr2Var = mr2.f10751e;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f5009d = mr2Var;
        this.f5010e = new ArrayList();
        this.f5012g = "pick_first";
        this.f5013h = f5001C;
        this.f5014i = f5002D;
        this.f5015j = f5005z;
        this.f5016k = 5;
        this.f5017l = 5;
        this.f5018m = 16777216L;
        this.f5019n = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        this.f5020o = true;
        this.f5021p = py1.f13756e;
        this.f5022q = true;
        this.f5023r = true;
        this.f5024s = true;
        this.f5025t = true;
        this.f5026u = true;
        this.f5027v = true;
        jd1.m6448t(str, "target");
        this.f5011f = str;
        this.f5028w = kl5Var;
        this.f5029x = r55Var;
    }

    @Override // p000.pf2
    /* JADX INFO: renamed from: a */
    public final of2 mo3612a() {
        SSLSocketFactory sSLSocketFactory;
        Method method;
        e23 e23Var = (e23) this.f5028w.f9339b;
        boolean z = e23Var.f4043h != Long.MAX_VALUE;
        kd1 kd1Var = e23Var.f4038c;
        kd1 kd1Var2 = e23Var.f4039d;
        int iM1357C = ba0.m1357C(e23Var.f4042g);
        if (iM1357C == 0) {
            try {
                if (e23Var.f4040e == null) {
                    e23Var.f4040e = SSLContext.getInstance(Profile.DEFAULT_PROFILE_NAME, ub3.f16875d.f16876a).getSocketFactory();
                }
                sSLSocketFactory = e23Var.f4040e;
            } catch (GeneralSecurityException e) {
                xh2.m11308n("TLS Provider failure", e);
                return null;
            }
        } else {
            if (iM1357C != 1) {
                gu0.m4315f("Unknown negotiation type: ".concat(n32.m7646v(e23Var.f4042g)));
                return null;
            }
            sSLSocketFactory = null;
        }
        d23 d23Var = new d23(kd1Var, kd1Var2, sSLSocketFactory, e23Var.f4041f, e23Var.f4046k, z, e23Var.f4043h, e23Var.f4044i, e23Var.f4045j, e23Var.f4047l, e23Var.f4037b);
        jc4 jc4Var = new jc4(15);
        kd1 kd1Var3 = new kd1(kf1.f9173p, 20);
        if1 if1Var = kf1.f9175r;
        ArrayList arrayList = new ArrayList(this.f5008c);
        synchronized (jd1.class) {
        }
        if (this.f5023r && (method = f5003E) != null) {
            try {
                if (method.invoke(null, Boolean.valueOf(this.f5024s), Boolean.valueOf(this.f5025t), Boolean.FALSE, Boolean.valueOf(this.f5026u)) != null) {
                    throw new ClassCastException();
                }
            } catch (IllegalAccessException e2) {
                f5004y.log(Level.FINE, "Unable to apply census stats", (Throwable) e2);
            } catch (InvocationTargetException e3) {
                f5004y.log(Level.FINE, "Unable to apply census stats", (Throwable) e3);
            }
        }
        if (this.f5027v) {
            try {
                if (Class.forName("io.grpc.census.InternalCensusTracingAccessor").getDeclaredMethod("getClientInterceptor", null).invoke(null, null) != null) {
                    throw new ClassCastException();
                }
            } catch (ClassNotFoundException e4) {
                f5004y.log(Level.FINE, "Unable to apply census stats", (Throwable) e4);
            } catch (IllegalAccessException e5) {
                f5004y.log(Level.FINE, "Unable to apply census stats", (Throwable) e5);
            } catch (NoSuchMethodException e6) {
                f5004y.log(Level.FINE, "Unable to apply census stats", (Throwable) e6);
            } catch (InvocationTargetException e7) {
                f5004y.log(Level.FINE, "Unable to apply census stats", (Throwable) e7);
            }
        }
        return new hg2(new eg2(this, d23Var, jc4Var, kd1Var3, if1Var, arrayList));
    }
}
