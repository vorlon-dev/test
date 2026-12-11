package p000;

import android.os.HandlerThread;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class gh0 implements fh0 {

    /* JADX INFO: renamed from: b */
    public final int f5908b;

    /* JADX INFO: renamed from: c */
    public final int f5909c;

    /* JADX INFO: renamed from: h */
    public boolean f5914h;

    /* JADX INFO: renamed from: d */
    public final LinkedList f5910d = new LinkedList();

    /* JADX INFO: renamed from: e */
    public final HashSet f5911e = new HashSet();

    /* JADX INFO: renamed from: f */
    public final HashSet f5912f = new HashSet();

    /* JADX INFO: renamed from: g */
    public final HashMap f5913g = new HashMap();

    /* JADX INFO: renamed from: a */
    public final String f5907a = "Sqflite";

    public gh0(int i, int i2) {
        this.f5908b = i;
        this.f5909c = i2;
    }

    @Override // p000.fh0
    /* JADX INFO: renamed from: a */
    public final synchronized void mo3614a(dh0 dh0Var) {
        this.f5910d.add(dh0Var);
        Iterator it = new HashSet(this.f5911e).iterator();
        while (it.hasNext()) {
            m4175e((eh0) it.next());
        }
    }

    @Override // p000.fh0
    /* JADX INFO: renamed from: c */
    public final synchronized void mo3616c() {
        try {
            this.f5914h = true;
            for (eh0 eh0Var : this.f5911e) {
                synchronized (eh0Var) {
                    HandlerThread handlerThread = eh0Var.f4401c;
                    if (handlerThread != null) {
                        handlerThread.quit();
                        eh0Var.f4401c = null;
                        eh0Var.f4402d = null;
                    }
                }
            }
            for (eh0 eh0Var2 : this.f5912f) {
                synchronized (eh0Var2) {
                    HandlerThread handlerThread2 = eh0Var2.f4401c;
                    if (handlerThread2 != null) {
                        handlerThread2.quit();
                        eh0Var2.f4401c = null;
                        eh0Var2.f4402d = null;
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized dh0 m4174d(eh0 eh0Var) {
        dh0 dh0Var;
        eh0 eh0Var2;
        try {
            ListIterator listIterator = this.f5910d.listIterator();
            do {
                if (!listIterator.hasNext()) {
                    return null;
                }
                dh0Var = (dh0) listIterator.next();
                eh0Var2 = dh0Var.m3089a() != null ? (eh0) this.f5913g.get(dh0Var.m3089a()) : null;
                if (eh0Var2 == null) {
                    break;
                }
            } while (eh0Var2 != eh0Var);
            listIterator.remove();
            return dh0Var;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m4175e(eh0 eh0Var) {
        try {
            dh0 dh0VarM4174d = m4174d(eh0Var);
            if (dh0VarM4174d != null) {
                this.f5912f.add(eh0Var);
                this.f5911e.remove(eh0Var);
                if (dh0VarM4174d.m3089a() != null) {
                    this.f5913g.put(dh0VarM4174d.m3089a(), eh0Var);
                }
                eh0Var.f4402d.post(new RunnableC2780s6(20, eh0Var, dh0VarM4174d));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // p000.fh0
    public final synchronized void start() {
        for (int i = 0; i < this.f5908b; i++) {
            eh0 eh0Var = new eh0(this.f5907a + i, this.f5909c);
            eh0Var.m3405a(new RunnableC2780s6(21, this, eh0Var));
            this.f5911e.add(eh0Var);
        }
    }
}
