package p008j$.nio.channels;

import java.io.IOException;
import java.nio.channels.AsynchronousFileChannel;
import java.nio.channels.Channel;
import p008j$.nio.file.attribute.FileAttribute;

/* JADX INFO: renamed from: j$.nio.channels.a */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2159a implements Channel {

    /* JADX INFO: renamed from: b */
    public static final FileAttribute[] f7726b = new FileAttribute[0];

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AsynchronousFileChannel f7727a;

    public C2159a(AsynchronousFileChannel asynchronousFileChannel) {
        this.f7727a = asynchronousFileChannel;
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public final /* synthetic */ void close() throws IOException {
        this.f7727a.close();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        AsynchronousFileChannel asynchronousFileChannel = this.f7727a;
        if (obj instanceof C2159a) {
            obj = ((C2159a) obj).f7727a;
        }
        return asynchronousFileChannel.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7727a.hashCode();
    }

    @Override // java.nio.channels.Channel
    public final /* synthetic */ boolean isOpen() {
        return this.f7727a.isOpen();
    }
}
