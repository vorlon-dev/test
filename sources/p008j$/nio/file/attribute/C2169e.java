package p008j$.nio.file.attribute;

import java.nio.file.attribute.BasicFileAttributes;
import java.nio.file.attribute.DosFileAttributes;
import java.nio.file.attribute.PosixFileAttributes;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;

/* JADX INFO: renamed from: j$.nio.file.attribute.e */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2169e implements BasicFileAttributes {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BasicFileAttributes f7741a;

    public /* synthetic */ C2169e(BasicFileAttributes basicFileAttributes) {
        this.f7741a = basicFileAttributes;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ BasicFileAttributes m5917a(BasicFileAttributes basicFileAttributes) {
        if (basicFileAttributes == null) {
            return null;
        }
        if (basicFileAttributes instanceof C2170f) {
            return ((C2170f) basicFileAttributes).f7742a;
        }
        if (basicFileAttributes instanceof DosFileAttributes) {
            return new C2172h((DosFileAttributes) basicFileAttributes);
        }
        return basicFileAttributes instanceof PosixFileAttributes ? new C2185u((PosixFileAttributes) basicFileAttributes) : new C2169e(basicFileAttributes);
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ FileTime creationTime() {
        return AbstractC2148g.m5830a(this.f7741a.creationTime());
    }

    public final /* synthetic */ boolean equals(Object obj) {
        BasicFileAttributes basicFileAttributes = this.f7741a;
        if (obj instanceof C2169e) {
            obj = ((C2169e) obj).f7741a;
        }
        return basicFileAttributes.equals(obj);
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ Object fileKey() {
        return this.f7741a.fileKey();
    }

    public final /* synthetic */ int hashCode() {
        return this.f7741a.hashCode();
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isDirectory() {
        return this.f7741a.isDirectory();
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isOther() {
        return this.f7741a.isOther();
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isRegularFile() {
        return this.f7741a.isRegularFile();
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isSymbolicLink() {
        return this.f7741a.isSymbolicLink();
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ FileTime lastAccessTime() {
        return AbstractC2148g.m5830a(this.f7741a.lastAccessTime());
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ FileTime lastModifiedTime() {
        return AbstractC2148g.m5830a(this.f7741a.lastModifiedTime());
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ long size() {
        return this.f7741a.size();
    }
}
