# mapstruct-sandbox


`build.gradle.kts` に追記

```
plugins {
    // mapstructをEclipseで使うため https://mapstruct.org/documentation/ide-support/
    // Allow configuration calls for setting up the eclipse annotation processing configuration.
    id("com.diffplug.eclipse.apt") version "4.4.1"
}
```

```
dependencies {

    annotationProcessor("org.mapstruct:mapstruct-processor:1.6.3")
    testAnnotationProcessor("org.mapstruct:mapstruct-processor:1.6.3")
    implementation("org.mapstruct:mapstruct:1.6.3")
}
```

`.apt_generated` を.classpathに追加
[doma](https://github.com/domaframework/getting-started/blob/master/build.gradle.kts)参照

```
eclipse {
    classpath {
        file {
            whenMerged {
                val classpath = this as org.gradle.plugins.ide.eclipse.model.Classpath
                val folder = org.gradle.plugins.ide.eclipse.model.SourceFolder(".apt_generated", "bin/main")
                classpath.entries.add(folder)
                val dir = file(folder.path)
                if (!dir.exists()) {
                    dir.mkdir()
                }
            }
        }
    }
    project {
        buildCommand("org.eclipse.buildship.core.gradleprojectbuilder")
        natures("org.eclipse.buildship.core.gradleprojectnature")
    }
    // Reset all Eclipse settings when "Refresh Gradle Project" is executed
    synchronizationTasks("cleanEclipse", "eclipse")
}
```

以下を実行(やらなくてよさそうなんだけど)

```
gradlew eclipseJdtApt eclipseFactorypath eclipseJdt
```


課題

`org.eclipse.jdt.apt.core.prefs` が パスが絶対パスになっててうまく動かないので 以下のようにする。

```
org.eclipse.jdt.apt.genSrcDir=.apt_generated
org.eclipse.jdt.apt.genTestSrcDir=.apt_generated_tests
```