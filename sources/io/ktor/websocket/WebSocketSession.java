package io.ktor.websocket;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.fa0;
import p000.nw3;
import p000.pl3;
import p000.qa0;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface WebSocketSession extends qa0 {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class DefaultImpls {
        public static Object send(WebSocketSession webSocketSession, Frame frame, Continuation<? super Unit> continuation) {
            Object objSend = webSocketSession.getOutgoing().send(frame, continuation);
            return objSend == vz1.getCOROUTINE_SUSPENDED() ? objSend : Unit.INSTANCE;
        }
    }

    Object flush(Continuation<? super Unit> continuation);

    @Override // p000.qa0
    /* synthetic */ fa0 getCoroutineContext();

    List<WebSocketExtension<?>> getExtensions();

    pl3 getIncoming();

    boolean getMasking();

    long getMaxFrameSize();

    nw3 getOutgoing();

    Object send(Frame frame, Continuation<? super Unit> continuation);

    void setMasking(boolean z);

    void setMaxFrameSize(long j);

    void terminate();
}
