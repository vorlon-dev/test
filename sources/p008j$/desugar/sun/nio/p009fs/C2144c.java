package p008j$.desugar.sun.nio.p009fs;

import p008j$.nio.file.attribute.BasicFileAttributes;
import p008j$.nio.file.attribute.FileTime;

/* JADX INFO: renamed from: j$.desugar.sun.nio.fs.c */
/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes2.dex */
public final class C2144c implements BasicFileAttributes {

    /* JADX INFO: renamed from: a */
    public final FileTime f7683a;

    /* JADX INFO: renamed from: b */
    public final FileTime f7684b;

    /* JADX INFO: renamed from: c */
    public final FileTime f7685c;

    /* JADX INFO: renamed from: d */
    public final boolean f7686d;

    /* JADX INFO: renamed from: e */
    public final boolean f7687e;

    /* JADX INFO: renamed from: f */
    public final boolean f7688f;

    /* JADX INFO: renamed from: g */
    public final boolean f7689g;

    /* JADX INFO: renamed from: h */
    public final long f7690h;

    /* JADX INFO: renamed from: i */
    public final Object f7691i;

    public C2144c(FileTime fileTime, FileTime fileTime2, FileTime fileTime3, boolean z, boolean z2, boolean z3, boolean z4, long j, Object obj) {
        this.f7683a = fileTime;
        this.f7684b = fileTime2;
        this.f7685c = fileTime3;
        this.f7686d = z;
        this.f7687e = z2;
        this.f7688f = z3;
        this.f7689g = z4;
        this.f7690h = j;
        this.f7691i = obj;
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final FileTime creationTime() {
        return this.f7685c;
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final Object fileKey() {
        return this.f7691i;
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final boolean isDirectory() {
        return this.f7687e;
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final boolean isOther() {
        return this.f7689g;
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final boolean isRegularFile() {
        return this.f7686d;
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final boolean isSymbolicLink() {
        return this.f7688f;
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final FileTime lastAccessTime() {
        return this.f7684b;
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final FileTime lastModifiedTime() {
        return this.f7683a;
    }

    @Override // p008j$.nio.file.attribute.BasicFileAttributes
    public final long size() {
        return this.f7690h;
    }
}
