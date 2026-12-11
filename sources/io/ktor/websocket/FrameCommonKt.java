package io.ktor.websocket;

import io.ktor.utils.p007io.charsets.EncodingKt;
import io.ktor.utils.p007io.core.BytePacketBuilderKt;
import io.ktor.utils.p007io.core.StringsKt;
import java.nio.charset.CharsetDecoder;
import java.util.Arrays;
import p000.C0522cg;
import p000.C2542my;
import p000.C2757rs;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FrameCommonKt {
    public static final byte[] readBytes(Frame frame) {
        frame.getClass();
        byte[] data = frame.getData();
        return Arrays.copyOf(data, data.length);
    }

    public static final CloseReason readReason(Frame.Close close) {
        close.getClass();
        if (close.getData().length < 2) {
            return null;
        }
        C2757rs c2757rs = new C2757rs();
        BytePacketBuilderKt.writeFully$default(c2757rs, close.getData(), 0, 0, 6, null);
        return new CloseReason(c2757rs.readShort(), StringsKt.readText$default(c2757rs, null, 0, 3, null));
    }

    public static final String readText(Frame.Text text) {
        text.getClass();
        if (!text.getFin()) {
            C0522cg.m1952l("Text could be only extracted from non-fragmented frame");
            return null;
        }
        CharsetDecoder charsetDecoderNewDecoder = C2542my.f10865b.newDecoder();
        charsetDecoderNewDecoder.getClass();
        C2757rs c2757rs = new C2757rs();
        BytePacketBuilderKt.writeFully$default(c2757rs, text.getData(), 0, 0, 6, null);
        return EncodingKt.decode$default(charsetDecoderNewDecoder, c2757rs, 0, 2, null);
    }
}
