package io.ktor.util;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import p000.a73;
import p000.h10;
import p000.nz1;
import p000.o74;
import p000.sy0;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class PathKt {
    private static final File combineSafe(File file, File file2) {
        File fileNormalizeAndRelativize = normalizeAndRelativize(file2);
        fileNormalizeAndRelativize.getClass();
        File file3 = new File("..");
        sy0 sy0VarM11676I = ym4.m11676I(fileNormalizeAndRelativize);
        List list = sy0VarM11676I.f15750b;
        sy0 sy0VarM11676I2 = ym4.m11676I(file3);
        List list2 = sy0VarM11676I2.f15750b;
        boolean zEquals = sy0VarM11676I.f15749a.equals(sy0VarM11676I2.f15749a);
        boolean zEquals2 = false;
        if (zEquals && list.size() >= list2.size()) {
            zEquals2 = list.subList(0, list2.size()).equals(list2);
        }
        if (zEquals2) {
            a73.m208s(file2, "Bad relative path ");
            return null;
        }
        if (!fileNormalizeAndRelativize.isAbsolute()) {
            return new File(file, fileNormalizeAndRelativize.getPath());
        }
        a73.m207r(file2, "Bad relative path ");
        return null;
    }

    public static final int dropLeadingTopDirs(String str) {
        str.getClass();
        int length = str.length() - 1;
        int i = 0;
        while (i <= length) {
            char cCharAt = str.charAt(i);
            if (!isPathSeparator(cCharAt)) {
                if (cCharAt != '.') {
                    break;
                }
                if (i == length) {
                    return i + 1;
                }
                char cCharAt2 = str.charAt(i + 1);
                int i2 = 2;
                if (!isPathSeparator(cCharAt2)) {
                    if (cCharAt2 == '.') {
                        int i3 = i + 2;
                        if (i3 != str.length()) {
                            if (!isPathSeparator(str.charAt(i3))) {
                                break;
                            }
                            i2 = 3;
                        }
                    } else {
                        break;
                    }
                }
                i += i2;
            } else {
                i++;
            }
        }
        return i;
    }

    private static final boolean isPathSeparator(char c) {
        return c == '\\' || c == '/';
    }

    private static final boolean isPathSeparatorOrDot(char c) {
        return c == '.' || isPathSeparator(c);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x009d  */
    /* JADX WARN: Instruction removed from duplicated block: B:25:0x009d, please report this as an issue */
    public static final File normalizeAndRelativize(File file) {
        file.getClass();
        sy0 sy0VarM11676I = ym4.m11676I(file);
        File file2 = sy0VarM11676I.f15749a;
        List<File> list = sy0VarM11676I.f15750b;
        ArrayList arrayList = new ArrayList(list.size());
        for (File file3 : list) {
            String name = file3.getName();
            if (nz1.m7903b(name, ".")) {
                Unit unit = Unit.INSTANCE;
            } else if (!nz1.m7903b(name, "..")) {
                arrayList.add(file3);
            } else if (arrayList.isEmpty() || nz1.m7903b(((File) h10.m4368J0(arrayList)).getName(), "..")) {
                arrayList.add(file3);
            }
        }
        String str = File.separator;
        str.getClass();
        File file4 = new File(h10.m4367I0(arrayList, str, null, null, null, 62));
        String path = file4.getPath();
        path.getClass();
        if (ym4.m11702q(path) <= 0) {
            String string = file2.toString();
            string.getClass();
            if (string.length() == 0) {
                file4 = new File(string + file4);
            } else {
                char c = File.separatorChar;
                if (o74.m7978Y0(string, c)) {
                    file4 = new File(string + file4);
                } else {
                    file4 = new File(string + c + file4);
                }
            }
        }
        return dropLeadingTopDirs(notRooted(file4));
    }

    private static final File notRooted(File file) {
        String strSubstring;
        file.getClass();
        String path = file.getPath();
        path.getClass();
        if (ym4.m11702q(path) <= 0) {
            return file;
        }
        File file2 = file;
        while (true) {
            File parentFile = file2.getParentFile();
            if (parentFile == null) {
                break;
            }
            file2 = parentFile;
        }
        String path2 = file.getPath();
        path2.getClass();
        String strM7977X0 = o74.m7977X0(file2.getName().length(), path2);
        int length = strM7977X0.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = strM7977X0.charAt(i);
            if (cCharAt != '\\' && cCharAt != '/') {
                strSubstring = strM7977X0.substring(i);
                return new File(strSubstring);
            }
        }
        strSubstring = "";
        return new File(strSubstring);
    }

    private static final File dropLeadingTopDirs(File file) {
        String path = file.getPath();
        if (path == null) {
            path = "";
        }
        int iDropLeadingTopDirs = dropLeadingTopDirs(path);
        if (iDropLeadingTopDirs == 0) {
            return file;
        }
        if (iDropLeadingTopDirs >= file.getPath().length()) {
            return new File(".");
        }
        String path2 = file.getPath();
        path2.getClass();
        return new File(path2.substring(iDropLeadingTopDirs));
    }

    public static final File combineSafe(File file, String str) {
        file.getClass();
        str.getClass();
        return combineSafe(file, new File(str));
    }
}
