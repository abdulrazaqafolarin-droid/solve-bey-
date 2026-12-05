package com.airbnb.lottie.parser;

import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableColorValue;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

/* JADX INFO: loaded from: C:\Users\HP\AppData\Local\Temp\opencode\solvely-extract\classes2.dex */
public class DropShadowEffectParser {
    public static final JsonReader.Options f = JsonReader.Options.of("ef");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final JsonReader.Options f603g = JsonReader.Options.of("nm", "v");
    public AnimatableColorValue a;
    public AnimatableFloatValue b;
    public AnimatableFloatValue c;
    public AnimatableFloatValue d;
    public AnimatableFloatValue e;

    public final void a(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        jsonReader.beginObject();
        String strNextString = "";
        while (jsonReader.hasNext()) {
            int iSelectName = jsonReader.selectName(f603g);
            if (iSelectName == 0) {
                strNextString = jsonReader.nextString();
            } else if (iSelectName == 1) {
                strNextString.hashCode();
                switch (strNextString) {
                    case "Distance":
                        this.d = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                        break;
                    case "Opacity":
                        this.b = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                        break;
                    case "Direction":
                        this.c = AnimatableValueParser.parseFloat(jsonReader, lottieComposition, false);
                        break;
                    case "Shadow Color":
                        this.a = AnimatableValueParser.c(jsonReader, lottieComposition);
                        break;
                    case "Softness":
                        this.e = AnimatableValueParser.parseFloat(jsonReader, lottieComposition);
                        break;
                    default:
                        jsonReader.skipValue();
                        break;
                }
            } else {
                jsonReader.skipName();
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
    }

    @Nullable
    public DropShadowEffect b(JsonReader jsonReader, LottieComposition lottieComposition) throws IOException {
        AnimatableFloatValue animatableFloatValue;
        AnimatableFloatValue animatableFloatValue2;
        AnimatableFloatValue animatableFloatValue3;
        AnimatableFloatValue animatableFloatValue4;
        while (jsonReader.hasNext()) {
            if (jsonReader.selectName(f) != 0) {
                jsonReader.skipName();
                jsonReader.skipValue();
            } else {
                jsonReader.beginArray();
                while (jsonReader.hasNext()) {
                    a(jsonReader, lottieComposition);
                }
                jsonReader.endArray();
            }
        }
        AnimatableColorValue animatableColorValue = this.a;
        if (animatableColorValue == null || (animatableFloatValue = this.b) == null || (animatableFloatValue2 = this.c) == null || (animatableFloatValue3 = this.d) == null || (animatableFloatValue4 = this.e) == null) {
            return null;
        }
        return new DropShadowEffect(animatableColorValue, animatableFloatValue, animatableFloatValue2, animatableFloatValue3, animatableFloatValue4);
    }
}
