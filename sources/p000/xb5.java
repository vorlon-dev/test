package p000;

import android.app.Activity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.C0618a;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xb5 {

    /* JADX INFO: renamed from: a */
    public final int f18861a;

    /* JADX INFO: renamed from: c */
    public C0618a f18863c;

    /* JADX INFO: renamed from: d */
    public m21 f18864d;

    /* JADX INFO: renamed from: e */
    public Object f18865e;

    /* JADX INFO: renamed from: f */
    public rj5 f18866f;

    /* JADX INFO: renamed from: g */
    public wx4 f18867g;

    /* JADX INFO: renamed from: i */
    public Executor f18869i;

    /* JADX INFO: renamed from: j */
    public ue5 f18870j;

    /* JADX INFO: renamed from: k */
    public le5 f18871k;

    /* JADX INFO: renamed from: l */
    public od5 f18872l;

    /* JADX INFO: renamed from: m */
    public ff5 f18873m;

    /* JADX INFO: renamed from: n */
    public AbstractC2744rg f18874n;

    /* JADX INFO: renamed from: o */
    public String f18875o;

    /* JADX INFO: renamed from: p */
    public jf4 f18876p;

    /* JADX INFO: renamed from: q */
    public we5 f18877q;

    /* JADX INFO: renamed from: r */
    public pe5 f18878r;

    /* JADX INFO: renamed from: s */
    public tf5 f18879s;

    /* JADX INFO: renamed from: t */
    public boolean f18880t;

    /* JADX INFO: renamed from: b */
    public final m75 f18862b = new m75(this, 1);

    /* JADX INFO: renamed from: h */
    public final ArrayList f18868h = new ArrayList();

    public xb5(int i) {
        this.f18861a = i;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m11238f(xb5 xb5Var) {
        xb5Var.mo1354h();
        lh0.m7231n(xb5Var.f18880t, "no success or failure set on method implementation");
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo1352a();

    /* JADX INFO: renamed from: b */
    public final void m11239b(za3 za3Var, Activity activity, Executor executor, String str) {
        nc5.m7720b(str, this);
        pc5 pc5Var = new pc5(za3Var, str);
        synchronized (this.f18868h) {
            this.f18868h.add(pc5Var);
        }
        if (activity != null) {
            ArrayList arrayList = this.f18868h;
            d72 fragment = y62.getFragment(activity);
            if (((vb5) fragment.mo2917b(vb5.class, "PhoneAuthActivityStopCallback")) == null) {
                new vb5(fragment, arrayList);
            }
        }
        lh0.m7228k(executor);
        this.f18869i = executor;
    }

    /* JADX INFO: renamed from: c */
    public final void m11240c(Status status) {
        this.f18880t = true;
        this.f18867g.m11113D(null, status);
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo1353d(TaskCompletionSource taskCompletionSource, ua5 ua5Var);

    /* JADX INFO: renamed from: e */
    public final void m11241e(C0618a c0618a) {
        lh0.m7229l(c0618a, "firebaseApp cannot be null");
        this.f18863c = c0618a;
    }

    /* JADX INFO: renamed from: g */
    public final void m11242g(rj5 rj5Var) {
        lh0.m7229l(rj5Var, "external failure callback cannot be null");
        this.f18866f = rj5Var;
    }

    /* JADX INFO: renamed from: h */
    public abstract void mo1354h();

    /* JADX INFO: renamed from: i */
    public final void m11243i(Object obj) {
        this.f18880t = true;
        this.f18867g.m11113D(obj, null);
    }
}
