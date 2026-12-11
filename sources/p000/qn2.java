package p000;

import android.content.Context;
import androidx.window.extensions.core.util.function.Consumer;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class qn2 implements n70, Consumer {

    /* JADX INFO: renamed from: a */
    public final Context f14259a;

    /* JADX INFO: renamed from: c */
    public lw4 f14261c;

    /* JADX INFO: renamed from: b */
    public final ReentrantLock f14260b = new ReentrantLock();

    /* JADX INFO: renamed from: d */
    public final LinkedHashSet f14262d = new LinkedHashSet();

    public qn2(Context context) {
        this.f14259a = context;
    }

    @Override // p000.n70
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final void accept(WindowLayoutInfo windowLayoutInfo) {
        windowLayoutInfo.getClass();
        ReentrantLock reentrantLock = this.f14260b;
        reentrantLock.lock();
        try {
            this.f14261c = nv0.m7873c(this.f14259a, windowLayoutInfo);
            Iterator it = this.f14262d.iterator();
            while (it.hasNext()) {
                ((n70) it.next()).accept(this.f14261c);
            }
            Unit unit = Unit.INSTANCE;
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m9306b(y41 y41Var) {
        ReentrantLock reentrantLock = this.f14260b;
        reentrantLock.lock();
        try {
            lw4 lw4Var = this.f14261c;
            if (lw4Var != null) {
                y41Var.accept(lw4Var);
            }
            this.f14262d.add(y41Var);
        } finally {
            reentrantLock.unlock();
        }
    }
}
