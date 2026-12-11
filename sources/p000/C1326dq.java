package p000;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Unit;

/* JADX INFO: renamed from: dq */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1326dq implements gn0 {

    /* JADX INFO: renamed from: a */
    public final bb1 f3853a;

    /* JADX INFO: renamed from: b */
    public final s80 f3854b;

    /* JADX INFO: renamed from: c */
    public final s80 f3855c;

    /* JADX INFO: renamed from: d */
    public final s80 f3856d;

    /* JADX INFO: renamed from: e */
    public final s80 f3857e;

    /* JADX INFO: renamed from: f */
    public final List f3858f;

    /* JADX INFO: renamed from: g */
    public final List f3859g;

    /* JADX INFO: renamed from: dq$a */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class a extends oa1 implements n91 {
        public a(Object obj) {
            super(1, obj, C1282cq.class, "request", "request(Lcom/onesignal/common/threading/GateDispatcher;)V", 0);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            bb1 bb1Var = (bb1) obj;
            bb1Var.getClass();
            C1282cq c1282cq = (C1282cq) this.receiver;
            c1282cq.getClass();
            c1282cq.f3205a.add(bb1Var);
            c1282cq.m2759a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: dq$b */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class b extends oa1 implements n91 {
        public b(Object obj) {
            super(1, obj, C1282cq.class, "request", "request(Lcom/onesignal/common/threading/GateDispatcher;)V", 0);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            bb1 bb1Var = (bb1) obj;
            bb1Var.getClass();
            C1282cq c1282cq = (C1282cq) this.receiver;
            c1282cq.getClass();
            c1282cq.f3205a.add(bb1Var);
            c1282cq.m2759a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: dq$c */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class c extends oa1 implements n91 {
        public c(Object obj) {
            super(1, obj, C1282cq.class, "request", "request(Lcom/onesignal/common/threading/GateDispatcher;)V", 0);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            bb1 bb1Var = (bb1) obj;
            bb1Var.getClass();
            C1282cq c1282cq = (C1282cq) this.receiver;
            c1282cq.getClass();
            c1282cq.f3205a.add(bb1Var);
            c1282cq.m2759a();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: dq$d */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public /* synthetic */ class d extends oa1 implements n91 {
        public d(Object obj) {
            super(1, obj, C1282cq.class, "request", "request(Lcom/onesignal/common/threading/GateDispatcher;)V", 0);
        }

        @Override // p000.n91
        public final Object invoke(Object obj) {
            bb1 bb1Var = (bb1) obj;
            bb1Var.getClass();
            C1282cq c1282cq = (C1282cq) this.receiver;
            c1282cq.getClass();
            c1282cq.f3205a.add(bb1Var);
            c1282cq.m2759a();
            return Unit.INSTANCE;
        }
    }

    public C1326dq() {
        C1282cq c1282cq = new C1282cq();
        bb1 bb1Var = new bb1(q52.IO, new c(c1282cq));
        bb1 bb1Var2 = new bb1(q52.DEFAULT, new a(c1282cq));
        bb1 bb1Var3 = new bb1(q52.SERIAL_IO, new d(c1282cq));
        bb1 bb1Var4 = new bb1(q52.INGRESS, new b(c1282cq));
        this.f3853a = bb1Var;
        s80 s80VarM10266a = u30.m10266a(rl5.m9600t(lh0.m7221a(), bb1Var));
        this.f3854b = s80VarM10266a;
        s80 s80VarM10266a2 = u30.m10266a(rl5.m9600t(lh0.m7221a(), bb1Var2));
        this.f3855c = s80VarM10266a2;
        s80 s80VarM10266a3 = u30.m10266a(rl5.m9600t(lh0.m7221a(), bb1Var3));
        this.f3856d = s80VarM10266a3;
        s80 s80VarM10266a4 = u30.m10266a(rl5.m9600t(lh0.m7221a(), bb1Var4));
        this.f3857e = s80VarM10266a4;
        this.f3858f = i10.m4763p0(bb1Var4, bb1Var, bb1Var2, bb1Var3);
        this.f3859g = i10.m4763p0(s80VarM10266a4, s80VarM10266a, s80VarM10266a2, s80VarM10266a3);
    }

    @Override // p000.gn0
    /* JADX INFO: renamed from: a */
    public final qa0 mo3145a() {
        return this.f3855c;
    }

    @Override // p000.gn0
    /* JADX INFO: renamed from: b */
    public final qa0 mo3146b() {
        return this.f3854b;
    }

    @Override // p000.gn0
    /* JADX INFO: renamed from: c */
    public final fn0 mo3147c() {
        return this.f3853a;
    }

    @Override // p000.gn0
    /* JADX INFO: renamed from: d */
    public final qa0 mo3148d() {
        return this.f3857e;
    }

    @Override // p000.gn0
    /* JADX INFO: renamed from: e */
    public final qa0 mo3149e() {
        return this.f3856d;
    }

    @Override // p000.gn0
    /* JADX INFO: renamed from: f */
    public final void mo3150f() {
        boolean z;
        for (bb1 bb1Var : this.f3858f) {
            synchronized (bb1Var.f1423d) {
                if (bb1Var.f1425f == r52.COLD) {
                    bb1Var.f1425f = r52.STARTING;
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                bb1Var.f1422c.invoke(bb1Var);
            }
        }
    }

    @Override // p000.gn0
    public final void shutdown() {
        ThreadPoolExecutor threadPoolExecutor;
        Iterator it = this.f3859g.iterator();
        while (it.hasNext()) {
            u30.m10284j((qa0) it.next(), null);
        }
        for (bb1 bb1Var : this.f3858f) {
            synchronized (bb1Var.f1423d) {
                r52 r52Var = bb1Var.f1425f;
                r52 r52Var2 = r52.CLOSED;
                if (r52Var != r52Var2) {
                    bb1Var.f1425f = r52Var2;
                    List<c93> listM4386b1 = h10.m4386b1(bb1Var.f1424e);
                    bb1Var.f1424e.clear();
                    s52 s52Var = bb1Var.f1426v;
                    bb1Var.f1426v = null;
                    bb1Var.f1427w = null;
                    Unit unit = Unit.INSTANCE;
                    for (c93 c93Var : listM4386b1) {
                        bb1.m1392Q((fa0) c93Var.f2126a, (Runnable) c93Var.f2127b, "OneSignal dispatcher generation was reset");
                    }
                    if (s52Var != null && (threadPoolExecutor = s52Var.f15202b) != null) {
                        threadPoolExecutor.shutdownNow();
                    }
                }
            }
        }
    }
}
