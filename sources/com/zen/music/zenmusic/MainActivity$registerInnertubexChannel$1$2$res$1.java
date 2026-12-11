package com.zen.music.zenmusic;

import com.zen.music.zenmusic.innertube.YtBrowseBridge;
import java.util.Map;
import kotlin.AbstractC2425a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import p000.C0522cg;
import p000.ba1;
import p000.kh0;
import p000.pa4;
import p000.qa0;
import p000.vz1;

/* JADX INFO: compiled from: r8-map-id-9205d25150070a3944dae2d40c6a9279857ae2d5c3acd7f8bfdf5674df895ba5 */
/* JADX INFO: loaded from: classes3.dex */
@kh0(m6769c = "com.zen.music.zenmusic.MainActivity$registerInnertubexChannel$1$2$res$1", m6770f = "MainActivity.kt", m6771l = {274}, m6772m = "invokeSuspend", m6773v = 2)
public final class MainActivity$registerInnertubexChannel$1$2$res$1 extends pa4 implements ba1 {
    final /* synthetic */ String $filter;
    final /* synthetic */ String $query;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainActivity$registerInnertubexChannel$1$2$res$1(String str, String str2, Continuation<? super MainActivity$registerInnertubexChannel$1$2$res$1> continuation) {
        super(2, continuation);
        this.$query = str;
        this.$filter = str2;
    }

    @Override // p000.AbstractC2620on
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainActivity$registerInnertubexChannel$1$2$res$1(this.$query, this.$filter, continuation);
    }

    @Override // p000.ba1
    public final Object invoke(qa0 qa0Var, Continuation<? super Map<String, ? extends Object>> continuation) {
        return ((MainActivity$registerInnertubexChannel$1$2$res$1) create(qa0Var, continuation)).invokeSuspend(Unit.INSTANCE);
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
        YtBrowseBridge ytBrowseBridge = YtBrowseBridge.INSTANCE;
        String str = this.$query;
        String str2 = this.$filter;
        this.label = 1;
        Object objYtSearch = ytBrowseBridge.ytSearch(str, str2, this);
        return objYtSearch == coroutine_suspended ? coroutine_suspended : objYtSearch;
    }
}
