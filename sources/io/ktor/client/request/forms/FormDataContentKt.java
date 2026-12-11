package io.ktor.client.request.forms;

import io.ktor.sse.ServerSentEventKt;
import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import io.ktor.utils.p007io.core.StringsKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.AbstractC2606oe;
import p000.i44;
import p000.nk3;
import p000.o74;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FormDataContentKt {
    private static final byte[] RN_BYTES = StringsKt.toByteArray$default(ServerSentEventKt.END_OF_LINE, null, 1, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object copyTo(i44 i44Var, ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) {
        Object objWritePacket = ByteWriteChannelOperationsKt.writePacket(byteWriteChannel, i44Var, continuation);
        return objWritePacket == vz1.getCOROUTINE_SUSPENDED() ? objWritePacket : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String generateBoundary() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 32; i++) {
            int iMo4352d = nk3.f11212b.mo4352d();
            AbstractC2606oe.m8084g(16);
            String string = Integer.toString(iMo4352d, 16);
            string.getClass();
            sb.append(string);
        }
        return o74.m7972E1(70, sb.toString());
    }
}
