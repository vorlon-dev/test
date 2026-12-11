package io.ktor.http.cio;

import io.ktor.utils.p007io.ByteReadChannel;
import kotlin.Unit;
import p000.C2771s;
import p000.i44;
import p000.lk0;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class MultipartEvent {

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Epilogue extends MultipartEvent {
        private final i44 body;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Epilogue(i44 i44Var) {
            super(null);
            i44Var.getClass();
            this.body = i44Var;
        }

        public final i44 getBody() {
            return this.body;
        }

        @Override // io.ktor.http.cio.MultipartEvent
        public void release() throws Exception {
            this.body.close();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class MultipartPart extends MultipartEvent {
        private final ByteReadChannel body;
        private final lk0 headers;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MultipartPart(lk0 lk0Var, ByteReadChannel byteReadChannel) {
            super(null);
            lk0Var.getClass();
            byteReadChannel.getClass();
            this.headers = lk0Var;
            this.body = byteReadChannel;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit release$lambda$0(MultipartPart multipartPart, Throwable th) {
            if (th != null) {
                ((HttpHeadersMap) multipartPart.headers.getCompleted()).release();
            }
            return Unit.INSTANCE;
        }

        public final ByteReadChannel getBody() {
            return this.body;
        }

        public final lk0 getHeaders() {
            return this.headers;
        }

        @Override // io.ktor.http.cio.MultipartEvent
        public void release() {
            this.headers.invokeOnCompletion(new C2771s(this, 21));
            MultipartJvmAndPosixKt.discardBlocking(this.body);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Preamble extends MultipartEvent {
        private final i44 body;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Preamble(i44 i44Var) {
            super(null);
            i44Var.getClass();
            this.body = i44Var;
        }

        public final i44 getBody() {
            return this.body;
        }

        @Override // io.ktor.http.cio.MultipartEvent
        public void release() throws Exception {
            this.body.close();
        }
    }

    public /* synthetic */ MultipartEvent(si0 si0Var) {
        this();
    }

    public abstract void release();

    private MultipartEvent() {
    }
}
