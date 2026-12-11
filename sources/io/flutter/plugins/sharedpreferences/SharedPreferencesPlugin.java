package io.flutter.plugins.sharedpreferences;

import android.content.Context;
import android.util.Log;
import androidx.media3.extractor.p003ts.TsExtractor;
import io.flutter.embedding.engine.plugins.FlutterPlugin;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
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
import p000.nz1;
import p000.oq4;
import p000.pa4;
import p000.qa0;
import p000.tx3;
import p000.v74;
import p000.vf0;
import p000.vz1;
import p000.xe3;
import p000.xq2;
import p000.ym4;
import p000.z80;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
public final class SharedPreferencesPlugin implements FlutterPlugin, SharedPreferencesAsyncApi {
    private SharedPreferencesBackend backend;
    private final ha0 backgroundDispatcher;
    private Context context;
    private LegacySharedPreferencesPlugin legacyPlugin;
    private SharedPreferencesListEncoder listEncoder;

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$clear$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin", m6770f = "SharedPreferencesPlugin.kt", m6771l = {157}, m6772m = "clear", m6773v = 2)
    public static final class C17501 extends z80 {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C17501(Continuation<? super C17501> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesPlugin.this.clear(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$clear$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$clear$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {158}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17512 extends pa4 implements ba1 {
        final /* synthetic */ List<String> $allowList;
        int label;

        /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$clear$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$clear$2$1", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
        public static final class AnonymousClass1 extends pa4 implements ba1 {
            final /* synthetic */ List<String> $allowList;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(List<String> list, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$allowList = list;
            }

            @Override // p000.AbstractC2620on
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$allowList, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // p000.ba1
            public final Object invoke(xq2 xq2Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(xq2Var, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // p000.AbstractC2620on
            public final Object invokeSuspend(Object obj) {
                xq2 xq2Var = (xq2) this.L$0;
                vz1.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                List<String> list = this.$allowList;
                if (list != null) {
                    for (String str : list) {
                        str.getClass();
                        xq2Var.m11370d(new xe3(str));
                    }
                } else {
                    xq2Var.m11368b();
                    xq2Var.f19120a.clear();
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17512(List<String> list, Continuation<? super C17512> continuation) {
            super(2, continuation);
            this.$allowList = list;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesPlugin.this.new C17512(this.$allowList, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super xq2> continuation) {
            return ((C17512) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    AbstractC2425a.m6890b(obj);
                    return obj;
                }
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            Context context = SharedPreferencesPlugin.this.context;
            if (context == null) {
                nz1.m7896L("context");
                throw null;
            }
            vf0 sharedPreferencesDataStore = SharedPreferencesPluginKt.getSharedPreferencesDataStore(context);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$allowList, null);
            this.label = 1;
            Object objM10183k = tx3.m10183k(sharedPreferencesDataStore, anonymousClass1, this);
            return objM10183k == coroutine_suspended ? coroutine_suspended : objM10183k;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$dataStoreSetString$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin", m6770f = "SharedPreferencesPlugin.kt", m6771l = {110}, m6772m = "dataStoreSetString", m6773v = 2)
    public static final class C17521 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C17521(Continuation<? super C17521> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesPlugin.this.dataStoreSetString(null, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$dataStoreSetString$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$dataStoreSetString$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17532 extends pa4 implements ba1 {
        final /* synthetic */ xe3 $stringKey;
        final /* synthetic */ String $value;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17532(xe3 xe3Var, String str, Continuation<? super C17532> continuation) {
            super(2, continuation);
            this.$stringKey = xe3Var;
            this.$value = str;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C17532 c17532 = new C17532(this.$stringKey, this.$value, continuation);
            c17532.L$0 = obj;
            return c17532;
        }

        @Override // p000.ba1
        public final Object invoke(xq2 xq2Var, Continuation<? super Unit> continuation) {
            return ((C17532) create(xq2Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            xq2 xq2Var = (xq2) this.L$0;
            vz1.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            xq2Var.m11371e(this.$stringKey, this.$value);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getAll$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getAll$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {173}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17542 extends pa4 implements ba1 {
        final /* synthetic */ List<String> $allowList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17542(List<String> list, Continuation<? super C17542> continuation) {
            super(2, continuation);
            this.$allowList = list;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesPlugin.this.new C17542(this.$allowList, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Map<String, ? extends Object>> continuation) {
            return ((C17542) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    AbstractC2425a.m6890b(obj);
                    return obj;
                }
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
            SharedPreferencesPlugin sharedPreferencesPlugin = SharedPreferencesPlugin.this;
            List<String> list = this.$allowList;
            this.label = 1;
            Object prefs = sharedPreferencesPlugin.getPrefs(list, this);
            return prefs == coroutine_suspended ? coroutine_suspended : prefs;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getBool$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getBool$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {194}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17552 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ SharedPreferencesPlugin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17552(String str, SharedPreferencesPlugin sharedPreferencesPlugin, Continuation<? super C17552> continuation) {
            super(2, continuation);
            this.$key = str;
            this.this$0 = sharedPreferencesPlugin;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17552(this.$key, this.this$0, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Boolean> continuation) {
            return ((C17552) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            AbstractC2425a.m6890b(obj);
            String str = this.$key;
            str.getClass();
            xe3 xe3Var = new xe3(str);
            Context context = this.this$0.context;
            if (context == null) {
                nz1.m7896L("context");
                throw null;
            }
            SharedPreferencesPlugin$getBool$2$invokeSuspend$$inlined$map$1 sharedPreferencesPlugin$getBool$2$invokeSuspend$$inlined$map$1 = new SharedPreferencesPlugin$getBool$2$invokeSuspend$$inlined$map$1(SharedPreferencesPluginKt.getSharedPreferencesDataStore(context).getData(), xe3Var);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            Object objM8602l = oq4.m8602l(sharedPreferencesPlugin$getBool$2$invokeSuspend$$inlined$map$1, this);
            return objM8602l == coroutine_suspended ? coroutine_suspended : objM8602l;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getDouble$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {205}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17582 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ SharedPreferencesPlugin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17582(String str, SharedPreferencesPlugin sharedPreferencesPlugin, Continuation<? super C17582> continuation) {
            super(2, continuation);
            this.$key = str;
            this.this$0 = sharedPreferencesPlugin;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17582(this.$key, this.this$0, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Double> continuation) {
            return ((C17582) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            AbstractC2425a.m6890b(obj);
            String str = this.$key;
            str.getClass();
            xe3 xe3Var = new xe3(str);
            Context context = this.this$0.context;
            if (context == null) {
                nz1.m7896L("context");
                throw null;
            }
            SharedPreferencesPlugin$getDouble$2$invokeSuspend$$inlined$map$1 sharedPreferencesPlugin$getDouble$2$invokeSuspend$$inlined$map$1 = new SharedPreferencesPlugin$getDouble$2$invokeSuspend$$inlined$map$1(SharedPreferencesPluginKt.getSharedPreferencesDataStore(context).getData(), xe3Var, this.this$0);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            Object objM8602l = oq4.m8602l(sharedPreferencesPlugin$getDouble$2$invokeSuspend$$inlined$map$1, this);
            return objM8602l == coroutine_suspended ? coroutine_suspended : objM8602l;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getInt$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getInt$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {183}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17612 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ SharedPreferencesPlugin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17612(String str, SharedPreferencesPlugin sharedPreferencesPlugin, Continuation<? super C17612> continuation) {
            super(2, continuation);
            this.$key = str;
            this.this$0 = sharedPreferencesPlugin;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17612(this.$key, this.this$0, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Long> continuation) {
            return ((C17612) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            AbstractC2425a.m6890b(obj);
            String str = this.$key;
            str.getClass();
            xe3 xe3Var = new xe3(str);
            Context context = this.this$0.context;
            if (context == null) {
                nz1.m7896L("context");
                throw null;
            }
            SharedPreferencesPlugin$getInt$2$invokeSuspend$$inlined$map$1 sharedPreferencesPlugin$getInt$2$invokeSuspend$$inlined$map$1 = new SharedPreferencesPlugin$getInt$2$invokeSuspend$$inlined$map$1(SharedPreferencesPluginKt.getSharedPreferencesDataStore(context).getData(), xe3Var);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            Object objM8602l = oq4.m8602l(sharedPreferencesPlugin$getInt$2$invokeSuspend$$inlined$map$1, this);
            return objM8602l == coroutine_suspended ? coroutine_suspended : objM8602l;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getKeys$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getKeys$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {261}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17642 extends pa4 implements ba1 {
        final /* synthetic */ List<String> $allowList;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17642(List<String> list, Continuation<? super C17642> continuation) {
            super(2, continuation);
            this.$allowList = list;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesPlugin.this.new C17642(this.$allowList, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super List<String>> continuation) {
            return ((C17642) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                SharedPreferencesPlugin sharedPreferencesPlugin = SharedPreferencesPlugin.this;
                List<String> list = this.$allowList;
                this.label = 1;
                obj = sharedPreferencesPlugin.getPrefs(list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return h10.m4386b1(((Map) obj).keySet());
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getPlatformEncodedStringList$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getPlatformEncodedStringList$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {245}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17652 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ SharedPreferencesPigeonOptions $options;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17652(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super C17652> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$options = sharedPreferencesPigeonOptions;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesPlugin.this.new C17652(this.$key, this.$options, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super List<String>> continuation) {
            return ((C17652) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            List list;
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                SharedPreferencesPlugin sharedPreferencesPlugin = SharedPreferencesPlugin.this;
                String str = this.$key;
                SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions = this.$options;
                this.label = 1;
                obj = sharedPreferencesPlugin.getString(str, sharedPreferencesPigeonOptions, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            String str2 = (String) obj;
            if (str2 != null) {
                SharedPreferencesPlugin sharedPreferencesPlugin2 = SharedPreferencesPlugin.this;
                if (!v74.m10604R0(str2, SharedPreferencesPluginKt.JSON_LIST_PREFIX, false) && v74.m10604R0(str2, SharedPreferencesPluginKt.LIST_PREFIX, false) && (list = (List) SharedPreferencesPluginKt.transformPref(str2, sharedPreferencesPlugin2.listEncoder)) != null) {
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

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getPrefs$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin", m6770f = "SharedPreferencesPlugin.kt", m6771l = {267, 269}, m6772m = "getPrefs", m6773v = 2)
    public static final class C17661 extends z80 {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        public C17661(Continuation<? super C17661> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesPlugin.this.getPrefs(null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getString$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getString$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {216}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17672 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ SharedPreferencesPlugin this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17672(String str, SharedPreferencesPlugin sharedPreferencesPlugin, Continuation<? super C17672> continuation) {
            super(2, continuation);
            this.$key = str;
            this.this$0 = sharedPreferencesPlugin;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17672(this.$key, this.this$0, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super String> continuation) {
            return ((C17672) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            AbstractC2425a.m6890b(obj);
            String str = this.$key;
            str.getClass();
            xe3 xe3Var = new xe3(str);
            Context context = this.this$0.context;
            if (context == null) {
                nz1.m7896L("context");
                throw null;
            }
            SharedPreferencesPlugin$getString$2$invokeSuspend$$inlined$map$1 sharedPreferencesPlugin$getString$2$invokeSuspend$$inlined$map$1 = new SharedPreferencesPlugin$getString$2$invokeSuspend$$inlined$map$1(SharedPreferencesPluginKt.getSharedPreferencesDataStore(context).getData(), xe3Var);
            this.L$0 = null;
            this.L$1 = null;
            this.label = 1;
            Object objM8602l = oq4.m8602l(sharedPreferencesPlugin$getString$2$invokeSuspend$$inlined$map$1, this);
            return objM8602l == coroutine_suspended ? coroutine_suspended : objM8602l;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getStringList$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getStringList$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {225}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17702 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ SharedPreferencesPigeonOptions $options;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17702(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super C17702> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$options = sharedPreferencesPigeonOptions;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesPlugin.this.new C17702(this.$key, this.$options, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super StringListResult> continuation) {
            return ((C17702) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                SharedPreferencesPlugin sharedPreferencesPlugin = SharedPreferencesPlugin.this;
                String str = this.$key;
                SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions = this.$options;
                this.label = 1;
                obj = sharedPreferencesPlugin.getString(str, sharedPreferencesPigeonOptions, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            String str2 = (String) obj;
            if (str2 == null) {
                return null;
            }
            if (v74.m10604R0(str2, SharedPreferencesPluginKt.JSON_LIST_PREFIX, false)) {
                return new StringListResult(str2, StringListLookupResultType.JSON_ENCODED);
            }
            return v74.m10604R0(str2, SharedPreferencesPluginKt.LIST_PREFIX, false) ? new StringListResult(null, StringListLookupResultType.PLATFORM_ENCODED) : new StringListResult(null, StringListLookupResultType.UNEXPECTED_STRING);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setBool$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin", m6770f = "SharedPreferencesPlugin.kt", m6771l = {93}, m6772m = "setBool", m6773v = 2)
    public static final class C17751 extends z80 {
        Object L$0;
        Object L$1;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public C17751(Continuation<? super C17751> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesPlugin.this.setBool(null, false, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setBool$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setBool$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {95}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17762 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ boolean $value;
        Object L$0;
        int label;
        final /* synthetic */ SharedPreferencesPlugin this$0;

        /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setBool$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setBool$2$1", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
        public static final class AnonymousClass1 extends pa4 implements ba1 {
            final /* synthetic */ xe3 $boolKey;
            final /* synthetic */ boolean $value;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(xe3 xe3Var, boolean z, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$boolKey = xe3Var;
                this.$value = z;
            }

            @Override // p000.AbstractC2620on
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$boolKey, this.$value, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // p000.ba1
            public final Object invoke(xq2 xq2Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(xq2Var, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // p000.AbstractC2620on
            public final Object invokeSuspend(Object obj) {
                xq2 xq2Var = (xq2) this.L$0;
                vz1.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                xq2Var.m11371e(this.$boolKey, Boolean.valueOf(this.$value));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17762(String str, SharedPreferencesPlugin sharedPreferencesPlugin, boolean z, Continuation<? super C17762> continuation) {
            super(2, continuation);
            this.$key = str;
            this.this$0 = sharedPreferencesPlugin;
            this.$value = z;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17762(this.$key, this.this$0, this.$value, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super xq2> continuation) {
            return ((C17762) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            AbstractC2425a.m6890b(obj);
            String str = this.$key;
            str.getClass();
            xe3 xe3Var = new xe3(str);
            Context context = this.this$0.context;
            if (context == null) {
                nz1.m7896L("context");
                throw null;
            }
            vf0 sharedPreferencesDataStore = SharedPreferencesPluginKt.getSharedPreferencesDataStore(context);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(xe3Var, this.$value, null);
            this.L$0 = null;
            this.label = 1;
            Object objM10183k = tx3.m10183k(sharedPreferencesDataStore, anonymousClass1, this);
            return objM10183k == coroutine_suspended ? coroutine_suspended : objM10183k;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDeprecatedStringList$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDeprecatedStringList$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {151}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17772 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ List<String> $value;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17772(List<String> list, String str, Continuation<? super C17772> continuation) {
            super(2, continuation);
            this.$value = list;
            this.$key = str;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesPlugin.this.new C17772(this.$value, this.$key, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C17772) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                String strM7632h = n32.m7632h(SharedPreferencesPluginKt.LIST_PREFIX, SharedPreferencesPlugin.this.listEncoder.encode(this.$value));
                SharedPreferencesPlugin sharedPreferencesPlugin = SharedPreferencesPlugin.this;
                String str = this.$key;
                this.L$0 = null;
                this.label = 1;
                if (sharedPreferencesPlugin.dataStoreSetString(str, strM7632h, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin", m6770f = "SharedPreferencesPlugin.kt", m6771l = {127}, m6772m = "setDouble", m6773v = 2)
    public static final class C17781 extends z80 {
        double D$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C17781(Continuation<? super C17781> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesPlugin.this.setDouble(null, 0.0d, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {TsExtractor.TS_STREAM_TYPE_AC3}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17792 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ double $value;
        Object L$0;
        int label;
        final /* synthetic */ SharedPreferencesPlugin this$0;

        /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setDouble$2$1", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
        public static final class AnonymousClass1 extends pa4 implements ba1 {
            final /* synthetic */ xe3 $doubleKey;
            final /* synthetic */ double $value;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(xe3 xe3Var, double d, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$doubleKey = xe3Var;
                this.$value = d;
            }

            @Override // p000.AbstractC2620on
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$doubleKey, this.$value, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // p000.ba1
            public final Object invoke(xq2 xq2Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(xq2Var, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // p000.AbstractC2620on
            public final Object invokeSuspend(Object obj) {
                xq2 xq2Var = (xq2) this.L$0;
                vz1.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                xq2Var.m11371e(this.$doubleKey, new Double(this.$value));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17792(String str, SharedPreferencesPlugin sharedPreferencesPlugin, double d, Continuation<? super C17792> continuation) {
            super(2, continuation);
            this.$key = str;
            this.this$0 = sharedPreferencesPlugin;
            this.$value = d;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17792(this.$key, this.this$0, this.$value, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super xq2> continuation) {
            return ((C17792) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            AbstractC2425a.m6890b(obj);
            String str = this.$key;
            str.getClass();
            xe3 xe3Var = new xe3(str);
            Context context = this.this$0.context;
            if (context == null) {
                nz1.m7896L("context");
                throw null;
            }
            vf0 sharedPreferencesDataStore = SharedPreferencesPluginKt.getSharedPreferencesDataStore(context);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(xe3Var, this.$value, null);
            this.L$0 = null;
            this.label = 1;
            Object objM10183k = tx3.m10183k(sharedPreferencesDataStore, anonymousClass1, this);
            return objM10183k == coroutine_suspended ? coroutine_suspended : objM10183k;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setEncodedStringList$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setEncodedStringList$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {TsExtractor.TS_STREAM_TYPE_DTS_UHD}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17802 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ String $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17802(String str, String str2, Continuation<? super C17802> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$value = str2;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesPlugin.this.new C17802(this.$key, this.$value, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C17802) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                SharedPreferencesPlugin sharedPreferencesPlugin = SharedPreferencesPlugin.this;
                String str = this.$key;
                String str2 = this.$value;
                this.label = 1;
                if (sharedPreferencesPlugin.dataStoreSetString(str, str2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setInt$1 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin", m6770f = "SharedPreferencesPlugin.kt", m6771l = {115}, m6772m = "setInt", m6773v = 2)
    public static final class C17811 extends z80 {
        long J$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C17811(Continuation<? super C17811> continuation) {
            super(continuation);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SharedPreferencesPlugin.this.setInt(null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setInt$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setInt$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {117}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17822 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ long $value;
        Object L$0;
        int label;
        final /* synthetic */ SharedPreferencesPlugin this$0;

        /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setInt$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
        @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setInt$2$1", m6770f = "SharedPreferencesPlugin.kt", m6771l = {}, m6772m = "invokeSuspend", m6773v = 2)
        public static final class AnonymousClass1 extends pa4 implements ba1 {
            final /* synthetic */ xe3 $intKey;
            final /* synthetic */ long $value;
            /* synthetic */ Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(xe3 xe3Var, long j, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$intKey = xe3Var;
                this.$value = j;
            }

            @Override // p000.AbstractC2620on
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$intKey, this.$value, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // p000.ba1
            public final Object invoke(xq2 xq2Var, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(xq2Var, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // p000.AbstractC2620on
            public final Object invokeSuspend(Object obj) {
                xq2 xq2Var = (xq2) this.L$0;
                vz1.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                xq2Var.m11371e(this.$intKey, new Long(this.$value));
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17822(String str, SharedPreferencesPlugin sharedPreferencesPlugin, long j, Continuation<? super C17822> continuation) {
            super(2, continuation);
            this.$key = str;
            this.this$0 = sharedPreferencesPlugin;
            this.$value = j;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C17822(this.$key, this.this$0, this.$value, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super xq2> continuation) {
            return ((C17822) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
                return obj;
            }
            AbstractC2425a.m6890b(obj);
            String str = this.$key;
            str.getClass();
            xe3 xe3Var = new xe3(str);
            Context context = this.this$0.context;
            if (context == null) {
                nz1.m7896L("context");
                throw null;
            }
            vf0 sharedPreferencesDataStore = SharedPreferencesPluginKt.getSharedPreferencesDataStore(context);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(xe3Var, this.$value, null);
            this.L$0 = null;
            this.label = 1;
            Object objM10183k = tx3.m10183k(sharedPreferencesDataStore, anonymousClass1, this);
            return objM10183k == coroutine_suspended ? coroutine_suspended : objM10183k;
        }
    }

    /* JADX INFO: renamed from: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setString$2 */
    /* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
    @kh0(m6769c = "io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$setString$2", m6770f = "SharedPreferencesPlugin.kt", m6771l = {105}, m6772m = "invokeSuspend", m6773v = 2)
    public static final class C17832 extends pa4 implements ba1 {
        final /* synthetic */ String $key;
        final /* synthetic */ String $value;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17832(String str, String str2, Continuation<? super C17832> continuation) {
            super(2, continuation);
            this.$key = str;
            this.$value = str2;
        }

        @Override // p000.AbstractC2620on
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return SharedPreferencesPlugin.this.new C17832(this.$key, this.$value, continuation);
        }

        @Override // p000.ba1
        public final Object invoke(qa0 qa0Var, Continuation<? super Unit> continuation) {
            return ((C17832) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // p000.AbstractC2620on
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                AbstractC2425a.m6890b(obj);
                SharedPreferencesPlugin sharedPreferencesPlugin = SharedPreferencesPlugin.this;
                String str = this.$key;
                String str2 = this.$value;
                this.label = 1;
                if (sharedPreferencesPlugin.dataStoreSetString(str, str2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                AbstractC2425a.m6890b(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public SharedPreferencesPlugin() {
        kj0 kj0Var = in0.f7320a;
        this.backgroundDispatcher = cj0.f2297b.mo1983L(1, null);
        this.listEncoder = new ListEncoder();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object dataStoreSetString(String str, String str2, Continuation<? super Unit> continuation) {
        C17521 c17521;
        if (continuation instanceof C17521) {
            c17521 = (C17521) continuation;
            int i = c17521.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17521.label = i - Integer.MIN_VALUE;
            } else {
                c17521 = new C17521(continuation);
            }
        } else {
            c17521 = new C17521(continuation);
        }
        Object obj = c17521.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17521.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            str.getClass();
            xe3 xe3Var = new xe3(str);
            Context context = this.context;
            if (context == null) {
                nz1.m7896L("context");
                throw null;
            }
            vf0 sharedPreferencesDataStore = SharedPreferencesPluginKt.getSharedPreferencesDataStore(context);
            C17532 c17532 = new C17532(xe3Var, str2, null);
            c17521.L$0 = null;
            c17521.L$1 = null;
            c17521.L$2 = null;
            c17521.label = 1;
            if (tx3.m10183k(sharedPreferencesDataStore, c17532, c17521) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x0090  */
    /* JADX WARN: Code duplicated, block: B:36:0x00c5 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x007c, code lost:
    
        if (r10 == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00ac, code lost:
    
        if (r10 == r1) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ae, code lost:
    
        return r1;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00ac -> B:31:0x00af). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object getPrefs(java.util.List<java.lang.String> r9, kotlin.coroutines.Continuation<? super java.util.Map<java.lang.String, ? extends java.lang.Object>> r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin.C17661
            if (r0 == 0) goto L13
            r0 = r10
            io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getPrefs$1 r0 = (io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin.C17661) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getPrefs$1 r0 = new io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin$getPrefs$1
            r0.<init>(r10)
        L18:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = p000.vz1.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L5f
            if (r2 == r4) goto L4f
            if (r2 != r3) goto L49
            java.lang.Object r9 = r0.L$7
            xe3 r9 = (p000.xe3) r9
            java.lang.Object r2 = r0.L$5
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r4 = r0.L$4
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            java.lang.Object r4 = r0.L$3
            java.util.Set r4 = (java.util.Set) r4
            java.lang.Object r4 = r0.L$2
            java.util.Map r4 = (java.util.Map) r4
            java.lang.Object r6 = r0.L$1
            java.util.Set r6 = (java.util.Set) r6
            java.lang.Object r7 = r0.L$0
            java.util.List r7 = (java.util.List) r7
            kotlin.AbstractC2425a.m6890b(r10)
            goto Laf
        L49:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            p000.C0522cg.m1953m(r8)
            return r5
        L4f:
            java.lang.Object r9 = r0.L$2
            java.util.Map r9 = (java.util.Map) r9
            java.lang.Object r2 = r0.L$1
            java.util.Set r2 = (java.util.Set) r2
            java.lang.Object r4 = r0.L$0
            java.util.List r4 = (java.util.List) r4
            kotlin.AbstractC2425a.m6890b(r10)
            goto L7f
        L5f:
            kotlin.AbstractC2425a.m6890b(r10)
            if (r9 == 0) goto L6a
            java.util.Set r9 = p000.h10.m4391g1(r9)
            r2 = r9
            goto L6b
        L6a:
            r2 = r5
        L6b:
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            r0.L$0 = r5
            r0.L$1 = r2
            r0.L$2 = r9
            r0.label = r4
            java.lang.Object r10 = r8.readAllKeys(r0)
            if (r10 != r1) goto L7f
            goto Lae
        L7f:
            java.util.Set r10 = (java.util.Set) r10
            if (r10 == 0) goto Lc6
            java.util.Iterator r10 = r10.iterator()
            r4 = r9
            r6 = r2
            r2 = r10
        L8a:
            boolean r9 = r2.hasNext()
            if (r9 == 0) goto Lc5
            java.lang.Object r9 = r2.next()
            xe3 r9 = (p000.xe3) r9
            r0.L$0 = r5
            r0.L$1 = r6
            r0.L$2 = r4
            r0.L$3 = r5
            r0.L$4 = r5
            r0.L$5 = r2
            r0.L$6 = r5
            r0.L$7 = r9
            r0.label = r3
            java.lang.Object r10 = r8.getValueByKey(r9, r0)
            if (r10 != r1) goto Laf
        Lae:
            return r1
        Laf:
            java.lang.String r7 = r9.f18921a
            boolean r7 = io.flutter.plugins.sharedpreferences.SharedPreferencesPluginKt.preferencesFilter(r7, r10, r6)
            if (r7 == 0) goto L8a
            io.flutter.plugins.sharedpreferences.SharedPreferencesListEncoder r7 = r8.listEncoder
            java.lang.Object r10 = io.flutter.plugins.sharedpreferences.SharedPreferencesPluginKt.transformPref(r10, r7)
            if (r10 == 0) goto L8a
            java.lang.String r9 = r9.f18921a
            r4.put(r9, r10)
            goto L8a
        Lc5:
            return r4
        Lc6:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: io.flutter.plugins.sharedpreferences.SharedPreferencesPlugin.getPrefs(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getValueByKey(xe3 xe3Var, Continuation<Object> continuation) {
        Context context = this.context;
        if (context != null) {
            return oq4.m8602l(new SharedPreferencesPlugin$getValueByKey$$inlined$map$1(SharedPreferencesPluginKt.getSharedPreferencesDataStore(context).getData(), xe3Var), continuation);
        }
        nz1.m7896L("context");
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object readAllKeys(Continuation<? super Set<? extends xe3>> continuation) {
        Context context = this.context;
        if (context != null) {
            return oq4.m8602l(new SharedPreferencesPlugin$readAllKeys$$inlined$map$1(SharedPreferencesPluginKt.getSharedPreferencesDataStore(context).getData()), continuation);
        }
        nz1.m7896L("context");
        throw null;
    }

    private final void setUp(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        Context applicationContext = flutterPluginBinding.getApplicationContext();
        applicationContext.getClass();
        this.context = applicationContext;
        try {
            new SharedPreferencesAsyncApiRegistrar().register(this, flutterPluginBinding, "data_store");
            Context applicationContext2 = flutterPluginBinding.getApplicationContext();
            applicationContext2.getClass();
            SharedPreferencesBackend sharedPreferencesBackend = new SharedPreferencesBackend(applicationContext2, this.listEncoder);
            new SharedPreferencesAsyncApiRegistrar().register(sharedPreferencesBackend, flutterPluginBinding, "shared_preferences");
            this.backend = sharedPreferencesBackend;
        } catch (Exception e) {
            Log.e(SharedPreferencesPluginKt.TAG, "Received exception while setting up SharedPreferencesPlugin", e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object clear(List<String> list, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Unit> continuation) {
        C17501 c17501;
        if (continuation instanceof C17501) {
            c17501 = (C17501) continuation;
            int i = c17501.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17501.label = i - Integer.MIN_VALUE;
            } else {
                c17501 = new C17501(continuation);
            }
        } else {
            c17501 = new C17501(continuation);
        }
        Object obj = c17501.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17501.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            ha0 ha0Var = this.backgroundDispatcher;
            C17512 c17512 = new C17512(list, null);
            c17501.L$0 = null;
            c17501.L$1 = null;
            c17501.label = 1;
            if (ym4.m11678K(ha0Var, c17512, c17501) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object getAll(List<String> list, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Map<String, ? extends Object>> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17542(list, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object getBool(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Boolean> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17552(str, this, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object getDouble(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Double> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17582(str, this, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object getInt(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Long> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17612(str, this, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object getKeys(List<String> list, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super List<String>> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17642(list, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object getPlatformEncodedStringList(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super List<String>> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17652(str, sharedPreferencesPigeonOptions, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object getString(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super String> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17672(str, this, null), continuation);
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object getStringList(String str, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super StringListResult> continuation) {
        return ym4.m11678K(this.backgroundDispatcher, new C17702(str, sharedPreferencesPigeonOptions, null), continuation);
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onAttachedToEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        setUp(flutterPluginBinding);
        LegacySharedPreferencesPlugin legacySharedPreferencesPlugin = new LegacySharedPreferencesPlugin();
        legacySharedPreferencesPlugin.onAttachedToEngine(flutterPluginBinding);
        this.legacyPlugin = legacySharedPreferencesPlugin;
    }

    @Override // io.flutter.embedding.engine.plugins.FlutterPlugin
    public void onDetachedFromEngine(FlutterPlugin.FlutterPluginBinding flutterPluginBinding) {
        flutterPluginBinding.getClass();
        new SharedPreferencesAsyncApiRegistrar().unregister(this, flutterPluginBinding, "data_store");
        SharedPreferencesBackend sharedPreferencesBackend = this.backend;
        if (sharedPreferencesBackend != null) {
            new SharedPreferencesAsyncApiRegistrar().unregister(sharedPreferencesBackend, flutterPluginBinding, "shared_preferences");
        }
        this.backend = null;
        LegacySharedPreferencesPlugin legacySharedPreferencesPlugin = this.legacyPlugin;
        if (legacySharedPreferencesPlugin != null) {
            legacySharedPreferencesPlugin.onDetachedFromEngine(flutterPluginBinding);
        }
        this.legacyPlugin = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object setBool(String str, boolean z, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Unit> continuation) {
        C17751 c17751;
        if (continuation instanceof C17751) {
            c17751 = (C17751) continuation;
            int i = c17751.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17751.label = i - Integer.MIN_VALUE;
            } else {
                c17751 = new C17751(continuation);
            }
        } else {
            c17751 = new C17751(continuation);
        }
        Object obj = c17751.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17751.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            ha0 ha0Var = this.backgroundDispatcher;
            C17762 c17762 = new C17762(str, this, z, null);
            c17751.L$0 = null;
            c17751.L$1 = null;
            c17751.Z$0 = z;
            c17751.label = 1;
            if (ym4.m11678K(ha0Var, c17762, c17751) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object setDeprecatedStringList(String str, List<String> list, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Unit> continuation) throws Throwable {
        Object objM11678K = ym4.m11678K(this.backgroundDispatcher, new C17772(list, str, null), continuation);
        return objM11678K == vz1.getCOROUTINE_SUSPENDED() ? objM11678K : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object setDouble(String str, double d, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Unit> continuation) {
        C17781 c17781;
        if (continuation instanceof C17781) {
            c17781 = (C17781) continuation;
            int i = c17781.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17781.label = i - Integer.MIN_VALUE;
            } else {
                c17781 = new C17781(continuation);
            }
        } else {
            c17781 = new C17781(continuation);
        }
        Object obj = c17781.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17781.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            ha0 ha0Var = this.backgroundDispatcher;
            C17792 c17792 = new C17792(str, this, d, null);
            c17781.L$0 = null;
            c17781.L$1 = null;
            c17781.D$0 = d;
            c17781.label = 1;
            if (ym4.m11678K(ha0Var, c17792, c17781) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object setEncodedStringList(String str, String str2, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Unit> continuation) throws Throwable {
        Object objM11678K = ym4.m11678K(this.backgroundDispatcher, new C17802(str, str2, null), continuation);
        return objM11678K == vz1.getCOROUTINE_SUSPENDED() ? objM11678K : Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object setInt(String str, long j, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Unit> continuation) {
        C17811 c17811;
        if (continuation instanceof C17811) {
            c17811 = (C17811) continuation;
            int i = c17811.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c17811.label = i - Integer.MIN_VALUE;
            } else {
                c17811 = new C17811(continuation);
            }
        } else {
            c17811 = new C17811(continuation);
        }
        Object obj = c17811.result;
        Object coroutine_suspended = vz1.getCOROUTINE_SUSPENDED();
        int i2 = c17811.label;
        if (i2 == 0) {
            AbstractC2425a.m6890b(obj);
            ha0 ha0Var = this.backgroundDispatcher;
            C17822 c17822 = new C17822(str, this, j, null);
            c17811.L$0 = null;
            c17811.L$1 = null;
            c17811.J$0 = j;
            c17811.label = 1;
            if (ym4.m11678K(ha0Var, c17822, c17811) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                C0522cg.m1953m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AbstractC2425a.m6890b(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // io.flutter.plugins.sharedpreferences.SharedPreferencesAsyncApi
    public Object setString(String str, String str2, SharedPreferencesPigeonOptions sharedPreferencesPigeonOptions, Continuation<? super Unit> continuation) throws Throwable {
        Object objM11678K = ym4.m11678K(this.backgroundDispatcher, new C17832(str, str2, null), continuation);
        return objM11678K == vz1.getCOROUTINE_SUSPENDED() ? objM11678K : Unit.INSTANCE;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SharedPreferencesPlugin(SharedPreferencesListEncoder sharedPreferencesListEncoder) {
        this();
        sharedPreferencesListEncoder.getClass();
        this.listEncoder = sharedPreferencesListEncoder;
    }
}
