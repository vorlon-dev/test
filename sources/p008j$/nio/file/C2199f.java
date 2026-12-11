package p008j$.nio.file;

import java.io.IOException;
import java.nio.file.FileSystem;
import java.nio.file.PathMatcher;
import java.nio.file.attribute.UserPrincipalLookupService;
import java.nio.file.spi.FileSystemProvider;
import java.util.Set;
import p008j$.nio.file.attribute.C2164a0;
import p008j$.nio.file.spi.AbstractC2218c;
import p008j$.nio.file.spi.C2216a;
import p008j$.nio.file.spi.C2217b;

/* JADX INFO: renamed from: j$.nio.file.f */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2199f extends AbstractC2203h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FileSystem f7769a;

    public C2199f(FileSystem fileSystem) {
        this.f7769a = fileSystem;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ AbstractC2203h m5923k(FileSystem fileSystem) {
        if (fileSystem == null) {
            return null;
        }
        return fileSystem instanceof C2201g ? ((C2201g) fileSystem).f7771a : new C2199f(fileSystem);
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: a */
    public final /* synthetic */ Iterable mo5853a() {
        return this.f7769a.getFileStores();
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Path mo5854b(String str, String[] strArr) {
        return C2211o.m5938s(this.f7769a.getPath(str, strArr));
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: c */
    public final /* synthetic */ InterfaceC2222w mo5855c(String str) {
        PathMatcher pathMatcher = this.f7769a.getPathMatcher(str);
        if (pathMatcher == null) {
            return null;
        }
        return pathMatcher instanceof C2221v ? ((C2221v) pathMatcher).f7792a : new C2220u(pathMatcher);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final /* synthetic */ void close() throws IOException {
        this.f7769a.close();
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: d */
    public final Iterable mo5856d() {
        return new C2215s(this.f7769a.getRootDirectories());
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: e */
    public final /* synthetic */ String mo5857e() {
        return this.f7769a.getSeparator();
    }

    public final /* synthetic */ boolean equals(Object obj) {
        FileSystem fileSystem = this.f7769a;
        if (obj instanceof C2199f) {
            obj = ((C2199f) obj).f7769a;
        }
        return fileSystem.equals(obj);
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: f */
    public final /* synthetic */ C2164a0 mo5858f() {
        UserPrincipalLookupService userPrincipalLookupService = this.f7769a.getUserPrincipalLookupService();
        if (userPrincipalLookupService == null) {
            return null;
        }
        return new C2164a0(userPrincipalLookupService);
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: g */
    public final /* synthetic */ boolean mo5859g() {
        return this.f7769a.isReadOnly();
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: h */
    public final /* synthetic */ C2204h0 mo5860h() {
        return C2204h0.m5926a(this.f7769a.newWatchService());
    }

    public final /* synthetic */ int hashCode() {
        return this.f7769a.hashCode();
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: i */
    public final /* synthetic */ AbstractC2218c mo5861i() {
        FileSystemProvider fileSystemProviderProvider = this.f7769a.provider();
        int i = C2216a.f7785c;
        if (fileSystemProviderProvider == null) {
            return null;
        }
        return fileSystemProviderProvider instanceof C2217b ? ((C2217b) fileSystemProviderProvider).f7788a : new C2216a(fileSystemProviderProvider);
    }

    @Override // p008j$.nio.file.AbstractC2203h
    public final /* synthetic */ boolean isOpen() {
        return this.f7769a.isOpen();
    }

    @Override // p008j$.nio.file.AbstractC2203h
    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Set mo5862j() {
        return this.f7769a.supportedFileAttributeViews();
    }
}
