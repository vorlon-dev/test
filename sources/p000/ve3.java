package p000;

import android.content.Context;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class ve3 implements dl3 {

    /* JADX INFO: renamed from: a */
    public final String f17629a;

    /* JADX INFO: renamed from: b */
    public final kl5 f17630b;

    /* JADX INFO: renamed from: c */
    public final n91 f17631c;

    /* JADX INFO: renamed from: d */
    public final qa0 f17632d;

    /* JADX INFO: renamed from: e */
    public final Object f17633e = new Object();

    /* JADX INFO: renamed from: f */
    public volatile ue3 f17634f;

    public ve3(String str, kl5 kl5Var, n91 n91Var, qa0 qa0Var) {
        this.f17629a = str;
        this.f17630b = kl5Var;
        this.f17631c = n91Var;
        this.f17632d = qa0Var;
    }

    @Override // p000.dl3
    public final Object getValue(Object obj, q42 q42Var) {
        ue3 ue3Var;
        Context context = (Context) obj;
        context.getClass();
        q42Var.getClass();
        ue3 ue3Var2 = this.f17634f;
        if (ue3Var2 != null) {
            return ue3Var2;
        }
        synchronized (this.f17633e) {
            try {
                if (this.f17634f == null) {
                    Context applicationContext = context.getApplicationContext();
                    wa0 sn5Var = this.f17630b;
                    n91 n91Var = this.f17631c;
                    applicationContext.getClass();
                    List list = (List) n91Var.invoke(applicationContext);
                    qa0 qa0Var = this.f17632d;
                    is0 is0Var = new is0(6, applicationContext, this);
                    list.getClass();
                    ez0 ez0Var = new ez0(jg1.f8426e, new C2440ky(23), new C2465le(is0Var, 14));
                    if (sn5Var == null) {
                        sn5Var = new sn5(22);
                    }
                    rf0.Companion.getClass();
                    this.f17634f = new ue3(new ue3(new tg0(ez0Var, jd1.m6413S(new C2131iv(list, null, 3)), sn5Var, qa0Var)));
                }
                ue3Var = this.f17634f;
                ue3Var.getClass();
            } catch (Throwable th) {
                throw th;
            }
        }
        return ue3Var;
    }
}
