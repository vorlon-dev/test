package io.ktor.client.request.forms;

import p000.l91;
import p000.si0;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
abstract class PreparedPart {
    private final byte[] headers;
    private final Long size;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class ChannelPart extends PreparedPart {
        private final l91 provider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ChannelPart(byte[] bArr, l91 l91Var, Long l) {
            super(bArr, l, null);
            bArr.getClass();
            l91Var.getClass();
            this.provider = l91Var;
        }

        public final l91 getProvider() {
            return this.provider;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class InputPart extends PreparedPart {
        private final l91 provider;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public InputPart(byte[] bArr, l91 l91Var, Long l) {
            super(bArr, l, null);
            bArr.getClass();
            l91Var.getClass();
            this.provider = l91Var;
        }

        public final l91 getProvider() {
            return this.provider;
        }
    }

    private PreparedPart(byte[] bArr, Long l) {
        this.headers = bArr;
        this.size = l;
    }

    public final byte[] getHeaders() {
        return this.headers;
    }

    public final Long getSize() {
        return this.size;
    }

    public /* synthetic */ PreparedPart(byte[] bArr, Long l, si0 si0Var) {
        this(bArr, l);
    }
}
