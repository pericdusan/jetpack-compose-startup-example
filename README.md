### SetUp
*  A modern version of Android Studio (e.g., Ladybug, Koala, or latest stable) is required for Kotlin 2.0+ and Jetpack Compose.
*  The project has been modernized to use **Gradle Kotlin DSL (`.kts`)** and **Version Catalogs**.
*  All dependency versions (Compose BOM, Hilt, Kotlin, AGP) are managed centrally in:
   `gradle/libs.versions.toml`
*  The project uses **KSP** (Kotlin Symbol Processing) for Hilt, resulting in significantly faster build times compared to older KAPT configurations.
*  Compile SDK and Target SDK are set to **35**.

### Links
* Compose BOM (Bill of Materials) releases: https://developer.android.com/jetpack/compose/setup#setup-bom

### Linting

*  If you are having errors with ktlint commands, you need to set 'JAVA_HOME' environment variable to target your jre or jbr folder from Android Studio directory:
   - e.g. "C:\Program Files\Android\Android Studio\jre".
*  After setting the variable you would need to restart the IDE.

*  To check ktlint conformity, use the gradle task ktlintCheck:

  ~~~
  > ./gradlew ktlintCheck
  ~~~

* To format code automagically with ktlint, use:

  ~~~
  > ./gradlew ktlintFormat
  ~~~

*  There are some violations in KtLint that can't be fixed automagically. You will need to intervene, or alternatively disable them via `.editorconfig` located in the root of the project.
*  The `ktlintFormat` task is currently bound to run before the Android build as a dependency of `preBuild`. This ensures no styling violation proceeds to compilation.

### Information

* Main branch on the project is origin/master.