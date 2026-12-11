package p000;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes.dex */
public abstract class u23 {
    private final CopyOnWriteArrayList<InterfaceC2762rv> cancellables = new CopyOnWriteArrayList<>();
    private l91 enabledChangedCallback;
    private boolean isEnabled;

    public u23(boolean z) {
        this.isEnabled = z;
    }

    public final void addCancellable(InterfaceC2762rv interfaceC2762rv) {
        interfaceC2762rv.getClass();
        this.cancellables.add(interfaceC2762rv);
    }

    public final l91 getEnabledChangedCallback$activity_release() {
        return this.enabledChangedCallback;
    }

    public abstract void handleOnBackPressed();

    public void handleOnBackProgressed(C2751rm c2751rm) {
        c2751rm.getClass();
    }

    public void handleOnBackStarted(C2751rm c2751rm) {
        c2751rm.getClass();
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    public final void remove() {
        Iterator<T> it = this.cancellables.iterator();
        while (it.hasNext()) {
            ((InterfaceC2762rv) it.next()).cancel();
        }
    }

    public final void removeCancellable(InterfaceC2762rv interfaceC2762rv) {
        interfaceC2762rv.getClass();
        this.cancellables.remove(interfaceC2762rv);
    }

    public final void setEnabled(boolean z) {
        this.isEnabled = z;
        l91 l91Var = this.enabledChangedCallback;
        if (l91Var != null) {
            l91Var.invoke();
        }
    }

    public final void setEnabledChangedCallback$activity_release(l91 l91Var) {
        this.enabledChangedCallback = l91Var;
    }

    public void handleOnBackCancelled() {
    }
}
