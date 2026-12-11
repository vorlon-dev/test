package io.ktor.http.content;

import io.ktor.utils.p007io.InternalAPI;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class OutgoingContentKt {
    @InternalAPI
    public static final boolean isEmpty(OutgoingContent outgoingContent) {
        outgoingContent.getClass();
        if (outgoingContent instanceof OutgoingContent.NoContent) {
            return true;
        }
        if (outgoingContent instanceof OutgoingContent.ContentWrapper) {
            return isEmpty(((OutgoingContent.ContentWrapper) outgoingContent).delegate());
        }
        return false;
    }
}
