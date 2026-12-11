package io.ktor.http.cio;

import io.ktor.http.HttpMethod;
import io.ktor.utils.p007io.core.BytePacketBuilderExtensions_jvmKt;
import io.ktor.utils.p007io.core.BytePacketBuilderKt;
import io.ktor.utils.p007io.core.StringsKt;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import p000.i44;
import p000.y34;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class RequestResponseBuilder {
    private final y34 packet = BytePacketBuilderKt.BytePacketBuilder();

    public static /* synthetic */ void bytes$default(RequestResponseBuilder requestResponseBuilder, byte[] bArr, int i, int i2, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            i = 0;
        }
        if ((i3 & 4) != 0) {
            i2 = bArr.length;
        }
        requestResponseBuilder.bytes(bArr, i, i2);
    }

    public final i44 build() {
        return BytePacketBuilderKt.build(this.packet);
    }

    public final void bytes(byte[] bArr, int i, int i2) {
        bArr.getClass();
        BytePacketBuilderKt.writeFully(this.packet, bArr, i, i2);
    }

    public final void emptyLine() {
        this.packet.mo7526F((byte) 13);
        this.packet.mo7526F((byte) 10);
    }

    public final void headerLine(CharSequence charSequence, CharSequence charSequence2) {
        charSequence.getClass();
        charSequence2.getClass();
        BytePacketBuilderKt.append$default(this.packet, charSequence, 0, 0, 6, null);
        BytePacketBuilderKt.append$default(this.packet, ": ", 0, 0, 6, null);
        BytePacketBuilderKt.append$default(this.packet, charSequence2, 0, 0, 6, null);
        this.packet.mo7526F((byte) 13);
        this.packet.mo7526F((byte) 10);
    }

    public final void line(CharSequence charSequence) {
        charSequence.getClass();
        BytePacketBuilderKt.append$default(this.packet, charSequence, 0, 0, 6, null);
        this.packet.mo7526F((byte) 13);
        this.packet.mo7526F((byte) 10);
    }

    public final void release() {
        this.packet.close();
    }

    public final void requestLine(HttpMethod httpMethod, CharSequence charSequence, CharSequence charSequence2) {
        httpMethod.getClass();
        charSequence.getClass();
        charSequence2.getClass();
        StringsKt.writeText$default(this.packet, httpMethod.getValue(), 0, 0, (Charset) null, 14, (Object) null);
        this.packet.mo7526F((byte) 32);
        StringsKt.writeText$default(this.packet, charSequence, 0, 0, (Charset) null, 14, (Object) null);
        this.packet.mo7526F((byte) 32);
        StringsKt.writeText$default(this.packet, charSequence2, 0, 0, (Charset) null, 14, (Object) null);
        this.packet.mo7526F((byte) 13);
        this.packet.mo7526F((byte) 10);
    }

    public final void responseLine(CharSequence charSequence, int i, CharSequence charSequence2) {
        charSequence.getClass();
        charSequence2.getClass();
        StringsKt.writeText$default(this.packet, charSequence, 0, 0, (Charset) null, 14, (Object) null);
        this.packet.mo7526F((byte) 32);
        StringsKt.writeText$default(this.packet, String.valueOf(i), 0, 0, (Charset) null, 14, (Object) null);
        this.packet.mo7526F((byte) 32);
        StringsKt.writeText$default(this.packet, charSequence2, 0, 0, (Charset) null, 14, (Object) null);
        this.packet.mo7526F((byte) 13);
        this.packet.mo7526F((byte) 10);
    }

    public final void bytes(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        BytePacketBuilderExtensions_jvmKt.writeFully(this.packet, byteBuffer);
    }
}
