# Add project specific ProGuard rules here.

# Data models used for JSON serialization/deserialization
-keep class com.example.github_repos.data.model.** { *; }
-keep class com.example.github_repos.data.repository.RepoResponse { *; }

# Keep GSON related classes and attributes
-keepattributes Signature
-keepattributes *Annotation*
-keepattributes EnclosingMethod
-keepattributes InnerClasses
-dontwarn sun.misc.**
-keep class com.google.gson.** { *; }
# Keep the names of the fields in your data classes if you're not using @SerializedName
# but we are using it, so it's safer to just keep the whole classes.

# Retrofit 2
-dontwarn retrofit2.**
-keep class retrofit2.** { *; }
-keepattributes RuntimeVisibleAnnotations, RuntimeVisibleParameterAnnotations

# Keep the API interface
-keep interface com.example.github_repos.data.api.GitHubApi { *; }

# OkHttp 3
-dontwarn okhttp3.**
-keep class okhttp3.** { *; }

# Hilt / Dagger
-dontwarn dagger.hilt.android.internal.**
-keep class com.google.dagger.** { *; }
-keep class dagger.hilt.** { *; }

# Coroutines
-keepnames class kotlinx.coroutines.internal.MainDispatcherFactory {}
-keepnames class kotlinx.coroutines.CoroutineExceptionHandler {}
-keepnames class kotlinx.coroutines.android.AndroidExceptionPreHandler {}
-keepnames class kotlinx.coroutines.android.AndroidDispatcherFactory {}

# Compose
-keep class androidx.compose.** { *; }
