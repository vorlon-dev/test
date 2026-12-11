package p000;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class w12 implements dw1 {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f18012b = AtomicIntegerFieldUpdater.newUpdater(w12.class, "_isCompleting$volatile");

    /* JADX INFO: renamed from: c */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f18013c = AtomicReferenceFieldUpdater.newUpdater(w12.class, Object.class, "_rootCause$volatile");

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f18014d = AtomicReferenceFieldUpdater.newUpdater(w12.class, Object.class, "_exceptionsHolder$volatile");
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;

    /* JADX INFO: renamed from: a */
    public final eu2 f18015a;

    public w12(eu2 eu2Var, Throwable th) {
        this.f18015a = eu2Var;
        this._rootCause$volatile = th;
    }

    @Override // p000.dw1
    /* JADX INFO: renamed from: a */
    public final eu2 mo2801a() {
        return this.f18015a;
    }

    /* JADX INFO: renamed from: b */
    public final void m10812b(Throwable th) {
        Throwable thM10813c = m10813c();
        if (thM10813c == null) {
            f18013c.set(this, th);
            return;
        }
        if (th == thM10813c) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18014d;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            atomicReferenceFieldUpdater.set(this, th);
            return;
        }
        if (!(obj instanceof Throwable)) {
            if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th);
                return;
            } else {
                ff0.m3611f(obj, "State is ");
                return;
            }
        }
        if (th == obj) {
            return;
        }
        ArrayList arrayList = new ArrayList(4);
        arrayList.add(obj);
        arrayList.add(th);
        atomicReferenceFieldUpdater.set(this, arrayList);
    }

    /* JADX INFO: renamed from: c */
    public final Throwable m10813c() {
        return (Throwable) f18013c.get(this);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m10814d() {
        return m10813c() != null;
    }

    /* JADX INFO: renamed from: e */
    public final ArrayList m10815e(Throwable th) {
        ArrayList arrayList;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f18014d;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            arrayList = new ArrayList(4);
        } else if (obj instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(obj);
            arrayList = arrayList2;
        } else {
            if (!(obj instanceof ArrayList)) {
                ff0.m3611f(obj, "State is ");
                return null;
            }
            arrayList = (ArrayList) obj;
        }
        Throwable thM10813c = m10813c();
        if (thM10813c != null) {
            arrayList.add(0, thM10813c);
        }
        if (th != null && !th.equals(thM10813c)) {
            arrayList.add(th);
        }
        atomicReferenceFieldUpdater.set(this, AbstractC3062yw.f20061k);
        return arrayList;
    }

    @Override // p000.dw1
    public final boolean isActive() {
        return m10813c() == null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Finishing[cancelling=");
        sb.append(m10814d());
        sb.append(", completing=");
        sb.append(f18012b.get(this) == 1);
        sb.append(", rootCause=");
        sb.append(m10813c());
        sb.append(", exceptions=");
        sb.append(f18014d.get(this));
        sb.append(", list=");
        sb.append(this.f18015a);
        sb.append(']');
        return sb.toString();
    }
}
