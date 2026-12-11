package io.flutter.plugins.sharedpreferences;

import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public interface SharedPreferencesApi {
    Object clear(String str, List<String> list, Continuation<? super Boolean> continuation);

    Object getAll(String str, List<String> list, Continuation<? super Map<String, ? extends Object>> continuation);

    Object remove(String str, Continuation<? super Boolean> continuation);

    Object setBool(String str, boolean z, Continuation<? super Boolean> continuation);

    Object setDeprecatedStringList(String str, List<String> list, Continuation<? super Boolean> continuation);

    Object setDouble(String str, double d, Continuation<? super Boolean> continuation);

    Object setEncodedStringList(String str, String str2, Continuation<? super Boolean> continuation);

    Object setInt(String str, long j, Continuation<? super Boolean> continuation);

    Object setString(String str, String str2, Continuation<? super Boolean> continuation);
}
