package p008j$.adapter;

import android.os.StrictMode;
import java.net.URI;
import java.nio.file.FileSystems;
import java.nio.file.spi.FileSystemProvider;
import p008j$.desugar.sun.nio.p009fs.AbstractC2145d;
import p008j$.nio.file.spi.AbstractC2218c;
import p008j$.nio.file.spi.C2216a;
import p008j$.nio.file.spi.C2217b;

/* JADX INFO: renamed from: j$.adapter.b */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC2141b {

    /* JADX INFO: renamed from: a */
    public static final AbstractC2218c f7677a;

    static {
        AbstractC2218c c2216a;
        if (AbstractC2140a.f7675a) {
            FileSystemProvider fileSystemProviderProvider = FileSystems.getDefault().provider();
            int i = C2216a.f7785c;
            if (fileSystemProviderProvider == null) {
                c2216a = null;
            } else {
                c2216a = fileSystemProviderProvider instanceof C2217b ? ((C2217b) fileSystemProviderProvider).f7788a : new C2216a(fileSystemProviderProvider);
            }
        } else {
            if (AbstractC2140a.f7676b) {
                StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder(StrictMode.getThreadPolicy()).permitDiskReads().build());
            }
            c2216a = AbstractC2145d.f7692a;
        }
        f7677a = c2216a;
        c2216a.mo5876j(URI.create("file:///"));
    }
}
