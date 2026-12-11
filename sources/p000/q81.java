package p000;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class q81 implements xf1, pt3, ts4 {

    /* JADX INFO: renamed from: a */
    public final t61 f13962a;

    /* JADX INFO: renamed from: b */
    public final ss4 f13963b;

    /* JADX INFO: renamed from: c */
    public final k61 f13964c;

    /* JADX INFO: renamed from: d */
    public i72 f13965d = null;

    /* JADX INFO: renamed from: e */
    public mt3 f13966e = null;

    public q81(t61 t61Var, ss4 ss4Var, k61 k61Var) {
        this.f13962a = t61Var;
        this.f13963b = ss4Var;
        this.f13964c = k61Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m9159a(u62 u62Var) {
        this.f13965d.m4832e(u62Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m9160b() {
        if (this.f13965d == null) {
            this.f13965d = new i72(this);
            mt3.Companion.getClass();
            mt3 mt3VarM7303a = lt3.m7303a(this);
            this.f13966e = mt3VarM7303a;
            mt3VarM7303a.f10794a.m8650a();
            this.f13964c.run();
        }
    }

    @Override // p000.xf1
    public final qd0 getDefaultViewModelCreationExtras() {
        Application application;
        t61 t61Var = this.f13962a;
        Context applicationContext = t61Var.requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        vq2 vq2Var = new vq2(0);
        LinkedHashMap linkedHashMap = vq2Var.f14082a;
        if (application != null) {
            linkedHashMap.put(ls4.f10159d, application);
        }
        linkedHashMap.put(gk5.f5978d, t61Var);
        linkedHashMap.put(gk5.f5979e, this);
        if (t61Var.getArguments() != null) {
            linkedHashMap.put(gk5.f5980f, t61Var.getArguments());
        }
        return vq2Var;
    }

    @Override // p000.f72
    public final w62 getLifecycle() {
        m9160b();
        return this.f13965d;
    }

    @Override // p000.pt3
    public final kt3 getSavedStateRegistry() {
        m9160b();
        return this.f13966e.f10795b;
    }

    @Override // p000.ts4
    public final ss4 getViewModelStore() {
        m9160b();
        return this.f13963b;
    }
}
