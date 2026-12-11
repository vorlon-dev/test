package p000;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface pl3 {
    /* JADX INFO: renamed from: b */
    Object mo7874b();

    void cancel(CancellationException cancellationException);

    C2930vs iterator();

    Object receive(Continuation continuation);
}
