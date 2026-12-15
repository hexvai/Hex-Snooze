# Activities, services and receivers declared in the manifest are kept automatically by AGP.
# No libraries. Reflection is only used for hidden system APIs (Hotspot / Mobile Data
# state and toggles), never for this app's own classes, so no extra keep rules are needed.
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
