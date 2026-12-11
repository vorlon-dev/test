package io.ktor.client.plugins.cookies;

import io.ktor.http.Cookie;
import io.ktor.http.Url;
import java.io.Closeable;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface CookiesStorage extends Closeable {
    Object addCookie(Url url, Cookie cookie, Continuation<? super Unit> continuation);

    Object get(Url url, Continuation<? super List<Cookie>> continuation);
}
