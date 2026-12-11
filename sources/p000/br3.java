package p000;

import android.database.Cursor;
import android.os.Looper;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class br3 {
    public static final ar3 Companion = new ar3();

    /* JADX INFO: renamed from: a */
    public volatile a91 f1688a;

    /* JADX INFO: renamed from: b */
    public Executor f1689b;

    /* JADX INFO: renamed from: c */
    public ma4 f1690c;

    /* JADX INFO: renamed from: e */
    public boolean f1692e;

    /* JADX INFO: renamed from: f */
    public List f1693f;

    /* JADX INFO: renamed from: j */
    public final LinkedHashMap f1697j;

    /* JADX INFO: renamed from: d */
    public final e02 f1691d = mo1179d();

    /* JADX INFO: renamed from: g */
    public final LinkedHashMap f1694g = new LinkedHashMap();

    /* JADX INFO: renamed from: h */
    public final ReentrantReadWriteLock f1695h = new ReentrantReadWriteLock();

    /* JADX INFO: renamed from: i */
    public final ThreadLocal f1696i = new ThreadLocal();

    public br3() {
        Collections.synchronizedMap(new LinkedHashMap()).getClass();
        this.f1697j = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: n */
    public static Object m1613n(Class cls, ma4 ma4Var) {
        if (cls.isInstance(ma4Var)) {
            return ma4Var;
        }
        if (ma4Var instanceof jl0) {
            return m1613n(cls, ((jl0) ma4Var).m6543b());
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m1614a() {
        if (!this.f1692e && Looper.getMainLooper().getThread() == Thread.currentThread()) {
            C0522cg.m1953m("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m1615b() {
        if (m1617g().getWritableDatabase().m226Q() || this.f1696i.get() == null) {
            return;
        }
        C0522cg.m1953m("Cannot access database on a different coroutine context inherited from a suspending transaction.");
    }

    /* JADX INFO: renamed from: c */
    public final void m1616c() {
        m1614a();
        m1614a();
        a91 writableDatabase = m1617g().getWritableDatabase();
        this.f1691d.m3266c(writableDatabase);
        if (writableDatabase.m227S()) {
            writableDatabase.m231i();
        } else {
            writableDatabase.m230b();
        }
    }

    /* JADX INFO: renamed from: d */
    public abstract e02 mo1179d();

    /* JADX INFO: renamed from: e */
    public abstract ma4 mo1180e(ah0 ah0Var);

    /* JADX INFO: renamed from: f */
    public List mo1181f(Map map) {
        map.getClass();
        return mr0.f10746a;
    }

    /* JADX INFO: renamed from: g */
    public final ma4 m1617g() {
        ma4 ma4Var = this.f1690c;
        if (ma4Var != null) {
            return ma4Var;
        }
        nz1.m7896L("internalOpenHelper");
        throw null;
    }

    /* JADX INFO: renamed from: h */
    public Set mo1182h() {
        return pr0.f13592a;
    }

    /* JADX INFO: renamed from: i */
    public Map mo1183i() {
        return nr0.f11321a;
    }

    /* JADX INFO: renamed from: j */
    public final void m1618j() {
        m1617g().getWritableDatabase().m233p();
        if (m1617g().getWritableDatabase().m226Q()) {
            return;
        }
        e02 e02Var = this.f1691d;
        if (e02Var.f4002e.compareAndSet(false, true)) {
            Executor executor = e02Var.f3998a.f1689b;
            if (executor != null) {
                executor.execute(e02Var.f4009l);
            } else {
                nz1.m7896L("internalQueryExecutor");
                throw null;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public final Cursor m1619k(oa4 oa4Var) {
        m1614a();
        m1615b();
        return m1617g().getWritableDatabase().m228T(oa4Var);
    }

    /* JADX INFO: renamed from: l */
    public final Object m1620l(Callable callable) {
        m1616c();
        try {
            Object objCall = callable.call();
            m1621m();
            return objCall;
        } finally {
            m1618j();
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m1621m() {
        m1617g().getWritableDatabase().m229U();
    }
}
