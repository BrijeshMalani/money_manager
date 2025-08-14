# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile
# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile

#----------------- volly library -------------------------
-keep class com.android.volley.** {
    *;
}
#
-keepattributes Signature
## For using GSON @Expose annotation
-keepattributes *Annotation*
#
# Gson specific classes
-keep class sun.misc.Unsafe { *; }
#-keep class com.google.gson.stream.** { *; }

# Application classes that will be serialized/deserialized over Gson
-keep class com.google.gson.examples.android.model.** { *; }

# Prevent proguard from stripping interface information from     TypeAdapterFactory,
# JsonSerializer, JsonDeserializer instances (so they can be used in @JsonAdapter)
-keep class * implements com.google.gson.TypeAdapterFactory
-keep class * implements com.google.gson.JsonSerializer
-keep class * implements com.google.gson.JsonDeserializer
#
##---------------
#
-keep class com.github.mikephil.charting.** { *; }
-dontwarn io.realm.**

##------------------------
-keep public class * implements com.bumptech.glide.module.GlideModule
-keep class * extends com.bumptech.glide.module.AppGlideModule {
 <init>(...);
}
-keep public enum com.bumptech.glide.load.ImageHeaderParser$** {
  **[] $VALUES;
  public *;
}
-keep class com.bumptech.glide.load.data.ParcelFileDescriptorRewinder$InternalRewinder {
  *** rewind();
}

# This is generated automatically by the Android Gradle plugin.
-dontwarn javax.annotation.Nullable

-dontwarn com.facebook.infer.annotation.Nullsafe$Mode
-dontwarn com.facebook.infer.annotation.Nullsafe

# For old ads classes
-keep public class com.google.ads.**{
   public *;
}

# Other required classes for Google Play Services
# Read more at http://developer.android.com/google/play-services/setup.html
#-keep class * extends java.util.ListResourceBundle {
#   protected Object[][] getContents();
#}

-keep public class com.google.android.gms.common.internal.safeparcel.SafeParcelable {
   public static final *** NULL;
}

#-keepnames @com.google.android.gms.common.annotation.KeepName class *
#-keepclassmembernames class * {              refer
#   @com.google.android.gms.common.annotation.KeepName *;
#}

-keepnames class * implements android.os.Parcelable {
   public static final ** CREATOR;
}

##---------------Begin: proguard configuration for Gson  ----------
# Gson uses generic type information stored in a class file when working with fields. Proguard
# removes such information by default, so configure it to keep all of it.
-keepattributes Signature

# For using GSON @Expose annotation
-keepattributes *Annotation*

# Gson specific classes
-dontwarn sun.misc.**
#-keep class com.google.gson.stream.** { *; }

# Application classes that will be serialized/deserialized over Gson
-keep class com.google.gson.examples.android.model.** { <fields>; }

# Prevent proguard from stripping interface information from TypeAdapter, TypeAdapterFactory,
# JsonSerializer, JsonDeserializer instances (so they can be used in @JsonAdapter)
-keep class * extends com.google.gson.TypeAdapter
-keep class * implements com.google.gson.TypeAdapterFactory
-keep class * implements com.google.gson.JsonSerializer
-keep class * implements com.google.gson.JsonDeserializer

# Prevent R8 from leaving Data object members always null
-keepclassmembers,allowobfuscation class * {
  @com.google.gson.annotations.SerializedName <fields>;
}

# Retain generic signatures of TypeToken and its subclasses with R8 version 3.0 and higher.
-keep,allowobfuscation,allowshrinking class com.google.gson.reflect.TypeToken
-keep,allowobfuscation,allowshrinking class * extends com.google.gson.reflect.TypeToken

#facebook rule proguard
-keep class com.facebook.** {
   *;
}
##---------------End: proguard configuration for Gson  ----------
-keep class com.onesignal.** { *; }

# Firebase Authentication
# Keep FirebaseAuth classes and related methods
-keep class com.google.firebase.auth.** { *; }
-keep class com.google.firebase.auth.FirebaseAuth { *; }
-keep class com.google.firebase.auth.FirebaseUser { *; }
-keep class com.google.firebase.auth.FirebaseAuth$* { *; }

# Keep FirebaseAuth related classes (e.g., PhoneAuth)
-keep class com.google.firebase.auth.PhoneAuthProvider { *; }
-keep class com.google.firebase.auth.PhoneAuthOptions { *; }
-keep class com.google.firebase.auth.PhoneAuthCredential { *; }

# Keep other Firebase Auth related internal classes
-keep class com.google.firebase.auth.internal.** { *; }

# Proguard rule to prevent obfuscation of Firebase User credentials
-keepclassmembers class * extends com.google.firebase.auth.FirebaseUser {
   public <methods>;
}

# Keep any other Firebase services you are using (for example, Firestore, Realtime Database, etc.)
# Note: Only if you're using other Firebase services, otherwise you can skip
-keep class com.google.firebase.** { *; }

# Firebase Analytics
# Keep Firebase Analytics classes and related methods
-keep class com.google.firebase.analytics.** { *; }

# Keep Firebase Analytics internal classes
-keep class com.google.firebase.analytics.connector.** { *; }

# Keep Firebase Analytics specific methods used for logging events
-keepclassmembers class * {
   public void logEvent(java.lang.String, android.os.Bundle);
}

# Keep Firebase Analytics API for user properties
-keepclassmembers class * {
   public void setUserProperty(java.lang.String, java.lang.String);
}

# Prevent obfuscation of FirebaseAnalytics instance
-keep class com.google.firebase.analytics.FirebaseAnalytics { *; }
-keep class com.google.firebase.analytics.FirebaseAnalytics$* { *; }

# Keep other Firebase services if you're using them (optional)
-keep class com.google.firebase.** { *; }

# Firebase Authentication
# Keep all Firebase Authentication classes
-keep class com.google.firebase.auth.** { *; }

# Keep FirebaseAuth class and its inner classes
-keep class com.google.firebase.auth.FirebaseAuth { *; }
-keep class com.google.firebase.auth.FirebaseAuth$* { *; }

# Keep FirebaseUser class
-keep class com.google.firebase.auth.FirebaseUser { *; }

# Keep PhoneAuthProvider and related classes (if using phone authentication)
-keep class com.google.firebase.auth.PhoneAuthProvider { *; }
-keep class com.google.firebase.auth.PhoneAuthOptions { *; }
-keep class com.google.firebase.auth.PhoneAuthCredential { *; }

# Keep all internal classes of FirebaseAuth used internally by Firebase Auth
-keep class com.google.firebase.auth.internal.** { *; }

# Keep Firebase Authentication related methods (e.g., for re-authentication, sign-out, etc.)
-keepclassmembers class * extends com.google.firebase.auth.FirebaseAuth {
    public <methods>;
}

# Keep FirebaseAuth dependencies
-keep class com.google.firebase.auth.api.** { *; }
-keep class com.google.firebase.auth.internal.** { *; }

# Optional: Keep other Firebase services if you're using them (like Firestore, Realtime Database, etc.)
-keep class com.google.firebase.** { *; }

-keep class androidx.room.** { *; }
-keep class androidx.sqlite.db.** { *; }
