# Add project specific ProGuard rules here.
-keepattributes *Annotation*, InnerClasses
-dontnote kotlinx.serialization.AnnotationsKt

-keep,includedescriptorclasses class com.example.qollanma.**$$serializer { *; }
-keepclassmembers class com.example.qollanma.** {
    *** Companion;
}
-keepclasseswithmembers class com.example.qollanma.** {
    kotlinx.serialization.KSerializer serializer(...);
}
