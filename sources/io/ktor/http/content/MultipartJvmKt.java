package io.ktor.http.content;

import io.ktor.utils.p007io.ByteReadChannel;
import io.ktor.utils.p007io.jvm.javaio.BlockingKt;
import java.io.InputStream;
import p000.C2465le;
import p000.l91;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class MultipartJvmKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final InputStream _get_streamProvider_$lambda$0(PartData.FileItem fileItem) {
        return BlockingKt.toInputStream$default((ByteReadChannel) fileItem.getProvider().invoke(), null, 1, null);
    }

    public static final l91 getStreamProvider(PartData.FileItem fileItem) {
        fileItem.getClass();
        return new C2465le(fileItem, 11);
    }

    public static /* synthetic */ void getStreamProvider$annotations(PartData.FileItem fileItem) {
    }
}
