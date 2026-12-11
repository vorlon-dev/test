package p000;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.media3.common.C0104C;
import com.google.android.gms.common.api.Status;
import io.ktor.sse.ServerSentEventKt;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class z45 implements r35 {

    /* JADX INFO: renamed from: a */
    public final Context f20302a;

    /* JADX INFO: renamed from: b */
    public final c35 f20303b;

    /* JADX INFO: renamed from: c */
    public final Looper f20304c;

    /* JADX INFO: renamed from: d */
    public final h35 f20305d;

    /* JADX INFO: renamed from: e */
    public final h35 f20306e;

    /* JADX INFO: renamed from: f */
    public final Map f20307f;

    /* JADX INFO: renamed from: s */
    public final od1 f20309s;

    /* JADX INFO: renamed from: t */
    public Bundle f20310t;

    /* JADX INFO: renamed from: x */
    public final Lock f20314x;

    /* JADX INFO: renamed from: r */
    public final Set f20308r = Collections.newSetFromMap(new WeakHashMap());

    /* JADX INFO: renamed from: u */
    public n60 f20311u = null;

    /* JADX INFO: renamed from: v */
    public n60 f20312v = null;

    /* JADX INFO: renamed from: w */
    public boolean f20313w = false;

    /* JADX INFO: renamed from: y */
    public int f20315y = 0;

    public z45(Context context, c35 c35Var, ReentrantLock reentrantLock, Looper looper, de1 de1Var, C1478ge c1478ge, C1478ge c1478ge2, kz0 kz0Var, p25 p25Var, od1 od1Var, ArrayList arrayList, ArrayList arrayList2, C1478ge c1478ge3, C1478ge c1478ge4) {
        this.f20302a = context;
        this.f20303b = c35Var;
        this.f20314x = reentrantLock;
        this.f20304c = looper;
        this.f20309s = od1Var;
        this.f20305d = new h35(context, c35Var, reentrantLock, looper, de1Var, c1478ge2, null, c1478ge4, null, arrayList2, new kl5(this, 29));
        this.f20306e = new h35(context, c35Var, reentrantLock, looper, de1Var, c1478ge, kz0Var, c1478ge3, p25Var, arrayList, new gr3(this, 28));
        C1478ge c1478ge5 = new C1478ge(0);
        Iterator it = ((C1312de) c1478ge2.keySet()).iterator();
        while (it.hasNext()) {
            c1478ge5.put((C2647p9) it.next(), this.f20305d);
        }
        Iterator it2 = ((C1312de) c1478ge.keySet()).iterator();
        while (it2.hasNext()) {
            c1478ge5.put((C2647p9) it2.next(), this.f20306e);
        }
        this.f20307f = Collections.unmodifiableMap(c1478ge5);
    }

    @Override // p000.r35
    /* JADX INFO: renamed from: a */
    public final void mo4408a() {
        this.f20315y = 2;
        this.f20313w = false;
        this.f20312v = null;
        this.f20311u = null;
        this.f20305d.mo4408a();
        this.f20306e.mo4408a();
    }

    @Override // p000.r35
    /* JADX INFO: renamed from: b */
    public final o55 mo4409b(o55 o55Var) {
        h35 h35Var = (h35) this.f20307f.get(o55Var.f11629m);
        lh0.m7229l(h35Var, "GoogleApiClient is not configured to use the API required for this call.");
        h35 h35Var2 = this.f20306e;
        if (h35Var != h35Var2) {
            h35 h35Var3 = this.f20305d;
            h35Var3.getClass();
            o55Var.m2041h();
            return h35Var3.f6332v.mo3520b(o55Var);
        }
        n60 n60Var = this.f20312v;
        if (n60Var == null || n60Var.f10988b != 4) {
            h35Var2.getClass();
            o55Var.m2041h();
            return h35Var2.f6332v.mo3520b(o55Var);
        }
        od1 od1Var = this.f20309s;
        o55Var.m7963j(new Status(4, null, od1Var == null ? null : PendingIntent.getActivity(this.f20302a, System.identityHashCode(this.f20303b), od1Var.mo7104o(), o45.f11596a | C0104C.BUFFER_FLAG_FIRST_SAMPLE), null));
        return o55Var;
    }

    /* JADX INFO: renamed from: c */
    public final void m11880c() {
        Set set = this.f20308r;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((j55) it.next()).f8201i.release();
        }
        set.clear();
    }

    @Override // p000.r35
    /* JADX INFO: renamed from: d */
    public final void mo4410d(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.append((CharSequence) str).append("authClient").println(ServerSentEventKt.COLON);
        this.f20306e.mo4410d(str.concat("  "), fileDescriptor, printWriter, strArr);
        printWriter.append((CharSequence) str).append("anonClient").println(ServerSentEventKt.COLON);
        this.f20305d.mo4410d(str.concat("  "), fileDescriptor, printWriter, strArr);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0020  */
    @Override // p000.r35
    /* JADX INFO: renamed from: e */
    public final boolean mo4411e(j55 j55Var) {
        this.f20314x.lock();
        try {
            Lock lock = this.f20314x;
            lock.lock();
            try {
                boolean z = true;
                boolean z2 = this.f20315y == 2;
                lock.unlock();
                if (z2 || mo4415i()) {
                    h35 h35Var = this.f20306e;
                    if (h35Var.f6332v instanceof t25) {
                        z = false;
                    } else {
                        this.f20308r.add(j55Var);
                        if (this.f20315y == 0) {
                            this.f20315y = 1;
                        }
                        this.f20312v = null;
                        h35Var.mo4408a();
                    }
                } else {
                    z = false;
                }
                lock = this.f20314x;
                return z;
            } finally {
                lock.unlock();
            }
        } catch (Throwable th) {
            this.f20314x.unlock();
            throw th;
        }
    }

    @Override // p000.r35
    /* JADX INFO: renamed from: f */
    public final void mo4412f() {
        this.f20312v = null;
        this.f20311u = null;
        this.f20315y = 0;
        this.f20305d.mo4412f();
        this.f20306e.mo4412f();
        m11880c();
    }

    @Override // p000.r35
    /* JADX INFO: renamed from: g */
    public final n60 mo4413g() {
        throw new UnsupportedOperationException();
    }

    @Override // p000.r35
    /* JADX INFO: renamed from: h */
    public final void mo4414h() {
        Lock lock = this.f20314x;
        lock.lock();
        try {
            lock.lock();
            try {
                int i = 2;
                boolean z = this.f20315y == 2;
                lock.unlock();
                this.f20306e.mo4412f();
                this.f20312v = new n60(4, null, null);
                if (z) {
                    new pm2(this.f20304c, 1).post(new k35(this, i));
                } else {
                    m11880c();
                }
            } finally {
                lock.unlock();
            }
        } catch (Throwable th) {
            lock.unlock();
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0029  */
    @Override // p000.r35
    /* JADX INFO: renamed from: i */
    public final boolean mo4415i() {
        this.f20314x.lock();
        try {
            boolean z = false;
            if (this.f20305d.f6332v instanceof t25) {
                if (this.f20306e.f6332v instanceof t25) {
                    z = true;
                } else {
                    n60 n60Var = this.f20312v;
                    if ((n60Var != null && n60Var.f10988b == 4) || this.f20315y == 1) {
                        z = true;
                    }
                }
            }
            return z;
        } finally {
            this.f20314x.unlock();
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m11881j() {
        n60 n60Var;
        n60 n60Var2;
        n60 n60Var3;
        n60 n60Var4 = this.f20311u;
        h35 h35Var = this.f20305d;
        if (n60Var4 == null || !n60Var4.m7672j()) {
            n60 n60Var5 = this.f20311u;
            h35 h35Var2 = this.f20306e;
            if (n60Var5 != null && (n60Var2 = this.f20312v) != null && n60Var2.m7672j()) {
                h35Var2.mo4412f();
                n60 n60Var6 = this.f20311u;
                lh0.m7228k(n60Var6);
                m11882k(n60Var6);
                return;
            }
            n60 n60Var7 = this.f20311u;
            if (n60Var7 == null || (n60Var = this.f20312v) == null) {
                return;
            }
            if (h35Var2.f6334x < h35Var.f6334x) {
                n60Var7 = n60Var;
            }
            m11882k(n60Var7);
            return;
        }
        n60 n60Var8 = this.f20312v;
        if ((n60Var8 == null || !n60Var8.m7672j()) && ((n60Var3 = this.f20312v) == null || n60Var3.f10988b != 4)) {
            if (n60Var3 != null) {
                if (this.f20315y == 1) {
                    m11880c();
                    return;
                } else {
                    m11882k(n60Var3);
                    h35Var.mo4412f();
                    return;
                }
            }
            return;
        }
        int i = this.f20315y;
        if (i == 1) {
            m11880c();
        } else if (i != 2) {
            Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
        } else {
            c35 c35Var = this.f20303b;
            lh0.m7228k(c35Var);
            c35Var.mo1823j(this.f20310t);
            m11880c();
        }
        this.f20315y = 0;
    }

    /* JADX INFO: renamed from: k */
    public final void m11882k(n60 n60Var) {
        int i = this.f20315y;
        if (i == 1) {
            m11880c();
        } else if (i != 2) {
            Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
        } else {
            this.f20303b.mo1825n(n60Var);
            m11880c();
        }
        this.f20315y = 0;
    }
}
