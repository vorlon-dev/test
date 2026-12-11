package p008j$.nio.file;

import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.nio.file.WatchService;
import java.nio.file.attribute.UserPrincipalLookupService;
import java.nio.file.spi.FileSystemProvider;
import java.util.Set;
import p008j$.nio.file.attribute.AbstractC2166b0;
import p008j$.nio.file.attribute.C2164a0;
import p008j$.nio.file.spi.AbstractC2218c;
import p008j$.nio.file.spi.C2216a;
import p008j$.nio.file.spi.C2217b;

/* JADX INFO: renamed from: j$.nio.file.g */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2201g extends FileSystem {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC2203h f7771a;

    public /* synthetic */ C2201g(AbstractC2203h abstractC2203h) {
        this.f7771a = abstractC2203h;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ FileSystem m5924a(AbstractC2203h abstractC2203h) {
        if (abstractC2203h == null) {
            return null;
        }
        return abstractC2203h instanceof C2199f ? ((C2199f) abstractC2203h).f7769a : new C2201g(abstractC2203h);
    }

    @Override // java.nio.file.FileSystem, java.io.Closeable, java.lang.AutoCloseable
    public final /* synthetic */ void close() throws IOException {
        this.f7771a.close();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        AbstractC2203h abstractC2203h = this.f7771a;
        if (obj instanceof C2201g) {
            obj = ((C2201g) obj).f7771a;
        }
        return abstractC2203h.equals(obj);
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ Iterable getFileStores() {
        return this.f7771a.mo5853a();
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ Path getPath(String str, String[] strArr) {
        return C2212p.m5939s(this.f7771a.mo5854b(str, strArr));
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ PathMatcher getPathMatcher(String str) {
        InterfaceC2222w interfaceC2222wMo5855c = this.f7771a.mo5855c(str);
        if (interfaceC2222wMo5855c == null) {
            return null;
        }
        return interfaceC2222wMo5855c instanceof C2220u ? ((C2220u) interfaceC2222wMo5855c).f7791a : new C2221v(interfaceC2222wMo5855c);
    }

    @Override // java.nio.file.FileSystem
    public final Iterable getRootDirectories() {
        return new C2215s(this.f7771a.mo5856d());
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ String getSeparator() {
        return this.f7771a.mo5857e();
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ UserPrincipalLookupService getUserPrincipalLookupService() {
        C2164a0 c2164a0Mo5858f = this.f7771a.mo5858f();
        int i = AbstractC2166b0.f7739a;
        if (c2164a0Mo5858f == null) {
            return null;
        }
        return c2164a0Mo5858f.f7737a;
    }

    public final /* synthetic */ int hashCode() {
        return this.f7771a.hashCode();
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ boolean isOpen() {
        return this.f7771a.isOpen();
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ boolean isReadOnly() {
        return this.f7771a.mo5859g();
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ WatchService newWatchService() {
        C2204h0 c2204h0Mo5860h = this.f7771a.mo5860h();
        if (c2204h0Mo5860h == null) {
            return null;
        }
        return c2204h0Mo5860h.f7773a;
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ FileSystemProvider provider() {
        AbstractC2218c abstractC2218cMo5861i = this.f7771a.mo5861i();
        int i = C2217b.f7787b;
        if (abstractC2218cMo5861i == null) {
            return null;
        }
        return abstractC2218cMo5861i instanceof C2216a ? ((C2216a) abstractC2218cMo5861i).f7786b : new C2217b(abstractC2218cMo5861i);
    }

    @Override // java.nio.file.FileSystem
    public final /* synthetic */ Set supportedFileAttributeViews() {
        return this.f7771a.mo5862j();
    }
}
