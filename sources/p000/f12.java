package p000;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface f12 extends da0 {
    InterfaceC2721qy attachChild(InterfaceC2813sy interfaceC2813sy);

    void cancel(CancellationException cancellationException);

    CancellationException getCancellationException();

    qw3 getChildren();

    on0 invokeOnCompletion(n91 n91Var);

    on0 invokeOnCompletion(boolean z, boolean z2, n91 n91Var);

    boolean isActive();

    boolean isCancelled();

    boolean isCompleted();

    Object join(Continuation continuation);

    boolean start();
}
