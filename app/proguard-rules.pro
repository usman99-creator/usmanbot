# Add project specific ProGuard rules here.

-keep class com.usmanbot.signals.** { *; }
-keep class retrofit2.** { *; }
-keep class okhttp3.** { *; }

-dontwarn retrofit2.**
-dontwarn okhttp3.**
-dontwarn javax.annotation.**

-keepattributes Signature
-keepattributes *Annotation*
-keepattributes EnclosingMethod
-keepattributes InnerClasses