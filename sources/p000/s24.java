package p000;

import android.app.Activity;
import android.content.Context;
import android.os.IBinder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public final class s24 implements av4 {

    /* JADX INFO: renamed from: c */
    public static volatile s24 f15143c;

    /* JADX INFO: renamed from: a */
    public final bv0 f15145a;

    /* JADX INFO: renamed from: b */
    public final CopyOnWriteArrayList f15146b = new CopyOnWriteArrayList();
    public static final q24 Companion = new q24();

    /* JADX INFO: renamed from: d */
    public static final ReentrantLock f15144d = new ReentrantLock();

    public s24(p24 p24Var) {
        this.f15145a = p24Var;
        if (p24Var != null) {
            p24Var.m8729d(new r55(this, 25));
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p000.av4
    /* JADX INFO: renamed from: a */
    public final void mo1261a(Context context, ExecutorC2605od executorC2605od, y41 y41Var) {
        Object next;
        Unit unit = null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        mr0 mr0Var = mr0.f10746a;
        if (activity != null) {
            ReentrantLock reentrantLock = f15144d;
            reentrantLock.lock();
            try {
                bv0 bv0Var = this.f15145a;
                if (bv0Var == null) {
                    y41Var.accept(new lw4(mr0Var));
                    reentrantLock.unlock();
                    return;
                }
                CopyOnWriteArrayList copyOnWriteArrayList = this.f15146b;
                boolean z = false;
                if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                    Iterator it = copyOnWriteArrayList.iterator();
                    while (it.hasNext()) {
                        if (((r24) it.next()).f14532a.equals(activity)) {
                            z = true;
                            break;
                        }
                    }
                }
                r24 r24Var = new r24(activity, executorC2605od, y41Var);
                copyOnWriteArrayList.add(r24Var);
                if (z) {
                    Iterator it2 = copyOnWriteArrayList.iterator();
                    do {
                        if (!it2.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it2.next();
                    } while (!activity.equals(((r24) next).f14532a));
                    r24 r24Var2 = (r24) next;
                    lw4 lw4Var = r24Var2 != null ? r24Var2.f14534c : null;
                    if (lw4Var != null) {
                        r24Var.f14534c = lw4Var;
                        r24Var.f14533b.accept(lw4Var);
                    }
                } else {
                    p24 p24Var = (p24) bv0Var;
                    p24.Companion.getClass();
                    IBinder iBinderM7946a = o24.m7946a(activity);
                    if (iBinderM7946a != null) {
                        p24Var.m8728c(iBinderM7946a, activity);
                    } else {
                        activity.getWindow().getDecorView().addOnAttachStateChangeListener(new e71(p24Var, activity));
                    }
                }
                Unit unit2 = Unit.INSTANCE;
                reentrantLock.unlock();
                unit = Unit.INSTANCE;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        if (unit == null) {
            y41Var.accept(new lw4(mr0Var));
        }
    }

    @Override // p000.av4
    /* JADX INFO: renamed from: b */
    public final void mo1262b(y41 y41Var) {
        synchronized (f15144d) {
            try {
                if (this.f15145a == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                for (r24 r24Var : this.f15146b) {
                    if (r24Var.f14533b == y41Var) {
                        arrayList.add(r24Var);
                    }
                }
                this.f15146b.removeAll(arrayList);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Activity activity = ((r24) it.next()).f14532a;
                    CopyOnWriteArrayList copyOnWriteArrayList = this.f15146b;
                    if (copyOnWriteArrayList == null || !copyOnWriteArrayList.isEmpty()) {
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                if (((r24) it2.next()).f14532a.equals(activity)) {
                                }
                            }
                        }
                    }
                    bv0 bv0Var = this.f15145a;
                    if (bv0Var != null) {
                        ((p24) bv0Var).m8727b(activity);
                    }
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
