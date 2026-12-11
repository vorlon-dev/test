package io.flutter.plugins.sharedpreferences;

import android.content.Context;
import java.util.Set;
import p000.bh3;
import p000.dl3;
import p000.q42;
import p000.v74;
import p000.vf0;
import p000.yk3;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SharedPreferencesPluginKt {
    private static final String DATA_STORE_INSTANCE_NAME = "data_store";
    public static final String DOUBLE_PREFIX = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBEb3VibGUu";
    public static final String JSON_LIST_PREFIX = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu!";
    public static final String LIST_PREFIX = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBhIGxpc3Qu";
    private static final String SHARED_PREFERENCES_INSTANCE_NAME = "shared_preferences";
    public static final String TAG = "SharedPreferencesPlugin";
    static final /* synthetic */ q42[] $$delegatedProperties = {new bh3(SharedPreferencesPluginKt.class, "sharedPreferencesDataStore", "getSharedPreferencesDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 1)};
    public static final String SHARED_PREFERENCES_NAME = "FlutterSharedPreferences";
    private static final dl3 sharedPreferencesDataStore$delegate = yk3.m11650m(SHARED_PREFERENCES_NAME, null, null, 14);

    public static final vf0 getSharedPreferencesDataStore(Context context) {
        context.getClass();
        return (vf0) sharedPreferencesDataStore$delegate.getValue(context, $$delegatedProperties[0]);
    }

    public static final boolean preferencesFilter(String str, Object obj, Set<String> set) {
        str.getClass();
        if (set == null) {
            return (obj instanceof Boolean) || (obj instanceof Long) || (obj instanceof String) || (obj instanceof Double);
        }
        return set.contains(str);
    }

    public static final Object transformPref(Object obj, SharedPreferencesListEncoder sharedPreferencesListEncoder) {
        sharedPreferencesListEncoder.getClass();
        if (!(obj instanceof String)) {
            return obj;
        }
        String str = (String) obj;
        if (v74.m10604R0(str, LIST_PREFIX, false)) {
            return v74.m10604R0(str, JSON_LIST_PREFIX, false) ? obj : sharedPreferencesListEncoder.decode(str.substring(40));
        }
        return v74.m10604R0(str, DOUBLE_PREFIX, false) ? Double.valueOf(Double.parseDouble(str.substring(40))) : obj;
    }
}
