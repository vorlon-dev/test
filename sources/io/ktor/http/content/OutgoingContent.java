package io.ktor.http.content;

import io.ktor.http.ContentType;
import io.ktor.http.Headers;
import io.ktor.http.HttpStatusCode;
import io.ktor.util.AttributeKey;
import io.ktor.util.Attributes;
import io.ktor.util.AttributesJvmKt;
import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.ByteWriteChannel;
import io.ktor.utils.p007io.ByteWriteChannelOperationsKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.ba1;
import p000.f12;
import p000.fa0;
import p000.in0;
import p000.nd1;
import p000.qa0;
import p000.si0;
import p000.ue2;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class OutgoingContent {
    private Attributes extensionProperties;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static abstract class ByteArrayContent extends OutgoingContent {
        public ByteArrayContent() {
            super(null);
        }

        public abstract byte[] bytes();
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static abstract class ContentWrapper extends OutgoingContent {
        private final OutgoingContent delegate;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ContentWrapper(OutgoingContent outgoingContent) {
            super(null);
            outgoingContent.getClass();
            this.delegate = outgoingContent;
        }

        public abstract ContentWrapper copy(OutgoingContent outgoingContent);

        public final OutgoingContent delegate() {
            return this.delegate;
        }

        @Override // io.ktor.http.content.OutgoingContent
        public Long getContentLength() {
            return this.delegate.getContentLength();
        }

        @Override // io.ktor.http.content.OutgoingContent
        public ContentType getContentType() {
            return this.delegate.getContentType();
        }

        @Override // io.ktor.http.content.OutgoingContent
        public Headers getHeaders() {
            return this.delegate.getHeaders();
        }

        @Override // io.ktor.http.content.OutgoingContent
        public <T> T getProperty(AttributeKey<T> attributeKey) {
            attributeKey.getClass();
            return (T) this.delegate.getProperty(attributeKey);
        }

        @Override // io.ktor.http.content.OutgoingContent
        public HttpStatusCode getStatus() {
            return this.delegate.getStatus();
        }

        @Override // io.ktor.http.content.OutgoingContent
        public <T> void setProperty(AttributeKey<T> attributeKey, T t) {
            attributeKey.getClass();
            this.delegate.setProperty(attributeKey, t);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static abstract class NoContent extends OutgoingContent {
        public NoContent() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static abstract class ProtocolUpgrade extends OutgoingContent {
        public ProtocolUpgrade() {
            super(null);
        }

        @Override // io.ktor.http.content.OutgoingContent
        public final HttpStatusCode getStatus() {
            return HttpStatusCode.Companion.getSwitchingProtocols();
        }

        public abstract Object upgrade(ByteReadChannel byteReadChannel, ByteWriteChannel byteWriteChannel, fa0 fa0Var, fa0 fa0Var2, Continuation<? super f12> continuation);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static abstract class ReadChannelContent extends OutgoingContent {
        public ReadChannelContent() {
            super(null);
        }

        public abstract ByteReadChannel readFrom();

        public ByteReadChannel readFrom(ue2 ue2Var) {
            ue2Var.getClass();
            if (ue2Var.isEmpty()) {
                return ByteReadChannel.Companion.getEmpty();
            }
            return ByteWriteChannelOperationsKt.writer((qa0) nd1.f11104a, (fa0) in0.f7321b, true, (ba1) new OutgoingContent$ReadChannelContent$readFrom$1(this, ue2Var, null)).getChannel();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static abstract class WriteChannelContent extends OutgoingContent {
        public WriteChannelContent() {
            super(null);
        }

        public abstract Object writeTo(ByteWriteChannel byteWriteChannel, Continuation<? super Unit> continuation);
    }

    public /* synthetic */ OutgoingContent(si0 si0Var) {
        this();
    }

    public Long getContentLength() {
        return null;
    }

    public ContentType getContentType() {
        return null;
    }

    public Headers getHeaders() {
        return Headers.Companion.getEmpty();
    }

    public <T> T getProperty(AttributeKey<T> attributeKey) {
        attributeKey.getClass();
        Attributes attributes = this.extensionProperties;
        if (attributes != null) {
            return (T) attributes.getOrNull(attributeKey);
        }
        return null;
    }

    public HttpStatusCode getStatus() {
        return null;
    }

    public <T> void setProperty(AttributeKey<T> attributeKey, T t) {
        attributeKey.getClass();
        if (t == null && this.extensionProperties == null) {
            return;
        }
        Attributes attributesAttributes$default = this.extensionProperties;
        if (t == null) {
            if (attributesAttributes$default != null) {
                attributesAttributes$default.remove(attributeKey);
            }
        } else {
            if (attributesAttributes$default == null) {
                attributesAttributes$default = AttributesJvmKt.Attributes$default(false, 1, null);
            }
            this.extensionProperties = attributesAttributes$default;
            attributesAttributes$default.put(attributeKey, t);
        }
    }

    public Headers trailers() {
        return null;
    }

    private OutgoingContent() {
    }
}
