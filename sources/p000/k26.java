package p000;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.logging.Level;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class k26 implements x94 {

    /* JADX INFO: renamed from: a */
    public final String f8918a;

    /* JADX INFO: renamed from: b */
    public final a70 f8919b;

    /* JADX INFO: renamed from: c */
    public volatile int f8920c = -1;

    /* JADX INFO: renamed from: d */
    public C2658pf f8921d;

    public k26(String str, a70 a70Var) {
        this.f8918a = str;
        this.f8919b = a70Var;
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo3286a();

    /* JADX INFO: renamed from: b */
    public abstract Object mo3287b(String str);

    /* JADX INFO: renamed from: c */
    public abstract Object mo3288c(Object obj);

    /* JADX INFO: renamed from: d */
    public abstract Object mo3289d();

    /* JADX INFO: renamed from: e */
    public abstract void mo3290e(Object obj);

    /* JADX WARN: Code duplicated, block: B:48:0x00ee  */
    @Override // p000.x94
    public final Object get() {
        z36 z36VarM188c;
        Object objMo3286a;
        w24 w24Var;
        ay5 ay5Var;
        if (w95.f18177h == null) {
            Object obj = ay5.f1212j;
            w95.f18177h = new ow3(2);
        }
        Context context = (Context) ay5.f1213k.get();
        Object objMo3288c = null;
        if (context == null) {
            synchronized (w95.f18175f) {
            }
            C0522cg.m1953m("Must call PhenotypeContext.setContext() first");
            return null;
        }
        ay5 ay5Var2 = ay5.f1214l;
        if (ay5Var2 == null) {
            Context applicationContext = context.getApplicationContext();
            try {
                applicationContext.getClass();
                Context applicationContext2 = applicationContext.getApplicationContext();
                applicationContext2.getClass();
                Class<?> cls = applicationContext2.getClass();
                new StringBuilder(String.valueOf(cls).length() + 72);
                cls.toString();
                throw new IllegalStateException("Given application context does not implement GeneratedComponentManager: ".concat(String.valueOf(cls)));
            } catch (IllegalStateException unused) {
                synchronized (ay5.f1212j) {
                    try {
                        if (ay5.f1214l != null) {
                            ay5Var = ay5.f1214l;
                        } else {
                            ay5Var = (ay5) new dy5(applicationContext, 0).get();
                            ay5.f1214l = ay5Var;
                            g36.m4014E(Level.CONFIG, ay5Var.m1297a(), null, "Application doesn't implement PhenotypeApplication interface, falling back to globally set context. See go/phenotype-flag#process-stable-init for more info.", new Object[0]);
                        }
                        ay5Var2 = ay5Var;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        int i = this.f8920c;
        if (i == -1 || i < this.f8921d.f13396a.get()) {
            synchronized (this) {
                try {
                    int i2 = this.f8920c;
                    if (i2 == -1) {
                        ay5.m1296b();
                        ay5Var2.getClass();
                        z36VarM188c = this.f8919b.m188c(ay5Var2);
                        this.f8921d = z36VarM188c.f20287g;
                    } else {
                        z36VarM188c = null;
                    }
                    int i3 = this.f8921d.f13396a.get();
                    if (i2 < i3) {
                        ay5.m1296b();
                        ay5Var2.getClass();
                        t63 t63VarM10780u = vx5.m10780u(ay5Var2.f1217b);
                        if (t63VarM10780u.mo4754b()) {
                            tx5 tx5Var = (tx5) t63VarM10780u.mo4753a();
                            Uri uriM11136a = wx5.m11136a();
                            String str = this.f8918a;
                            if (uriM11136a != null) {
                                w24Var = (w24) tx5Var.f16579a.get(uriM11136a.toString());
                            } else {
                                tx5Var.getClass();
                                w24Var = null;
                            }
                            String str2 = w24Var == null ? null : (String) w24Var.get(str);
                            if (str2 == null) {
                                objMo3286a = null;
                            } else {
                                try {
                                    objMo3286a = mo3287b(str2);
                                } catch (IOException | IllegalArgumentException e) {
                                    Log.e("FilePhenotypeFlags", "Invalid Phenotype flag value for flag ".concat(this.f8918a), e);
                                    objMo3286a = null;
                                }
                            }
                        } else {
                            objMo3286a = null;
                        }
                        if (z36VarM188c == null) {
                            z36VarM188c = this.f8919b.m188c(ay5Var2);
                        }
                        String str3 = z36VarM188c.f20283c;
                        if (Build.VERSION.SDK_INT >= 26 && !ay5Var2.f1217b.getPackageName().equals("com.android.vending") && !str3.startsWith("com.google.android.gms.measurement#")) {
                            ListenableFuture listenableFutureM9607i = ay5Var2.m1297a().m9607i(new xx5(7, ay5Var2, str3));
                            listenableFutureM9607i.mo2193a(new k35(listenableFutureM9607i, 10), vm0.f17763a);
                        }
                        Object obj2 = ((zm3) z36VarM188c.m11878a().f13041d).get(this.f8918a);
                        if (obj2 != null) {
                            try {
                                objMo3288c = mo3288c(obj2);
                            } catch (IOException | ClassCastException e2) {
                                Log.e("FilePhenotypeFlags", "Invalid Phenotype flag value for flag ".concat(this.f8918a), e2);
                            }
                        }
                        if (true != t63VarM10780u.mo4754b()) {
                            objMo3286a = objMo3288c;
                        }
                        if (objMo3286a == null) {
                            objMo3286a = mo3286a();
                        }
                        if (objMo3286a != null) {
                            mo3290e(objMo3286a);
                            this.f8920c = i3;
                        }
                    } else {
                        objMo3286a = mo3289d();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } else {
            objMo3286a = mo3289d();
        }
        objMo3286a.getClass();
        return objMo3286a;
    }
}
