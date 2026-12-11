package io.ktor.http;

import java.io.File;
import p000.o74;
import p008j$.nio.file.Path;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FileContentTypeJvmKt {
    public static final ContentType defaultForFile(ContentType.Companion companion, File file) {
        companion.getClass();
        file.getClass();
        ContentType.Companion companion2 = ContentType.Companion;
        String name = file.getName();
        name.getClass();
        return FileContentTypeKt.selectDefault(FileContentTypeKt.fromFileExtension(companion2, o74.m7969B1('.', name, "")));
    }

    public static final ContentType defaultForPath(ContentType.Companion companion, Path path) {
        String string;
        companion.getClass();
        path.getClass();
        ContentType.Companion companion2 = ContentType.Companion;
        Path fileName = path.getFileName();
        String strM7969B1 = "";
        if (fileName != null && (string = fileName.toString()) != null) {
            strM7969B1 = o74.m7969B1('.', string, "");
        }
        return FileContentTypeKt.selectDefault(FileContentTypeKt.fromFileExtension(companion2, strM7969B1));
    }
}
