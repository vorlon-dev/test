package p000;

import android.content.Context;
import java.util.LinkedHashSet;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g70 {

    /* JADX INFO: renamed from: a */
    public final jf4 f5667a;

    /* JADX INFO: renamed from: b */
    public final Context f5668b;

    /* JADX INFO: renamed from: c */
    public final Object f5669c;

    /* JADX INFO: renamed from: d */
    public final LinkedHashSet f5670d;

    /* JADX INFO: renamed from: e */
    public Object f5671e;

    public g70(Context context, jf4 jf4Var) {
        this.f5667a = jf4Var;
        Context applicationContext = context.getApplicationContext();
        applicationContext.getClass();
        this.f5668b = applicationContext;
        this.f5669c = new Object();
        this.f5670d = new LinkedHashSet();
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo4059a();

    /* JADX INFO: renamed from: b */
    public final void m4060b(f70 f70Var) {
        f70Var.getClass();
        synchronized (this.f5669c) {
            try {
                if (this.f5670d.remove(f70Var) && this.f5670d.isEmpty()) {
                    mo4063e();
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m4061c(Object obj) {
        synchronized (this.f5669c) {
            Object obj2 = this.f5671e;
            if (obj2 == null || !obj2.equals(obj)) {
                this.f5671e = obj;
                ((rf1) this.f5667a.f8405d).execute(new RunnableC2780s6(15, h10.m4386b1(this.f5670d), this));
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo4062d();

    /* JADX INFO: renamed from: e */
    public abstract void mo4063e();
}
