package io.flutter.plugins.sharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.ba1;
import p000.cj0;
import p000.h10;
import p000.ha0;
import p000.in0;
import p000.kh0;
import p000.kj0;
import p000.n32;
import p000.pa4;
import p000.qa0;
import p000.si0;
import p000.v74;
import p000.vz1;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SharedPreferencesBackend implements SharedPreferencesAsyncApi {
    private final ha0 backgroundDispatcher;
    private Context context;
    private SharedPreferencesListEncoder listEncoder;

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$clear$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$clear$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17352 extends pa4 implements ba1 {
        final /* synthetic */ List<String> $allowList;
        final /* synthetic */ SharedPreferencesPigeonOptions $options;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17352(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, List<String> list, Continuation<? super C17352> continuation) {
            super(2, continuation);
            this.$options = sharedPreferencesPigeonOptions;
            this.$allowList = list;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesBackend.this.new C17352(this.$options, this.$allowList, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C17352) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferences sharedPreferencesCreateSharedPreferences = SharedPreferencesBackend.this.createSharedPreferences(this.$options);
            SharedPreferences.Editor editorEdit = sharedPreferencesCreateSharedPreferences.edit();
            editorEdit.getClass();
            Map<String, ?> all = sharedPreferencesCreateSharedPreferences.getAll();
            all.getClass();
            ArrayList arrayList = new ArrayList();
            for (String str : all.keySet()) {
                Object obj2 = all.get(str);
                List<String> list = this.$allowList;
                if (SharedPreferencesPluginKt.preferencesFilter(str, obj2, list != null ? h10.m4391g1(list) : null)) {
                    arrayList.add(str);
                }
            }
            Iterator it = arrayList.iterator();
            it.getClass();
            while (it.hasNext()) {
                Object next = it.next();
                next.getClass();
                editorEdit.remove((String) next);
            }
            editorEdit.apply();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$getAll$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$getAll$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17362 extends pa4 implements ba1 {
        final /* synthetic */ List<String> $allowList;
        final /* synthetic */ SharedPreferencesPigeonOptions $options;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17362(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, List<String> list, Continuation<? super C17362> continuation) {
            super(2, continuation);
            this.$options = sharedPreferencesPigeonOptions;
            this.$allowList = list;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesBackend.this.new C17362(this.$options, this.$allowList, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super HashMap<String, Object>> continuation) {
            return ((C17362) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object value;
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            Map<String, ?> all = SharedPreferencesBackend.this.createSharedPreferences(this.$options).getAll();
            all.getClass();
            HashMap map = new HashMap();
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                Object value2 = entry.getValue();
                List<String> list = this.$allowList;
                if (SharedPreferencesPluginKt.preferencesFilter(key, value2, list != null ? h10.m4391g1(list) : null) && (value = entry.getValue()) != null) {
                    SharedPreferencesBackend sharedPreferencesBackend = SharedPreferencesBackend.this;
                    String key2 = entry.getKey();
                    Object objTransformPref = SharedPreferencesPluginKt.transformPref(value, sharedPreferencesBackend.listEncoder);
                    objTransformPref.getClass();
                    map.put(key2, objTransformPref);
                }
            }
            return map;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$getBool$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$getBool$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17372 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ SharedPreferencesPigeonOptions $options;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17372(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, String str, Continuation<? super C17372> continuation) {
            super(2, continuation);
            this.$options = sharedPreferencesPigeonOptions;
            this.$key = str;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesBackend.this.new C17372(this.$options, this.$key, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Boolean> continuation) {
            return ((C17372) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferences sharedPreferencesCreateSharedPreferences = SharedPreferencesBackend.this.createSharedPreferences(this.$options);
            if (sharedPreferencesCreateSharedPreferences.contains(this.$key)) {
                return Boolean.valueOf(sharedPreferencesCreateSharedPreferences.getBoolean(this.$key, true));
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$getDouble$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$getDouble$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17382 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ SharedPreferencesPigeonOptions $options;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17382(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, String str, Continuation<? super C17382> continuation) {
            super(2, continuation);
            this.$options = sharedPreferencesPigeonOptions;
            this.$key = str;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesBackend.this.new C17382(this.$options, this.$key, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Double> continuation) {
            return ((C17382) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferences sharedPreferencesCreateSharedPreferences = SharedPreferencesBackend.this.createSharedPreferences(this.$options);
            if (!sharedPreferencesCreateSharedPreferences.contains(this.$key)) {
                return null;
            }
            Object objTransformPref = SharedPreferencesPluginKt.transformPref(sharedPreferencesCreateSharedPreferences.getString(this.$key, ""), SharedPreferencesBackend.this.listEncoder);
            objTransformPref.getClass();
            return (Double) objTransformPref;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$getInt$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$getInt$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17392 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ SharedPreferencesPigeonOptions $options;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17392(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, String str, Continuation<? super C17392> continuation) {
            super(2, continuation);
            this.$options = sharedPreferencesPigeonOptions;
            this.$key = str;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesBackend.this.new C17392(this.$options, this.$key, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Long> continuation) {
            return ((C17392) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            long j;
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferences sharedPreferencesCreateSharedPreferences = SharedPreferencesBackend.this.createSharedPreferences(this.$options);
            if (!sharedPreferencesCreateSharedPreferences.contains(this.$key)) {
                return null;
            }
            try {
                j = sharedPreferencesCreateSharedPreferences.getLong(this.$key, 0L);
            } catch (ClassCastException unused) {
                j = sharedPreferencesCreateSharedPreferences.getInt(this.$key, 0);
            }
            return new Long(j);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$getKeys$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$getKeys$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17402 extends pa4 implements ba1 {
        final /* synthetic */ List<String> $allowList;
        final /* synthetic */ SharedPreferencesPigeonOptions $options;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17402(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, List<String> list, Continuation<? super C17402> continuation) {
            super(2, continuation);
            this.$options = sharedPreferencesPigeonOptions;
            this.$allowList = list;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesBackend.this.new C17402(this.$options, this.$allowList, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super List<String>> continuation) {
            return ((C17402) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            Map<String, ?> all = SharedPreferencesBackend.this.createSharedPreferences(this.$options).getAll();
            all.getClass();
            List<String> list = this.$allowList;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                String key = entry.getKey();
                key.getClass();
                if (SharedPreferencesPluginKt.preferencesFilter(key, entry.getValue(), list != null ? h10.m4391g1(list) : null)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            return h10.m4386b1(linkedHashMap.keySet());
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$getPlatformEncodedStringList$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$getPlatformEncodedStringList$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17412 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ SharedPreferencesPigeonOptions $options;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17412(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, String str, Continuation<? super C17412> continuation) {
            super(2, continuation);
            this.$options = sharedPreferencesPigeonOptions;
            this.$key = str;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesBackend.this.new C17412(this.$options, this.$key, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super List<String>> continuation) {
            return ((C17412) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            List list;
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferences sharedPreferencesCreateSharedPreferences = SharedPreferencesBackend.this.createSharedPreferences(this.$options);
            if (sharedPreferencesCreateSharedPreferences.contains(this.$key)) {
                String string = sharedPreferencesCreateSharedPreferences.getString(this.$key, "");
                string.getClass();
                if (v74.m10604R0(string, SharedPreferencesPluginKt.LIST_PREFIX, false) && !v74.m10604R0(string, SharedPreferencesPluginKt.JSON_LIST_PREFIX, false) && (list = (List) SharedPreferencesPluginKt.transformPref(sharedPreferencesCreateSharedPreferences.getString(this.$key, ""), SharedPreferencesBackend.this.listEncoder)) != null) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : list) {
                        if (obj2 instanceof String) {
                            arrayList.add(obj2);
                        }
                    }
                    return arrayList;
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$getString$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$getString$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17422 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ SharedPreferencesPigeonOptions $options;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17422(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, String str, Continuation<? super C17422> continuation) {
            super(2, continuation);
            this.$options = sharedPreferencesPigeonOptions;
            this.$key = str;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesBackend.this.new C17422(this.$options, this.$key, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super String> continuation) {
            return ((C17422) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferences sharedPreferencesCreateSharedPreferences = SharedPreferencesBackend.this.createSharedPreferences(this.$options);
            if (sharedPreferencesCreateSharedPreferences.contains(this.$key)) {
                return sharedPreferencesCreateSharedPreferences.getString(this.$key, "");
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$getStringList$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$getStringList$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17432 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ SharedPreferencesPigeonOptions $options;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17432(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, String str, Continuation<? super C17432> continuation) {
            super(2, continuation);
            this.$options = sharedPreferencesPigeonOptions;
            this.$key = str;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesBackend.this.new C17432(this.$options, this.$key, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super StringListResult> continuation) {
            return ((C17432) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferences sharedPreferencesCreateSharedPreferences = SharedPreferencesBackend.this.createSharedPreferences(this.$options);
            if (!sharedPreferencesCreateSharedPreferences.contains(this.$key)) {
                return null;
            }
            String string = sharedPreferencesCreateSharedPreferences.getString(this.$key, "");
            string.getClass();
            if (v74.m10604R0(string, SharedPreferencesPluginKt.JSON_LIST_PREFIX, false)) {
                return new StringListResult(string, StringListLookupResultType.JSON_ENCODED);
            }
            return v74.m10604R0(string, SharedPreferencesPluginKt.LIST_PREFIX, false) ? new StringListResult(null, StringListLookupResultType.PLATFORM_ENCODED) : new StringListResult(null, StringListLookupResultType.UNEXPECTED_STRING);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$setBool$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$setBool$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17442 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ SharedPreferencesPigeonOptions $options;
        final /* synthetic */ boolean $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17442(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, String str, boolean z, Continuation<? super C17442> continuation) {
            super(2, continuation);
            this.$options = sharedPreferencesPigeonOptions;
            this.$key = str;
            this.$value = z;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesBackend.this.new C17442(this.$options, this.$key, this.$value, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C17442) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferencesBackend.this.createSharedPreferences(this.$options).edit().putBoolean(this.$key, this.$value).apply();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$setDeprecatedStringList$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$setDeprecatedStringList$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17452 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ SharedPreferencesPigeonOptions $options;
        final /* synthetic */ List<String> $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17452(List<String> list, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, String str, Continuation<? super C17452> continuation) {
            super(2, continuation);
            this.$value = list;
            this.$options = sharedPreferencesPigeonOptions;
            this.$key = str;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesBackend.this.new C17452(this.$value, this.$options, this.$key, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C17452) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferencesBackend.this.createSharedPreferences(this.$options).edit().putString(this.$key, n32.m7632h(SharedPreferencesPluginKt.LIST_PREFIX, SharedPreferencesBackend.this.listEncoder.encode(this.$value))).apply();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$setDouble$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$setDouble$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17462 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ SharedPreferencesPigeonOptions $options;
        final /* synthetic */ double $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17462(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, String str, double d, Continuation<? super C17462> continuation) {
            super(2, continuation);
            this.$options = sharedPreferencesPigeonOptions;
            this.$key = str;
            this.$value = d;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesBackend.this.new C17462(this.$options, this.$key, this.$value, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C17462) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferencesBackend.this.createSharedPreferences(this.$options).edit().putString(this.$key, SharedPreferencesPluginKt.DOUBLE_PREFIX + this.$value).apply();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$setEncodedStringList$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$setEncodedStringList$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17472 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ SharedPreferencesPigeonOptions $options;
        final /* synthetic */ String $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17472(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, String str, String str2, Continuation<? super C17472> continuation) {
            super(2, continuation);
            this.$options = sharedPreferencesPigeonOptions;
            this.$key = str;
            this.$value = str2;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesBackend.this.new C17472(this.$options, this.$key, this.$value, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C17472) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferencesBackend.this.createSharedPreferences(this.$options).edit().putString(this.$key, this.$value).apply();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$setInt$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$setInt$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17482 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ SharedPreferencesPigeonOptions $options;
        final /* synthetic */ long $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17482(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, String str, long j, Continuation<? super C17482> continuation) {
            super(2, continuation);
            this.$options = sharedPreferencesPigeonOptions;
            this.$key = str;
            this.$value = j;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesBackend.this.new C17482(this.$options, this.$key, this.$value, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C17482) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferencesBackend.this.createSharedPreferences(this.$options).edit().putLong(this.$key, this.$value).apply();
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$setString$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesBackend$setString$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17492 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ SharedPreferencesPigeonOptions $options;
        final /* synthetic */ String $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17492(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, String str, String str2, Continuation<? super C17492> continuation) {
            super(2, continuation);
            this.$options = sharedPreferencesPigeonOptions;
            this.$key = str;
            this.$value = str2;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesBackend.this.new C17492(this.$options, this.$key, this.$value, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C17492) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferencesBackend.this.createSharedPreferences(this.$options).edit().putString(this.$key, this.$value).apply();
            return Unit.INSTANCE;
        }
    }

    public SharedPreferencesBackend(Context context, SharedPreferencesListEncoder sharedPreferencesListEncoder) {
        context.getClass();
        sharedPreferencesListEncoder.getClass();
        this.context = context;
        this.listEncoder = sharedPreferencesListEncoder;
        kj0 kj0Var = in0.f7320a;
        this.backgroundDispatcher = cj0.f2297b.mo1983L(1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences createSharedPreferences(SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions) {
        String fileName = sharedPreferencesPigeonOptions.getFileName();
        Context context = this.context;
        if (fileName != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences(sharedPreferencesPigeonOptions.getFileName(), 0);
            sharedPreferences.getClass();
            return sharedPreferences;
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
        sharedPreferences2.getClass();
        return sharedPreferences2;
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object clear(List<String> list, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Unit> continuation) throws Throwable {
        Object objM11678K = ym4.m11678K(this.backgroundDispatcher, new C17352(sharedPreferencesPigeonOptions, list, null), continuation);
        return objM11678K == vz1.getCOROUTINE_SUSPENDED() ? objM11678K : Unit.INSTANCE;
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object getAll(List<String> list, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Map<String, ? extends Object>> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17362(sharedPreferencesPigeonOptions, list, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object getBool(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Boolean> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17372(sharedPreferencesPigeonOptions, str, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object getDouble(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Double> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17382(sharedPreferencesPigeonOptions, str, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object getInt(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Long> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17392(sharedPreferencesPigeonOptions, str, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object getKeys(List<String> list, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super List<String>> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17402(sharedPreferencesPigeonOptions, list, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object getPlatformEncodedStringList(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super List<String>> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17412(sharedPreferencesPigeonOptions, str, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object getString(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super String> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17422(sharedPreferencesPigeonOptions, str, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object getStringList(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super StringListResult> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17432(sharedPreferencesPigeonOptions, str, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object setBool(String str, boolean z, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Unit> continuation) throws Throwable {
        Object objM11678K = ym4.m11678K(this.backgroundDispatcher, new C17442(sharedPreferencesPigeonOptions, str, z, null), continuation);
        return objM11678K == vz1.getCOROUTINE_SUSPENDED() ? objM11678K : Unit.INSTANCE;
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object setDeprecatedStringList(String str, List<String> list, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Unit> continuation) throws Throwable {
        Object objM11678K = ym4.m11678K(this.backgroundDispatcher, new C17452(list, sharedPreferencesPigeonOptions, str, null), continuation);
        return objM11678K == vz1.getCOROUTINE_SUSPENDED() ? objM11678K : Unit.INSTANCE;
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object setDouble(String str, double d, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Unit> continuation) throws Throwable {
        Object objM11678K = ym4.m11678K(this.backgroundDispatcher, new C17462(sharedPreferencesPigeonOptions, str, d, null), continuation);
        return objM11678K == vz1.getCOROUTINE_SUSPENDED() ? objM11678K : Unit.INSTANCE;
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object setEncodedStringList(String str, String str2, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Unit> continuation) throws Throwable {
        Object objM11678K = ym4.m11678K(this.backgroundDispatcher, new C17472(sharedPreferencesPigeonOptions, str, str2, null), continuation);
        return objM11678K == vz1.getCOROUTINE_SUSPENDED() ? objM11678K : Unit.INSTANCE;
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object setInt(String str, long j, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Unit> continuation) throws Throwable {
        Object objM11678K = ym4.m11678K(this.backgroundDispatcher, new C17482(sharedPreferencesPigeonOptions, str, j, null), continuation);
        return objM11678K == vz1.getCOROUTINE_SUSPENDED() ? objM11678K : Unit.INSTANCE;
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object setString(String str, String str2, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Unit> continuation) throws Throwable {
        Object objM11678K = ym4.m11678K(this.backgroundDispatcher, new C17492(sharedPreferencesPigeonOptions, str, str2, null), continuation);
        return objM11678K == vz1.getCOROUTINE_SUSPENDED() ? objM11678K : Unit.INSTANCE;
    }

    public /* synthetic */ SharedPreferencesBackend(Context context, SharedPreferencesListEncoder sharedPreferencesListEncoder, int i, si0 si0Var) {
        this(context, (i & 2) != 0 ? new ListEncoder() : sharedPreferencesListEncoder);
    }
}
