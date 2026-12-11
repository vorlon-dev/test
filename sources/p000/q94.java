package p000;

import java.lang.reflect.Method;
import java.util.Queue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class q94 implements yc2 {

    /* JADX INFO: renamed from: a */
    public final String f14002a;

    /* JADX INFO: renamed from: b */
    public volatile yc2 f14003b;

    /* JADX INFO: renamed from: c */
    public Boolean f14004c;

    /* JADX INFO: renamed from: d */
    public Method f14005d;

    /* JADX INFO: renamed from: e */
    public rt0 f14006e;

    /* JADX INFO: renamed from: f */
    public final Queue f14007f;

    /* JADX INFO: renamed from: v */
    public final boolean f14008v;

    public q94(String str, LinkedBlockingQueue linkedBlockingQueue, boolean z) {
        this.f14002a = str;
        this.f14007f = linkedBlockingQueue;
        this.f14008v = z;
    }

    @Override // p000.yc2
    /* JADX INFO: renamed from: a */
    public final boolean mo4272a() {
        return m9173j().mo4272a();
    }

    @Override // p000.yc2
    /* JADX INFO: renamed from: b */
    public final boolean mo4273b() {
        return m9173j().mo4273b();
    }

    @Override // p000.yc2
    /* JADX INFO: renamed from: c */
    public final boolean mo4274c() {
        return m9173j().mo4274c();
    }

    @Override // p000.yc2
    /* JADX INFO: renamed from: d */
    public final boolean mo4275d() {
        return m9173j().mo4275d();
    }

    @Override // p000.yc2
    /* JADX INFO: renamed from: e */
    public final void mo4276e(String str, Throwable th) {
        m9173j().mo4276e(str, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && q94.class == obj.getClass() && this.f14002a.equals(((q94) obj).f14002a);
    }

    @Override // p000.yc2
    /* JADX INFO: renamed from: f */
    public final boolean mo4277f() {
        return m9173j().mo4277f();
    }

    @Override // p000.yc2
    /* JADX INFO: renamed from: g */
    public final void mo4278g(String str) {
        m9173j().mo4278g(str);
    }

    @Override // p000.yc2
    /* JADX INFO: renamed from: h */
    public final void mo4279h(String str) {
        m9173j().mo4279h(str);
    }

    public final int hashCode() {
        return this.f14002a.hashCode();
    }

    @Override // p000.yc2
    /* JADX INFO: renamed from: i */
    public final boolean mo9172i(int i) {
        return m9173j().mo9172i(i);
    }

    /* JADX INFO: renamed from: j */
    public final yc2 m9173j() {
        if (this.f14003b != null) {
            return this.f14003b;
        }
        if (this.f14008v) {
            return gr2.f6092a;
        }
        if (this.f14006e == null) {
            Queue queue = this.f14007f;
            rt0 rt0Var = new rt0();
            rt0Var.f14996a = this;
            rt0Var.f14997b = queue;
            this.f14006e = rt0Var;
        }
        return this.f14006e;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m9174k() {
        Boolean bool = this.f14004c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            this.f14005d = this.f14003b.getClass().getMethod("log", r94.class);
            this.f14004c = Boolean.TRUE;
        } catch (NoSuchMethodException unused) {
            this.f14004c = Boolean.FALSE;
        }
        return this.f14004c.booleanValue();
    }
}
