package ai.solvely.bugtags;

import ai.solvely.bugtags.Bugtags;
import android.app.Activity;
import android.app.Application;
import android.webkit.WebView;
import androidx.core.app.NotificationCompat;
import androidx.media3.common.MimeTypes;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Bugtags.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007J(\u0010\n\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007J \u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0015H\u0007J2\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u000e2\u0016\b\u0002\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00192\b\b\u0002\u0010\u001a\u001a\u00020\u000eH\u0007J\b\u0010\u001b\u001a\u00020\u0005H\u0007J\b\u0010\u001c\u001a\u00020\u001dH\u0007¨\u0006\u001f"}, d2 = {"Lai/solvely/bugtags/Bugtags;", "", "<init>", "()V", "start", "", MimeTypes.BASE_TYPE_APPLICATION, "Landroid/app/Application;", "options", "Lai/solvely/bugtags/Bugtags$Options;", "setScreen", "activity", "Landroid/app/Activity;", "title", "", "webUrl", "attachWebView", "", "view", "Landroid/webkit/WebView;", "origins", "", "track", NotificationCompat.CATEGORY_EVENT, "params", "", "channel", "show", "okHttpInterceptor", "Lokhttp3/Interceptor;", "Options", "bugtags-noop_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Bugtags {

    @NotNull
    public static final Bugtags INSTANCE = new Bugtags();

    /* JADX INFO: compiled from: Bugtags.kt */
    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B§\u0001\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0004\u0012\u001e\b\u0002\u0010\u0007\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\u0004\u0012\u001e\b\u0002\u0010\b\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\u0004\u0012\u001e\b\u0002\u0010\t\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\u0004\u0012\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u000f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J&\u0010\u0011\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J&\u0010\u0012\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0010J&\u0010\u0013\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0010J&\u0010\u0014\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0010J°\u0001\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00042\u001e\b\u0002\u0010\u0007\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\u00042\u001e\b\u0002\u0010\b\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\u00042\u001e\b\u0002\u0010\t\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\u00042\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u000eJ\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000eR!\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010\u0010R-\u0010\u0007\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b&\u0010\u0010R-\u0010\b\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b(\u0010\u0010R-\u0010\t\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b)\u0010#\u001a\u0004\b*\u0010\u0010R-\u0010\n\u001a\u0018\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b+\u0010#\u001a\u0004\b,\u0010\u0010¨\u0006-"}, d2 = {"Lai/solvely/bugtags/Bugtags$Options;", "", "", "teamConfig", "Lkotlin/Function0;", "env", "", "user", "experiments", "businessIds", "extra", "<init>", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)V", "component1", "()Ljava/lang/String;", "component2", "()Lkotlin/jvm/functions/Function0;", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;)Lai/solvely/bugtags/Bugtags$Options;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getTeamConfig", "b", "Lkotlin/jvm/functions/Function0;", "getEnv", "c", "getUser", "d", "getExperiments", "e", "getBusinessIds", "f", "getExtra", "bugtags-noop_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final /* data */ class Options {

        /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata and from toString */
        @Nullable
        public final String teamConfig;

        /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata and from toString */
        @Nullable
        public final Function0<String> env;

        /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata and from toString */
        @Nullable
        public final Function0<Map<String, Object>> user;

        /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata and from toString */
        @Nullable
        public final Function0<Map<String, Object>> experiments;

        /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata and from toString */
        @Nullable
        public final Function0<Map<String, Object>> businessIds;

        /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata and from toString */
        @Nullable
        public final Function0<Map<String, Object>> extra;

        public Options() {
            this(null, null, null, null, null, null, 63, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Options copy$default(Options options, String str, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = options.teamConfig;
            }
            if ((i & 2) != 0) {
                function0 = options.env;
            }
            Function0 function5 = function0;
            if ((i & 4) != 0) {
                function1 = options.user;
            }
            Function0 function6 = function1;
            if ((i & 8) != 0) {
                function2 = options.experiments;
            }
            Function0 function7 = function2;
            if ((i & 16) != 0) {
                function3 = options.businessIds;
            }
            Function0 function8 = function3;
            if ((i & 32) != 0) {
                function4 = options.extra;
            }
            return options.copy(str, function5, function6, function7, function8, function4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getTeamConfig() {
            return this.teamConfig;
        }

        @Nullable
        public final Function0<String> component2() {
            return this.env;
        }

        @Nullable
        public final Function0<Map<String, Object>> component3() {
            return this.user;
        }

        @Nullable
        public final Function0<Map<String, Object>> component4() {
            return this.experiments;
        }

        @Nullable
        public final Function0<Map<String, Object>> component5() {
            return this.businessIds;
        }

        @Nullable
        public final Function0<Map<String, Object>> component6() {
            return this.extra;
        }

        @NotNull
        public final Options copy(@Nullable String teamConfig, @Nullable Function0<String> env, @Nullable Function0<? extends Map<String, ? extends Object>> user, @Nullable Function0<? extends Map<String, ? extends Object>> experiments, @Nullable Function0<? extends Map<String, ? extends Object>> businessIds, @Nullable Function0<? extends Map<String, ? extends Object>> extra) {
            return new Options(teamConfig, env, user, experiments, businessIds, extra);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Options)) {
                return false;
            }
            Options options = (Options) other;
            return Intrinsics.areEqual(this.teamConfig, options.teamConfig) && Intrinsics.areEqual(this.env, options.env) && Intrinsics.areEqual(this.user, options.user) && Intrinsics.areEqual(this.experiments, options.experiments) && Intrinsics.areEqual(this.businessIds, options.businessIds) && Intrinsics.areEqual(this.extra, options.extra);
        }

        @Nullable
        public final Function0<Map<String, Object>> getBusinessIds() {
            return this.businessIds;
        }

        @Nullable
        public final Function0<String> getEnv() {
            return this.env;
        }

        @Nullable
        public final Function0<Map<String, Object>> getExperiments() {
            return this.experiments;
        }

        @Nullable
        public final Function0<Map<String, Object>> getExtra() {
            return this.extra;
        }

        @Nullable
        public final String getTeamConfig() {
            return this.teamConfig;
        }

        @Nullable
        public final Function0<Map<String, Object>> getUser() {
            return this.user;
        }

        public int hashCode() {
            String str = this.teamConfig;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Function0<String> function0 = this.env;
            int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31;
            Function0<Map<String, Object>> function1 = this.user;
            int iHashCode3 = (iHashCode2 + (function1 == null ? 0 : function1.hashCode())) * 31;
            Function0<Map<String, Object>> function2 = this.experiments;
            int iHashCode4 = (iHashCode3 + (function2 == null ? 0 : function2.hashCode())) * 31;
            Function0<Map<String, Object>> function3 = this.businessIds;
            int iHashCode5 = (iHashCode4 + (function3 == null ? 0 : function3.hashCode())) * 31;
            Function0<Map<String, Object>> function4 = this.extra;
            return iHashCode5 + (function4 != null ? function4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Options(teamConfig=" + this.teamConfig + ", env=" + this.env + ", user=" + this.user + ", experiments=" + this.experiments + ", businessIds=" + this.businessIds + ", extra=" + this.extra + ")";
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Options(@Nullable String str, @Nullable Function0<String> function0, @Nullable Function0<? extends Map<String, ? extends Object>> function1, @Nullable Function0<? extends Map<String, ? extends Object>> function2, @Nullable Function0<? extends Map<String, ? extends Object>> function3, @Nullable Function0<? extends Map<String, ? extends Object>> function4) {
            this.teamConfig = str;
            this.env = function0;
            this.user = function1;
            this.experiments = function2;
            this.businessIds = function3;
            this.extra = function4;
        }

        public /* synthetic */ Options(String str, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : function0, (i & 4) != 0 ? null : function1, (i & 8) != 0 ? null : function2, (i & 16) != 0 ? null : function3, (i & 32) != 0 ? null : function4);
        }
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean attachWebView(@NotNull WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "view");
        return attachWebView$default(webView, null, 2, null);
    }

    public static /* synthetic */ boolean attachWebView$default(WebView webView, Set set, int i, Object obj) {
        if ((i & 2) != 0) {
            set = SetsKt.emptySet();
        }
        return attachWebView(webView, set);
    }

    public static final Response b(Interceptor.Chain chain) {
        return chain.proceed(chain.request());
    }

    @JvmStatic
    @NotNull
    public static final Interceptor okHttpInterceptor() {
        return new Interceptor() { // from class: a.a
            public final Response intercept(Interceptor.Chain chain) {
                return Bugtags.b(chain);
            }
        };
    }

    @JvmStatic
    @JvmOverloads
    public static final void setScreen(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        setScreen$default(activity, null, null, 6, null);
    }

    public static /* synthetic */ void setScreen$default(Activity activity, String str, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            str2 = null;
        }
        setScreen(activity, str, str2);
    }

    @JvmStatic
    @JvmOverloads
    public static final void start(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, MimeTypes.BASE_TYPE_APPLICATION);
        start$default(application, null, 2, null);
    }

    public static /* synthetic */ void start$default(Application application, Options options, int i, Object obj) {
        if ((i & 2) != 0) {
            options = new Options(null, null, null, null, null, null, 63, null);
        }
        start(application, options);
    }

    @JvmStatic
    @JvmOverloads
    public static final void track(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_EVENT);
        track$default(str, null, null, 6, null);
    }

    public static /* synthetic */ void track$default(String str, Map map, String str2, int i, Object obj) {
        if ((i & 2) != 0) {
            map = MapsKt.emptyMap();
        }
        if ((i & 4) != 0) {
            str2 = "firebase";
        }
        track(str, map, str2);
    }

    @JvmStatic
    @JvmOverloads
    public static final boolean attachWebView(@NotNull WebView view, @NotNull Set<String> origins) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(origins, "origins");
        return false;
    }

    @JvmStatic
    @JvmOverloads
    public static final void setScreen(@NotNull Activity activity, @Nullable String str) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        setScreen$default(activity, str, null, 4, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void start(@NotNull Application application, @NotNull Options options) {
        Intrinsics.checkNotNullParameter(application, MimeTypes.BASE_TYPE_APPLICATION);
        Intrinsics.checkNotNullParameter(options, "options");
    }

    @JvmStatic
    @JvmOverloads
    public static final void track(@NotNull String str, @NotNull Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(map, "params");
        track$default(str, map, null, 4, null);
    }

    @JvmStatic
    @JvmOverloads
    public static final void setScreen(@NotNull Activity activity, @Nullable String title, @Nullable String webUrl) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    @JvmStatic
    @JvmOverloads
    public static final void track(@NotNull String event, @NotNull Map<String, ? extends Object> params, @NotNull String channel) {
        Intrinsics.checkNotNullParameter(event, NotificationCompat.CATEGORY_EVENT);
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(channel, "channel");
    }

    @JvmStatic
    public static final void show() {
    }
}
