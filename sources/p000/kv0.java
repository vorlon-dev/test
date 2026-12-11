package p000;

import android.app.Activity;
import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class kv0 implements av4 {

    /* JADX INFO: renamed from: a */
    public final WindowLayoutComponent f9473a;

    /* JADX INFO: renamed from: b */
    public final q70 f9474b;

    /* JADX INFO: renamed from: c */
    public final ReentrantLock f9475c = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f9476d = new LinkedHashMap();

    /* JADX INFO: renamed from: e */
    public final LinkedHashMap f9477e = new LinkedHashMap();

    /* JADX INFO: renamed from: f */
    public final LinkedHashMap f9478f = new LinkedHashMap();

    public kv0(WindowLayoutComponent windowLayoutComponent, q70 q70Var) {
        this.f9473a = windowLayoutComponent;
        this.f9474b = q70Var;
    }

    @Override // p000.av4
    /* JADX INFO: renamed from: a */
    public final void mo1261a(Context context, ExecutorC2605od executorC2605od, y41 y41Var) {
        Unit unit;
        LinkedHashMap linkedHashMap = this.f9476d;
        ReentrantLock reentrantLock = this.f9475c;
        reentrantLock.lock();
        try {
            qn2 qn2Var = (qn2) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f9477e;
            if (qn2Var != null) {
                qn2Var.m9306b(y41Var);
                linkedHashMap2.put(y41Var, context);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                qn2 qn2Var2 = new qn2(context);
                linkedHashMap.put(context, qn2Var2);
                linkedHashMap2.put(y41Var, context);
                qn2Var2.m9306b(y41Var);
                if (!(context instanceof Activity)) {
                    qn2Var2.accept(new WindowLayoutInfo(mr0.f10746a));
                    return;
                } else {
                    this.f9478f.put(qn2Var2, this.f9474b.m9099a(this.f9473a, fm3.m3701a(WindowLayoutInfo.class), (Activity) context, new jv0(1, qn2Var2, qn2.class, "accept", "accept(Landroidx/window/extensions/layout/WindowLayoutInfo;)V", 0)));
                }
            }
            Unit unit2 = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p000.av4
    /* JADX INFO: renamed from: b */
    public final void mo1262b(y41 y41Var) {
        LinkedHashMap linkedHashMap = this.f9476d;
        LinkedHashMap linkedHashMap2 = this.f9477e;
        ReentrantLock reentrantLock = this.f9475c;
        reentrantLock.lock();
        try {
            Context context = (Context) linkedHashMap2.get(y41Var);
            if (context == null) {
                reentrantLock.unlock();
                return;
            }
            qn2 qn2Var = (qn2) linkedHashMap.get(context);
            if (qn2Var == null) {
                reentrantLock.unlock();
                return;
            }
            LinkedHashSet linkedHashSet = qn2Var.f14262d;
            ReentrantLock reentrantLock2 = qn2Var.f14260b;
            reentrantLock2.lock();
            try {
                linkedHashSet.remove(y41Var);
                reentrantLock2.unlock();
                linkedHashMap2.remove(y41Var);
                if (linkedHashSet.isEmpty()) {
                    linkedHashMap.remove(context);
                    p70 p70Var = (p70) this.f9478f.remove(qn2Var);
                    if (p70Var != null) {
                        p70Var.f13195a.invoke(p70Var.f13196b, p70Var.f13197c);
                    }
                }
                Unit unit = Unit.INSTANCE;
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock2.unlock();
                throw th;
            }
        } catch (Throwable th2) {
            reentrantLock.unlock();
            throw th2;
        }
    }
}
