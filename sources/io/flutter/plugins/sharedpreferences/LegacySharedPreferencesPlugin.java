package io.flutter.plugins.sharedpreferences;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.C2465le;
import p000.ba1;
import p000.bb4;
import p000.cj0;
import p000.gu0;
import p000.h10;
import p000.ha0;
import p000.in0;
import p000.kh0;
import p000.kj0;
import p000.nz1;
import p000.pa4;
import p000.qa0;
import p000.qg1;
import p000.si0;
import p000.tg2;
import p000.v74;
import p000.vz1;
import p000.w52;
import p000.ym4;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class LegacySharedPreferencesPlugin implements FlutterPlugin, SharedPreferencesApi {
    private static final String BIG_INTEGER_PREFIX = "VGhpcyBpcyB0aGUgcHJlZml4IGZvciBCaWdJbnRlZ2Vy";
    public static final Companion Companion = new Companion(null);
    private final ha0 backgroundDispatcher;
    private Context context;
    private final SharedPreferencesListEncoder listEncoder;
    private final w52 preferences$delegate;

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class ListEncoder implements SharedPreferencesListEncoder {
        @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesListEncoder
        public List<String> decode(String str) {
            str.getClass();
            try {
                Object object = new StringListObjectInputStream(new ByteArrayInputStream(Base64.decode(str, 0))).readObject();
                object.getClass();
                return (List) object;
            } catch (IOException e) {
                qg1.m9205m(e);
                return null;
            } catch (ClassNotFoundException e2) {
                qg1.m9205m(e2);
                return null;
            }
        }

        @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesListEncoder
        public String encode(List<String> list) {
            list.getClass();
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                objectOutputStream.writeObject(list);
                objectOutputStream.flush();
                String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                strEncodeToString.getClass();
                return strEncodeToString;
            } catch (IOException e) {
                qg1.m9205m(e);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$clear$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$clear$2", m6770f = "LegacySharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17012 extends pa4 implements ba1 {
        final /* synthetic */ List<String> $allowList;
        final /* synthetic */ String $prefix;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17012(List<String> list, String str, Continuation<? super C17012> continuation) {
            super(2, continuation);
            this.$allowList = list;
            this.$prefix = str;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LegacySharedPreferencesPlugin.this.new C17012(this.$allowList, this.$prefix, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Boolean> continuation) {
            return ((C17012) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferences.Editor editorEdit = LegacySharedPreferencesPlugin.this.getPreferences().edit();
            List<String> list = this.$allowList;
            Set setM4391g1 = list != null ? h10.m4391g1(list) : null;
            Set<String> setKeySet = LegacySharedPreferencesPlugin.this.getPreferences().getAll().keySet();
            String str = this.$prefix;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : setKeySet) {
                String str2 = (String) obj2;
                str2.getClass();
                if (v74.m10604R0(str2, str, false) && (setM4391g1 == null || setM4391g1.contains(str2))) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                editorEdit.remove((String) it.next());
            }
            return Boolean.valueOf(editorEdit.commit());
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$getAll$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$getAll$2", m6770f = "LegacySharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17022 extends pa4 implements ba1 {
        final /* synthetic */ List<String> $allowList;
        final /* synthetic */ String $prefix;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17022(String str, List<String> list, Continuation<? super C17022> continuation) {
            super(2, continuation);
            this.$prefix = str;
            this.$allowList = list;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LegacySharedPreferencesPlugin.this.new C17022(this.$prefix, this.$allowList, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Map<String, ? extends Object>> continuation) {
            return ((C17022) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            LegacySharedPreferencesPlugin legacySharedPreferencesPlugin = LegacySharedPreferencesPlugin.this;
            String str = this.$prefix;
            List<String> list = this.$allowList;
            return legacySharedPreferencesPlugin.getAllPrefs(str, list != null ? h10.m4391g1(list) : null);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$remove$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$remove$2", m6770f = "LegacySharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17032 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17032(String str, Continuation<? super C17032> continuation) {
            super(2, continuation);
            this.$key = str;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LegacySharedPreferencesPlugin.this.new C17032(this.$key, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Boolean> continuation) {
            return ((C17032) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                AbstractC2425a.m6890b(obj);
                return Boolean.valueOf(LegacySharedPreferencesPlugin.this.getPreferences().edit().remove(this.$key).commit());
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$setBool$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$setBool$2", m6770f = "LegacySharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17042 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ boolean $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17042(String str, boolean z, Continuation<? super C17042> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$value = z;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LegacySharedPreferencesPlugin.this.new C17042(this.$key, this.$value, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Boolean> continuation) {
            return ((C17042) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                AbstractC2425a.m6890b(obj);
                return Boolean.valueOf(LegacySharedPreferencesPlugin.this.getPreferences().edit().putBoolean(this.$key, this.$value).commit());
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$setDeprecatedStringList$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$setDeprecatedStringList$2", m6770f = "LegacySharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17052 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ List<String> $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17052(String str, List<String> list, Continuation<? super C17052> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$value = list;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LegacySharedPreferencesPlugin.this.new C17052(this.$key, this.$value, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Boolean> continuation) {
            return ((C17052) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            return Boolean.valueOf(LegacySharedPreferencesPlugin.this.getPreferences().edit().putString(this.$key, SharedPreferencesPluginKt.LIST_PREFIX + LegacySharedPreferencesPlugin.this.listEncoder.encode(this.$value)).commit());
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$setDouble$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$setDouble$2", m6770f = "LegacySharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17062 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ double $value;
        int label;
        final /* synthetic */ LegacySharedPreferencesPlugin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17062(double d, LegacySharedPreferencesPlugin legacySharedPreferencesPlugin, String str, Continuation<? super C17062> continuation) {
            super(2, continuation);
            this.$value = d;
            this.this$0 = legacySharedPreferencesPlugin;
            this.$key = str;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17062(this.$value, this.this$0, this.$key, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Boolean> continuation) {
            return ((C17062) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            String strValueOf = String.valueOf(this.$value);
            return Boolean.valueOf(this.this$0.getPreferences().edit().putString(this.$key, SharedPreferencesPluginKt.DOUBLE_PREFIX + strValueOf).commit());
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$setEncodedStringList$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$setEncodedStringList$2", m6770f = "LegacySharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17072 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ String $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17072(String str, String str2, Continuation<? super C17072> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$value = str2;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LegacySharedPreferencesPlugin.this.new C17072(this.$key, this.$value, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Boolean> continuation) {
            return ((C17072) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                AbstractC2425a.m6890b(obj);
                return Boolean.valueOf(LegacySharedPreferencesPlugin.this.getPreferences().edit().putString(this.$key, this.$value).commit());
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$setInt$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$setInt$2", m6770f = "LegacySharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17082 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ long $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17082(String str, long j, Continuation<? super C17082> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$value = j;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LegacySharedPreferencesPlugin.this.new C17082(this.$key, this.$value, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Boolean> continuation) {
            return ((C17082) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                AbstractC2425a.m6890b(obj);
                return Boolean.valueOf(LegacySharedPreferencesPlugin.this.getPreferences().edit().putLong(this.$key, this.$value).commit());
            }
            C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$setString$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.LegacySharedPreferencesPlugin$setString$2", m6770f = "LegacySharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17092 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ String $value;
        int label;
        final /* synthetic */ LegacySharedPreferencesPlugin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17092(String str, LegacySharedPreferencesPlugin legacySharedPreferencesPlugin, String str2, Continuation<? super C17092> continuation) {
            super(2, continuation);
            this.$value = str;
            this.this$0 = legacySharedPreferencesPlugin;
            this.$key = str2;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17092(this.$value, this.this$0, this.$key, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Boolean> continuation) {
            return ((C17092) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            if (!v74.m10604R0(this.$value, SharedPreferencesPluginKt.LIST_PREFIX, false) && !v74.m10604R0(this.$value, LegacySharedPreferencesPlugin.BIG_INTEGER_PREFIX, false) && !v74.m10604R0(this.$value, SharedPreferencesPluginKt.DOUBLE_PREFIX, false)) {
                return Boolean.valueOf(this.this$0.getPreferences().edit().putString(this.$key, this.$value).commit());
            }
            gu0.m4315f("StorageError: This string cannot be stored as it clashes with special identifier prefixes");
            return null;
        }
    }

    public LegacySharedPreferencesPlugin(SharedPreferencesListEncoder sharedPreferencesListEncoder) {
        sharedPreferencesListEncoder.getClass();
        this.listEncoder = sharedPreferencesListEncoder;
        this.preferences$delegate = new bb4(new C2465le(this, 8));
        kj0 kj0Var = in0.f7320a;
        this.backgroundDispatcher = cj0.f2297b.mo1983L(1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Map<String, Object> getAllPrefs(String str, Set<String> set) {
        tg2 tg2Var = new tg2();
        Map<String, ?> all = getPreferences().getAll();
        all.getClass();
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            key.getClass();
            if (v74.m10604R0(key, str, false) && value != null && (set == null || set.contains(key))) {
                tg2Var.put(key, transformPref(key, value));
            }
        }
        return tg2Var.m10025b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SharedPreferences getPreferences() {
        Object value = this.preferences$delegate.getValue();
        value.getClass();
        return (SharedPreferences) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SharedPreferences preferences_delegate$lambda$0(LegacySharedPreferencesPlugin legacySharedPreferencesPlugin) {
        Context context = legacySharedPreferencesPlugin.context;
        if (context != null) {
            return context.getSharedPreferences(SharedPreferencesPluginKt.SHARED_PREFERENCES_NAME, 0);
        }
        nz1.m7896L("context");
        throw null;
    }

    private final void setUp(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        applicationContext.getClass();
        this.context = applicationContext;
        try {
            SharedPreferencesApiRegistrar.register$default(new SharedPreferencesApiRegistrar(), this, flutterPluginBinding, (String) null, 4, (Object) null);
        } catch (Exception e) {
            Log.e(SharedPreferencesPluginKt.TAG, "Received exception while setting up SharedPreferencesPlugin", e);
        }
    }

    private final Object transformPref(String str, Object obj) {
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (v74.m10604R0(str2, SharedPreferencesPluginKt.LIST_PREFIX, false)) {
                return v74.m10604R0(str2, SharedPreferencesPluginKt.JSON_LIST_PREFIX, false) ? obj : this.listEncoder.decode(str2.substring(40));
            }
            if (v74.m10604R0(str2, BIG_INTEGER_PREFIX, false)) {
                return new BigInteger(str2.substring(44), 36);
            }
            return v74.m10604R0(str2, SharedPreferencesPluginKt.DOUBLE_PREFIX, false) ? Double.valueOf(Double.parseDouble(str2.substring(40))) : obj;
        }
        if (!(obj instanceof Set)) {
            return obj;
        }
        List<String> listM4386b1 = h10.m4386b1((Set) obj);
        getPreferences().edit().remove(str).putString(str, SharedPreferencesPluginKt.LIST_PREFIX + this.listEncoder.encode(listM4386b1)).apply();
        return listM4386b1;
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesApi
    public Object clear(String str, List<String> list, Continuation<? super Boolean> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17012(list, str, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesApi
    public Object getAll(String str, List<String> list, Continuation<? super Map<String, ? extends Object>> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17022(str, list, null), continuation);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        setUp(flutterPluginBinding);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        SharedPreferencesApiRegistrar.unregister$default(new SharedPreferencesApiRegistrar(), this, flutterPluginBinding, (String) null, 4, (Object) null);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesApi
    public Object remove(String str, Continuation<? super Boolean> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17032(str, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesApi
    public Object setBool(String str, boolean z, Continuation<? super Boolean> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17042(str, z, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesApi
    public Object setDeprecatedStringList(String str, List<String> list, Continuation<? super Boolean> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17052(str, list, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesApi
    public Object setDouble(String str, double d, Continuation<? super Boolean> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17062(d, this, str, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesApi
    public Object setEncodedStringList(String str, String str2, Continuation<? super Boolean> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17072(str, str2, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesApi
    public Object setInt(String str, long j, Continuation<? super Boolean> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17082(str, j, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesApi
    public Object setString(String str, String str2, Continuation<? super Boolean> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17092(str2, this, str, null), continuation);
    }

    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    public static final class Companion {
        public /* synthetic */ Companion(si0 si0Var) {
            this();
        }

        private Companion() {
        }
    }

    public LegacySharedPreferencesPlugin() {
        this(new ListEncoder());
    }
}
