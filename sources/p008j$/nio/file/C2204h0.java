package p008j$.nio.file;

import java.io.Closeable;
import java.io.IOException;
import java.nio.file.WatchService;

/* JADX INFO: renamed from: j$.nio.file.h0 */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2204h0 implements Closeable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ WatchService f7773a;

    public /* synthetic */ C2204h0(WatchService watchService) {
        this.f7773a = watchService;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C2204h0 m5926a(WatchService watchService) {
        if (watchService == null) {
            return null;
        }
        return new C2204h0(watchService);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final /* synthetic */ void close() throws IOException {
        this.f7773a.close();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        WatchService watchService = this.f7773a;
        if (obj instanceof C2204h0) {
            obj = ((C2204h0) obj).f7773a;
        }
        return watchService.equals(obj);
    }

    public final /* synthetic */ int hashCode() {
        return this.f7773a.hashCode();
    }
}
