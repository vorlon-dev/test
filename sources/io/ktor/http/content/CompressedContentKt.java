package io.ktor.http.content;

import io.ktor.util.ContentEncoder;
import io.ktor.utils.p007io.ByteChannelCtorKt;
import io.ktor.utils.p007io.ByteReadChannel;
import p000.C0522cg;
import p000.fa0;
import p000.jr0;
import p000.w50;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class CompressedContentKt {
    public static final OutgoingContent compressed(OutgoingContent outgoingContent, ContentEncoder contentEncoder, fa0 fa0Var) {
        outgoingContent.getClass();
        contentEncoder.getClass();
        fa0Var.getClass();
        if (outgoingContent instanceof OutgoingContent.ReadChannelContent) {
            return new CompressedReadChannelResponse(outgoingContent, new w50(outgoingContent, 0), contentEncoder, fa0Var);
        }
        if (outgoingContent instanceof OutgoingContent.WriteChannelContent) {
            return new CompressedWriteChannelResponse((OutgoingContent.WriteChannelContent) outgoingContent, contentEncoder, fa0Var);
        }
        if (outgoingContent instanceof OutgoingContent.ByteArrayContent) {
            return new CompressedReadChannelResponse(outgoingContent, new w50(outgoingContent, 1), contentEncoder, fa0Var);
        }
        if ((outgoingContent instanceof OutgoingContent.NoContent) || (outgoingContent instanceof OutgoingContent.ProtocolUpgrade)) {
            return null;
        }
        if (outgoingContent instanceof OutgoingContent.ContentWrapper) {
            return compressed(((OutgoingContent.ContentWrapper) outgoingContent).delegate(), contentEncoder, fa0Var);
        }
        C0522cg.m1945e();
        return null;
    }

    public static /* synthetic */ OutgoingContent compressed$default(OutgoingContent outgoingContent, ContentEncoder contentEncoder, fa0 fa0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            fa0Var = jr0.f8629a;
        }
        return compressed(outgoingContent, contentEncoder, fa0Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel compressed$lambda$0(OutgoingContent outgoingContent) {
        return ((OutgoingContent.ReadChannelContent) outgoingContent).readFrom();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ByteReadChannel compressed$lambda$1(OutgoingContent outgoingContent) {
        return ByteChannelCtorKt.ByteReadChannel$default(((OutgoingContent.ByteArrayContent) outgoingContent).bytes(), 0, 0, 6, null);
    }
}
