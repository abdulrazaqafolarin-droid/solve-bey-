package com.mathsolvenow.libbase.util;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import java.io.StringReader;
import java.io.StringWriter;
import java.util.regex.Pattern;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CharacterHandler.kt */
/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/mathsolvenow/libbase/util/CharacterHandler;", "", "<init>", "()V", "Companion", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CharacterHandler {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private static final InputFilter EMOJI_FILTER = new InputFilter() { // from class: com.mathsolvenow.libbase.util.CharacterHandler$Companion$EMOJI_FILTER$1
        private Pattern emoji = Pattern.compile("[🀀-🏿]|[🐀-\u1f7ff]|[☀-⟿]", 66);

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(dest, "dest");
            if (this.emoji.matcher(source).find()) {
                return "";
            }
            return null;
        }

        public final Pattern getEmoji() {
            return this.emoji;
        }

        public final void setEmoji(Pattern pattern) {
            this.emoji = pattern;
        }
    };

    /* JADX INFO: compiled from: CharacterHandler.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0007J\u0014\u0010\u000b\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\tH\u0007R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/mathsolvenow/libbase/util/CharacterHandler$Companion;", "", "<init>", "()V", "EMOJI_FILTER", "Landroid/text/InputFilter;", "getEMOJI_FILTER", "()Landroid/text/InputFilter;", "jsonFormat", "", "json", "xmlFormat", "xml", "libbase_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nCharacterHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CharacterHandler.kt\ncom/mathsolvenow/libbase/util/CharacterHandler$Companion\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n*L\n1#1,100:1\n108#2:101\n80#2,22:102\n*S KotlinDebug\n*F\n+ 1 CharacterHandler.kt\ncom/mathsolvenow/libbase/util/CharacterHandler$Companion\n*L\n49#1:101\n49#1:102,22\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InputFilter getEMOJI_FILTER() {
            return CharacterHandler.EMOJI_FILTER;
        }

        @JvmStatic
        @NotNull
        public final String jsonFormat(@NotNull String json) {
            String string;
            Intrinsics.checkNotNullParameter(json, "json");
            if (TextUtils.isEmpty(json)) {
                return "Empty/Null json content";
            }
            try {
                int length = json.length() - 1;
                int i = 0;
                boolean z = false;
                while (i <= length) {
                    boolean z2 = Intrinsics.compare(json.charAt(!z ? i : length), 32) <= 0;
                    if (z) {
                        if (!z2) {
                            break;
                        }
                        length--;
                    } else if (z2) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                String string2 = json.subSequence(i, length + 1).toString();
                if (StringsKt.startsWith$default(string2, "{", false, 2, (Object) null)) {
                    string = new JSONObject(string2).toString(4);
                    Intrinsics.checkNotNull(string);
                } else {
                    if (!StringsKt.startsWith$default(string2, "[", false, 2, (Object) null)) {
                        return string2;
                    }
                    string = new JSONArray(string2).toString(4);
                    Intrinsics.checkNotNull(string);
                }
                return string;
            } catch (OutOfMemoryError unused) {
                return "Output omitted because of Object size";
            } catch (JSONException unused2) {
                return json;
            }
        }

        @JvmStatic
        @Nullable
        public final String xmlFormat(@Nullable String xml) {
            if (TextUtils.isEmpty(xml)) {
                return "Empty/Null xml content";
            }
            try {
                StreamSource streamSource = new StreamSource(new StringReader(xml));
                StreamResult streamResult = new StreamResult(new StringWriter());
                Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
                transformerNewTransformer.setOutputProperty("indent", "yes");
                transformerNewTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", MBridgeConstans.API_REUQEST_CATEGORY_APP);
                transformerNewTransformer.transform(streamSource, streamResult);
                return new Regex(">").replaceFirst(streamResult.getWriter().toString(), ">\n");
            } catch (TransformerException unused) {
                return xml;
            }
        }

        private Companion() {
        }
    }

    private CharacterHandler() {
        throw new IllegalStateException("you can't instantiate me!");
    }

    @JvmStatic
    @NotNull
    public static final String jsonFormat(@NotNull String str) {
        return INSTANCE.jsonFormat(str);
    }

    @JvmStatic
    @Nullable
    public static final String xmlFormat(@Nullable String str) {
        return INSTANCE.xmlFormat(str);
    }
}
