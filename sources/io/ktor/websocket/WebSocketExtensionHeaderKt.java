package io.ktor.websocket;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p000.h10;
import p000.j10;
import p000.o74;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class WebSocketExtensionHeaderKt {
    public static final List<WebSocketExtensionHeader> parseWebSocketExtensions(String str) {
        str.getClass();
        List listM8001v1 = o74.m8001v1(str, new String[]{","}, 0, 6);
        ArrayList arrayList = new ArrayList(j10.m6215t0(listM8001v1, 10));
        Iterator it = listM8001v1.iterator();
        while (it.hasNext()) {
            List listM8001v2 = o74.m8001v1((String) it.next(), new String[]{";"}, 0, 6);
            String string = o74.m7974G1((String) h10.m4361C0(listM8001v2)).toString();
            List listM4395y0 = h10.m4395y0(listM8001v2);
            ArrayList arrayList2 = new ArrayList(j10.m6215t0(listM4395y0, 10));
            Iterator it2 = listM4395y0.iterator();
            while (it2.hasNext()) {
                arrayList2.add(o74.m7974G1((String) it2.next()).toString());
            }
            arrayList.add(new WebSocketExtensionHeader(string, arrayList2));
        }
        return arrayList;
    }
}
