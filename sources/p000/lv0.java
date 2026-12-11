package p000;

import android.content.Context;
import androidx.window.extensions.layout.WindowLayoutComponent;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class lv0 implements av4 {

    /* JADX INFO: renamed from: a */
    public final WindowLayoutComponent f10200a;

    /* JADX INFO: renamed from: b */
    public final ReentrantLock f10201b = new ReentrantLock();

    /* JADX INFO: renamed from: c */
    public final LinkedHashMap f10202c = new LinkedHashMap();

    /* JADX INFO: renamed from: d */
    public final LinkedHashMap f10203d = new LinkedHashMap();

    public lv0(WindowLayoutComponent windowLayoutComponent) {
        this.f10200a = windowLayoutComponent;
    }

    @Override // p000.av4
    /* JADX INFO: renamed from: a */
    public final void mo1261a(Context context, ExecutorC2605od executorC2605od, y41 y41Var) {
        Unit unit;
        LinkedHashMap linkedHashMap = this.f10202c;
        ReentrantLock reentrantLock = this.f10201b;
        reentrantLock.lock();
        try {
            qn2 qn2Var = (qn2) linkedHashMap.get(context);
            LinkedHashMap linkedHashMap2 = this.f10203d;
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
                this.f10200a.addWindowLayoutInfoListener(context, qn2Var2);
            }
            Unit unit2 = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // p000.av4
    /* JADX INFO: renamed from: b */
    public final void mo1262b(y41 y41Var) {
        LinkedHashMap linkedHashMap = this.f10202c;
        LinkedHashMap linkedHashMap2 = this.f10203d;
        ReentrantLock reentrantLock = this.f10201b;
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
                    this.f10200a.removeWindowLayoutInfoListener(qn2Var);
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
