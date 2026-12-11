package io.ktor.network.sockets;

import io.ktor.utils.p007io.core.ByteReadPacketExtensions_jvmKt;
import java.nio.ByteBuffer;
import kotlin.Unit;
import p000.C2440ky;
import p000.i44;
import p000.n91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class DatagramSendChannelKt {
    private static final n91 CLOSED = new C2440ky(14);
    private static final n91 CLOSED_INVOKED = new C2440ky(15);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CLOSED$lambda$0(Throwable th) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CLOSED_INVOKED$lambda$1(Throwable th) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void failInvokeOnClose(n91 n91Var) {
        String str;
        if (n91Var == CLOSED_INVOKED) {
            str = "Another handler was already registered and successfully invoked";
        } else {
            str = "Another handler was already registered: " + n91Var;
        }
        throw new IllegalStateException(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void writeMessageTo(i44 i44Var, ByteBuffer byteBuffer) {
        ByteReadPacketExtensions_jvmKt.readFully(i44Var, byteBuffer);
        byteBuffer.flip();
    }
}
