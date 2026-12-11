package io.ktor.http;

import io.ktor.util.CharsetKt;
import io.ktor.util.CollectionsKt;
import io.ktor.util.TextKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000.C2440ky;
import p000.C2542my;
import p000.C2561ne;
import p000.bb4;
import p000.c93;
import p000.h10;
import p000.j10;
import p000.jh2;
import p000.mr0;
import p000.o74;
import p000.qw3;
import p000.tw3;
import p000.v90;
import p000.w52;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class FileContentTypeKt {
    private static final w52 contentTypesByExtensions$delegate = new bb4(new v90(14));
    private static final w52 extensionsByContentType$delegate = new bb4(new v90(15));

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map contentTypesByExtensions_delegate$lambda$1() {
        Map mapCaseInsensitiveMap = CollectionsKt.caseInsensitiveMap();
        List<c93> mimes = MimesKt.getMimes();
        mimes.getClass();
        mapCaseInsensitiveMap.putAll(groupByPairs(new C2561ne(mimes, 1)));
        return mapCaseInsensitiveMap;
    }

    public static final ContentType defaultForFileExtension(ContentType.Companion companion, String str) {
        companion.getClass();
        str.getClass();
        return selectDefault(fromFileExtension(ContentType.Companion, str));
    }

    public static final ContentType defaultForFilePath(ContentType.Companion companion, String str) {
        companion.getClass();
        str.getClass();
        return selectDefault(fromFilePath(ContentType.Companion, str));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Map extensionsByContentType_delegate$lambda$3() {
        List<c93> mimes = MimesKt.getMimes();
        mimes.getClass();
        return groupByPairs(tw3.m10161T(new C2561ne(mimes, 1), new C2440ky(22)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final c93 extensionsByContentType_delegate$lambda$3$lambda$2(c93 c93Var) {
        c93Var.getClass();
        return new c93((ContentType) c93Var.f2127b, (String) c93Var.f2126a);
    }

    public static final List<String> fileExtensions(ContentType contentType) {
        contentType.getClass();
        List<String> list = getExtensionsByContentType().get(contentType);
        if (list != null) {
            return list;
        }
        List<String> list2 = getExtensionsByContentType().get(contentType.withoutParameters());
        return list2 == null ? mr0.f10746a : list2;
    }

    public static final List<ContentType> fromFileExtension(ContentType.Companion companion, String str) {
        companion.getClass();
        str.getClass();
        for (String lowerCasePreservingASCIIRules = TextKt.toLowerCasePreservingASCIIRules(o74.m7995p1(str, ".")); lowerCasePreservingASCIIRules.length() > 0; lowerCasePreservingASCIIRules = o74.m7968A1(lowerCasePreservingASCIIRules, ".", "")) {
            List<ContentType> list = getContentTypesByExtensions().get(lowerCasePreservingASCIIRules);
            if (list != null) {
                return list;
            }
        }
        return mr0.f10746a;
    }

    public static final List<ContentType> fromFilePath(ContentType.Companion companion, String str) {
        companion.getClass();
        str.getClass();
        int iM7983d1 = o74.m7983d1(str, '.', o74.m7989j1(str, CharsetKt.toCharArray("/\\"), str.length() - 1) + 1, 4);
        return iM7983d1 == -1 ? mr0.f10746a : fromFileExtension(companion, str.substring(iM7983d1 + 1));
    }

    private static final Map<String, List<ContentType>> getContentTypesByExtensions() {
        return (Map) contentTypesByExtensions$delegate.getValue();
    }

    private static final Map<ContentType, List<String>> getExtensionsByContentType() {
        return (Map) extensionsByContentType$delegate.getValue();
    }

    public static final <A, B> Map<A, List<B>> groupByPairs(qw3 qw3Var) {
        qw3Var.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : qw3Var) {
            Object obj2 = ((c93) obj).f2126a;
            Object arrayList = linkedHashMap.get(obj2);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(obj2, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(jh2.m6505K(linkedHashMap.size()));
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Iterable iterable = (Iterable) entry.getValue();
            ArrayList arrayList2 = new ArrayList(j10.m6215t0(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList2.add(((c93) it.next()).f2127b);
            }
            linkedHashMap2.put(key, arrayList2);
        }
        return linkedHashMap2;
    }

    private static final boolean matchApplicationTypeWithCharset(ContentType contentType) {
        ContentType.Application application = ContentType.Application.INSTANCE;
        if (contentType.match(application.getAny())) {
            return contentType.match(application.getAtom()) || contentType.match(application.getJavaScript()) || contentType.match(application.getRss()) || contentType.match(application.getXml()) || contentType.match(application.getXml_Dtd());
        }
        return false;
    }

    public static final ContentType selectDefault(List<ContentType> list) {
        list.getClass();
        ContentType octetStream = (ContentType) h10.m4362D0(list);
        if (octetStream == null) {
            octetStream = ContentType.Application.INSTANCE.getOctetStream();
        }
        if (octetStream.match(ContentType.Text.INSTANCE.getAny())) {
            return withCharsetUTF8IfNeeded(octetStream);
        }
        if (octetStream.match(ContentType.Image.INSTANCE.getSVG())) {
            return withCharsetUTF8IfNeeded(octetStream);
        }
        return matchApplicationTypeWithCharset(octetStream) ? withCharsetUTF8IfNeeded(octetStream) : octetStream;
    }

    public static final ContentType toContentType(String str) {
        str.getClass();
        try {
            return ContentType.Companion.parse(str);
        } catch (Throwable th) {
            throw new IllegalArgumentException("Failed to parse ".concat(str), th);
        }
    }

    private static final ContentType withCharsetUTF8IfNeeded(ContentType contentType) {
        return ContentTypesKt.charset(contentType) != null ? contentType : ContentTypesKt.withCharset(contentType, C2542my.f10865b);
    }
}
