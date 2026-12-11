package p008j$.nio.file.attribute;

import java.nio.file.attribute.PosixFileAttributes;
import p008j$.desugar.sun.nio.p009fs.AbstractC2148g;

/* JADX INFO: renamed from: j$.nio.file.attribute.u */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C2185u implements BasicFileAttributes {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ PosixFileAttributes f7755a;

    public /* synthetic */ C2185u(PosixFileAttributes posixFileAttributes) {
        this.f7755a = posixFileAttributes;
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ FileTime creationTime() {
        return AbstractC2148g.m5830a(this.f7755a.creationTime());
    }

    public final /* synthetic */ boolean equals(Object obj) {
        PosixFileAttributes posixFileAttributes = this.f7755a;
        if (obj instanceof C2185u) {
            obj = ((C2185u) obj).f7755a;
        }
        return posixFileAttributes.equals(obj);
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ Object fileKey() {
        return this.f7755a.fileKey();
    }

    public final /* synthetic */ int hashCode() {
        return this.f7755a.hashCode();
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isDirectory() {
        return this.f7755a.isDirectory();
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isOther() {
        return this.f7755a.isOther();
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isRegularFile() {
        return this.f7755a.isRegularFile();
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ boolean isSymbolicLink() {
        return this.f7755a.isSymbolicLink();
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ FileTime lastAccessTime() {
        return AbstractC2148g.m5830a(this.f7755a.lastAccessTime());
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ FileTime lastModifiedTime() {
        return AbstractC2148g.m5830a(this.f7755a.lastModifiedTime());
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final /* synthetic */ long size() {
        return this.f7755a.size();
    }
}
