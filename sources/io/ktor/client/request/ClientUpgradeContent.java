package io.ktor.client.request;

import io.ktor.http.Headers;
import io.ktor.http.content.OutgoingContent;
import io.ktor.utils.p007io.ByteChannel;
import io.ktor.utils.p007io.ByteReadChannelOperationsKt;
import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.InternalAPI;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C2686q2;
import p000.bb4;
import p000.vz1;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@InternalAPI
public abstract class ClientUpgradeContent extends OutgoingContent.NoContent {
    private final w52 content$delegate = new bb4(new C2686q2(21));

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteChannel content_delegate$lambda$0() {
        return new ByteChannel(false, 1, null);
    }

    private final ByteChannel getContent() {
        return (ByteChannel) this.content$delegate.getValue();
    }

    public final ByteWriteChannel getOutput() {
        return getContent();
    }

    public final Object pipeTo(ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation) throws Throwable {
        Object objCopyAndClose = ByteReadChannelOperationsKt.copyAndClose(getContent(), byteWriteChannel, continuation);
        return objCopyAndClose == vz1.getCOROUTINE_SUSPENDED() ? objCopyAndClose : Unit.INSTANCE;
    }

    public abstract void verify(Headers headers);
}
